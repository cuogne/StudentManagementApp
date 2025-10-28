package com.cuogne.studentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var listStudent: ListView
    private lateinit var adapter: StudentAdapter
    private lateinit var dataStu: ArrayList<Student>

    override fun onStart() {
        super.onStart()

        // load data when app start and back to MainActivity
        dataStu = createDataStudent()

        if (!::adapter.isInitialized) {
            adapter = StudentAdapter(this, dataStu)
            listStudent.adapter = adapter
        } else {
            adapter.clear()
            adapter.addAll(dataStu)
            adapter.notifyDataSetChanged()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listStudent = findViewById(R.id.listInfoStudent)
        val addNewStudentBtn = findViewById<ImageButton>(R.id.btn_custom_add) // btn add new student

        // go to AddStudentActivity
        addNewStudentBtn.setOnClickListener {
            val intent = Intent(this, AddStudentActivity::class.java)
            startActivity(intent)
        }

        // go to AddStudentActivity when click item in list with data of student
        listStudent.setOnItemClickListener { _, _, position, _ ->
            val selectedStudent = dataStu[position]
            val intent = Intent(this, AddStudentActivity::class.java)

            intent.putExtra("NAME_STUDENT", selectedStudent.name) // send name
            intent.putExtra("DATE_STUDENT", selectedStudent.date) // send birthday
            intent.putExtra("CLASS_STUDENT", selectedStudent.idClass)
            intent.putExtra("GENDER_STUDENT", selectedStudent.gender)
            intent.putExtra("CHECK_BUTTON_DELETE", "true")

            startActivity(intent)
        }
    }

    private fun createDataStudent(): ArrayList<Student> {
        // path: /data/data/com.cuogne.studentmanagementapp/files
        val filename = "info.txt"
        val listInfoStudent = ArrayList<Student>()

        try {
            val lines = openFileInput(filename).bufferedReader().readLines() // read all lines in file
            for (line in lines){
                val parts = line.split(",") // split csv

                if (parts.size == 4){
                    val name = parts[0]
                    val date = parts[1]
                    val className = parts[2]
                    val gender = parts[3]
                    listInfoStudent.add(Student(name, className, date, gender))
                }
            }
        }
        catch (e: Exception){
            e.printStackTrace()
        }
        return listInfoStudent
    }
}