package com.cuogne.studentmanagementapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChooseClassActivity : AppCompatActivity() {
    private lateinit var btnSaveChooseClass: Button    // btn Save Class
    private lateinit var listViewClass: ListView       // layout of list view class
    private lateinit var adapterClass: ClassAdapter    // adapter custom for list view

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_choose_class)

        // init views
        btnSaveChooseClass = findViewById(R.id.btnSaveChooseClass)
        listViewClass = findViewById(R.id.listInfoClass)

        // init data of class
        val dataClass = createDataClass()

        // adapter custom for list view
        adapterClass = ClassAdapter(this, dataClass)
        listViewClass.adapter = adapterClass

        // receive intent contains current class from AddStudentActivity
        val intentFromAddStudent = intent
        val currentClass = intentFromAddStudent.getStringExtra("Current Class")

        if (currentClass != null){
            val posCurClass = dataClass.indexOf(currentClass) // position

            // if there was a class before
            if (posCurClass != -1){
                adapterClass.selectedPosition = posCurClass
                listViewClass.setSelection(posCurClass)
            }
        }

        listViewClass.setOnItemClickListener { parent, view, position, id ->
            adapterClass.selectedPosition = position // update position
            adapterClass.notifyDataSetChanged()
        }

        // back to AddStudentActivity
        btnSaveChooseClass.setOnClickListener {
            val posSelectedClass = adapterClass.selectedPosition
            if (posSelectedClass != -1){
                // get name of class from position
                val selectedClassName = adapterClass.getItem(posSelectedClass) as String

                // using intent to send data to AddStudentActivity
                val resultIntent = Intent()
                resultIntent.putExtra("SELECTED_CLASS", selectedClassName)
                setResult(RESULT_OK, resultIntent)
                finish()
            }
            else {
                Toast.makeText(this, "Vui lòng chọn lớp học", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun createDataClass(): ArrayList<String> {
        val listClass = ArrayList<String>()
        listClass.add("23HTTT")
        listClass.add("23KTPM1")
        listClass.add("23KTPM2")
        listClass.add("23MMT")
        listClass.add("23KHMT")
        listClass.add("23CNTT")
        listClass.add("23TGMT")
        listClass.add("23TNT")
        listClass.add("23APCS")
        listClass.add("23KHDL")
        listClass.add("23ATTT")

        return listClass
    }
}