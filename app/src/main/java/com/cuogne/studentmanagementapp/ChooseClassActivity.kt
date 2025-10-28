package com.cuogne.studentmanagementapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChooseClassActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_choose_class)

        val btnSaveChooseClass = findViewById<Button>(R.id.btnSaveChooseClass)  // btn Save Class
        val listViewClass = findViewById<ListView>(R.id.listInfoClass)          // layout of list view class

        // init data of class
        val dataClass = createDataClass()

        // adapter custom for list view
        val adapterClass = ClassAdapter(this, dataClass)
        listViewClass.adapter = adapterClass

        // view to highlight option
        var lastSelectedView: android.view.View? = null
        var posSelectedClass: Int? = null

        // receive intent from AddStudentActivity
        val intentFromAddStudent = intent
        val currentClass = intentFromAddStudent.getStringExtra("Current Class")

        if (currentClass != null){
            val posCurClass = dataClass.indexOf(currentClass)

            // if there was a class before
            if (posCurClass != -1){
                listViewClass.setItemChecked(posCurClass, true)

                // highlight option
                listViewClass.post {
                    val viewToSelect = listViewClass.getChildAt(posCurClass - listViewClass.firstVisiblePosition)
                    viewToSelect?.setBackgroundColor(Color.LTGRAY)
                    lastSelectedView = viewToSelect
                }
                posSelectedClass = posCurClass
            }
            else {
                Toast.makeText(this, "Lớp học không hợp lệ", Toast.LENGTH_SHORT).show()
            }
        }

        listViewClass.choiceMode = ListView.CHOICE_MODE_SINGLE // single choice in listview
        listViewClass.setOnItemClickListener { parent, view, position, id ->
            lastSelectedView?.setBackgroundColor(Color.TRANSPARENT)
            view.setBackgroundColor(Color.LTGRAY) // set color for selected item (user clicked)
            lastSelectedView = view

            listViewClass.setItemChecked(position, true)
            posSelectedClass = position
        }

        // back to AddStudentActivity
        btnSaveChooseClass.setOnClickListener {
            if (posSelectedClass != null){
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