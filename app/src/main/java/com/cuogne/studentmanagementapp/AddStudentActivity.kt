package com.cuogne.studentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {
    private lateinit var saveStudentButton: Button
    private lateinit var genderRadioGroup: RadioGroup
    private lateinit var fullNameEditText: EditText
    private lateinit var birthdayEditText: EditText
    private lateinit var deleteStudentButton: Button
    private lateinit var spinnerClass: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        saveStudentButton = findViewById(R.id.btnSaveStudent)           // btn save info of student
        genderRadioGroup = findViewById(R.id.radioGroupGender)          // radio group of gender
        fullNameEditText = findViewById(R.id.editTextFullName)          // editText contains name of student
        birthdayEditText = findViewById(R.id.editTextBirthday)          // editText contains birthday of student
        deleteStudentButton = findViewById(R.id.btnDeleteStudent)       // btn delete student
        spinnerClass = findViewById(R.id.spinnerClass)                  // spinner

        val data = intent // receive intent from MainActivity

        // data of student
        val responseName = data?.getStringExtra("NAME_STUDENT")
        val responseDate = data?.getStringExtra("DATE_STUDENT")
        val responseClass = data?.getStringExtra("CLASS_STUDENT")
        val responseGender = data?.getStringExtra("GENDER_STUDENT")

        // check button delete
        val checkButtonDelete = data?.getStringExtra("CHECK_BUTTON_DELETE")

        // set data to view
        fullNameEditText.setText(responseName) // set name student
        birthdayEditText.setText(responseDate) // set date student

        if (responseGender != null) {
            for (i in 0 until genderRadioGroup.childCount) {
                val radioButton = genderRadioGroup.getChildAt(i) as RadioButton
                if (radioButton.text.toString() == responseGender) {
                    radioButton.isChecked = true // set gender student
                    break
                }
            }
        }

        // update class on spinner
        val initialClass = responseClass ?: "Choose a class"
        val initialAdapter = ArrayAdapter(
            this,
            R.layout.custom_spinner,
            listOf(initialClass)
        )
        spinnerClass.adapter = initialAdapter

        // click spinner -> open ChooseClassActivity
        spinnerClass.setOnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {

                val intentChooseClass = Intent(this, ChooseClassActivity::class.java)

                val currentClass = spinnerClass.selectedItem?.toString()
                if (!currentClass.isNullOrEmpty() && currentClass != "Choose a class") {
                    intentChooseClass.putExtra("Current Class", currentClass)
                }
                startActivityForResult(intentChooseClass, 100)
                true
            } else {
                false
            }
        }

        // display button delete if it is updated
        deleteStudentButton.visibility = if (checkButtonDelete == "true") View.VISIBLE else View.GONE

        // delete student
        deleteStudentButton.setOnClickListener {
            deleteInfoStudent(fullNameEditText.text.toString())
            Toast.makeText(this, "Xóa sinh viên thành công", Toast.LENGTH_SHORT).show()
            finish()
        }

        // btn save info student into file text
        saveStudentButton.setOnClickListener {
            // get gender from radio which is checked by user
            val selectedGenderId = genderRadioGroup.checkedRadioButtonId

            // data
            val nameStudent = fullNameEditText.text.toString()
            val birthdayStudent = birthdayEditText.text.toString()
            val className = spinnerClass.selectedItem.toString()

            // check empty
            if (nameStudent.isEmpty() || birthdayStudent.isEmpty() || className.isEmpty() || selectedGenderId == -1) {
                Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // get gender from radio
            val selectedRadioButton = findViewById<RadioButton>(selectedGenderId)
            val genderStudent = selectedRadioButton.text.toString()

            val isSaved = saveInfoStudent(nameStudent, birthdayStudent, className, genderStudent, responseName, responseDate, responseClass, responseGender)

            if (isSaved) {
                if (checkButtonDelete == "true") {
                    Toast.makeText(this, "Cập nhật thông tin sinh viên thành công", Toast.LENGTH_SHORT).show()
                } else Toast.makeText(this, "Thêm sinh viên mới thành công", Toast.LENGTH_SHORT).show()

                finish() // back to MainActivity
            } else {
                Toast.makeText(this, "Thêm thất bại", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // receive class from ChooseClassActivity
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val response = data?.getStringExtra("SELECTED_CLASS")

            // update spinner
            val adapter = ArrayAdapter(
                this,
                R.layout.custom_spinner,
                listOf(response ?: "Choose a class")
            )
            spinnerClass.adapter = adapter
        }
    }

    private fun saveInfoStudent(
        nameStudent: String,
        dateStudent: String,
        className: String,
        gender: String,
        originalName: String?,
        originalDate: String?,
        originalClass: String?,
        originalGender: String?
    ): Boolean {
        val filename = "info.txt"
        val newContent = "$nameStudent,$dateStudent,$className,$gender"

        // read file and write it into mutable list
        val lines = try {
            openFileInput(filename).bufferedReader().readLines().toMutableList()
        } catch (e: Exception) {
            mutableListOf()
        }

        var index = -1

        val originalContent = if (originalName != null) {
            "$originalName,$originalDate,$originalClass,$originalGender"
        } else {
            null
        }

        if (originalContent != null) {
            index = lines.indexOfFirst { it == originalContent }
        } else {
            // nothing
        }

        if (index != -1) {
            lines[index] = newContent
        } else {
            lines.add(newContent)
        }

        openFileOutput(filename, MODE_PRIVATE).bufferedWriter().use { writer ->
            writer.write(lines.joinToString("\n"))
        }

        return true
    }

    private fun deleteInfoStudent(nameStudent: String) {
        val filename = "info.txt"
        val lines = try {
            openFileInput(filename).bufferedReader().readLines().toMutableList()
        } catch (e: Exception) {
            mutableListOf()
        }

        val index = lines.indexOfFirst { it.startsWith("$nameStudent,") }

        if (index != -1) {
            lines.removeAt(index)
        }
        openFileOutput(filename, MODE_PRIVATE).bufferedWriter().use { writer ->
            writer.write(lines.joinToString("\n"))
        }
    }
}