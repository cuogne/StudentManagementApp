package com.cuogne.studentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import Student
import android.text.Editable
import android.text.TextWatcher
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration

class MainActivity : AppCompatActivity() {
    private lateinit var listStudentRV: RecyclerView
    private lateinit var adapterStu: StudentAdapter
    private var dataStu = arrayListOf<Student>()
    private var isGrid = false
    private lateinit var autoComplete: AutoCompleteTextView
    private lateinit var realm: Realm

    override fun onStart() {
        super.onStart()
        refreshStudentList() // refresh new list student when open app / back to main activity
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        configRealm()

        initViews()
        setupRecyclerView()
        setupAutoCompleteTextView()
        setupButtonActions()
    }

    private fun configRealm(){
        val config = RealmConfiguration.Builder(schema = setOf(Student::class)).name("student.db").build()
        realm = Realm.open(config)
    }

    private fun initViews() {
        listStudentRV = findViewById(R.id.listInfoStudent)      // recycler view
        autoComplete = findViewById(R.id.autoCompleteStudent)   // auto complete text view
    }

    private fun setupRecyclerView() {
        dataStu = ArrayList(RealmDatabase.getAllStudent())  // read data from json file
        adapterStu = StudentAdapter(this, dataStu)      // create a adapter with custom adapter
        listStudentRV.layoutManager = LinearLayoutManager(this)
        listStudentRV.adapter = adapterStu

        adapterStu.onItemClick = { student ->
            sendStudentToActivity(student)
        }
    }

    private fun setupAutoCompleteTextView() {
        val studentNames = dataStu.map { it.name } // get name of student
        val adapterAutoComplete = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, studentNames)

        autoComplete.setAdapter(adapterAutoComplete)

        autoComplete.addTextChangedListener(object: TextWatcher {
            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                adapterStu.filterStudent(s.toString())
            }
        })

        autoComplete.setOnItemClickListener { parent, _, position, _ ->
            val selectedName = parent.getItemAtPosition(position) as String
            val selectedStudent = dataStu.find { it.name == selectedName }
            selectedStudent?.let {
                sendStudentToActivity(it)
            }
        }
    }

    private fun setupButtonActions() {
        val btnAddStudent = findViewById<Button>(R.id.btnAddStudent)
        val btnChangeLayout = findViewById<ImageButton>(R.id.btn_change_layout)

        btnAddStudent.setOnClickListener {
            startActivity(Intent(this, AddStudentActivity::class.java))
        }

        btnChangeLayout.setOnClickListener {
            toggleLayoutManager()
        }
    }

    private fun toggleLayoutManager() {
        isGrid = !isGrid
        if (isGrid) {
            listStudentRV.layoutManager = GridLayoutManager(this, 2)
        } else {
            listStudentRV.layoutManager = LinearLayoutManager(this)
        }
        adapterStu.isGrid = isGrid
    }

    private fun refreshStudentList() {
        val updatedStudents = RealmDatabase.getAllStudent()
        dataStu.clear()
        dataStu.addAll(updatedStudents)

        adapterStu.updateData(updatedStudents)
        adapterStu.notifyDataSetChanged()

        setupAutoCompleteTextView()
        autoComplete.text.clear()
    }

    private fun sendStudentToActivity(student: Student) {
        val intent = Intent(this, AddStudentActivity::class.java)
        intent.putExtra("STUDENT_ID", student._id.toHexString())
        startActivity(intent)
    }
}
