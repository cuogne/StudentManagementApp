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

class MainActivity : AppCompatActivity() {
    private lateinit var listStudentRV: RecyclerView
    private lateinit var adapterStu: StudentAdapter
    private var dataStu = arrayListOf<Student>()
    private var isGrid = false
    private lateinit var autoComplete: AutoCompleteTextView

    override fun onStart() {
        super.onStart()
        refreshStudentList() // refresh new list student when open app / back to main activity
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupAutoCompleteTextView()
        setupButtonActions()
    }

    private fun initViews() {
        listStudentRV = findViewById(R.id.listInfoStudent)      // recycler view
        autoComplete = findViewById(R.id.autoCompleteStudent)   // auto complete text view
    }

    private fun setupRecyclerView() {
        dataStu = ArrayList(HandleJsonFile.readStudents(this))  // read data from json file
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
        val updatedStudents = HandleJsonFile.readStudents(this)
        dataStu.clear()
        dataStu.addAll(updatedStudents)
        setupAutoCompleteTextView()
        adapterStu.notifyDataSetChanged()
        autoComplete.text.clear()
    }

    private fun sendStudentToActivity(student: Student) {
        val intent = Intent(this, AddStudentActivity::class.java)
        intent.putExtra("STUDENT_DATA", student)
        startActivity(intent)
    }
}
