package com.cuogne.studentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        val saveStudentButton = findViewById<Button>(R.id.btnSaveStudent)           // btn save info of student
        val chooseClassLayout = findViewById<LinearLayout>(R.id.chooseClass)        // layout contains btn choose class
        val classNameTextView = findViewById<TextView>(R.id.idClass)                // text view contains class name
        val genderRadioGroup = findViewById<RadioGroup>(R.id.radioGroupGender)      // radio group of gender
        val fullNameEditText = findViewById<EditText>(R.id.editTextFullName)        // editText contains name of student
        val birthdayEditText = findViewById<EditText>(R.id.editTextBirthday)        // editText contains birthday of student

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
        classNameTextView.text = responseClass // set class student

        if (responseGender != null) {
            for (i in 0 until genderRadioGroup.childCount) {
                val radioButton = genderRadioGroup.getChildAt(i) as RadioButton
                if (radioButton.text.toString() == responseGender) {
                    radioButton.isChecked = true // set gender student
                    break
                }
            }
        }

        // go to ChooseClassActivity
        chooseClassLayout.setOnClickListener {
            val intentChooseClass = Intent(this, ChooseClassActivity::class.java)
            if (classNameTextView.text.isNotEmpty()) {
                intentChooseClass.putExtra("Current Class", classNameTextView.text)
            }
            startActivityForResult(intentChooseClass, 100)
        }

        // display button delete if it is updated
        val deleteStudentButton = findViewById<Button>(R.id.btnDeleteStudent)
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
            val className = classNameTextView.text.toString()

            // check empty
            if (nameStudent.isEmpty() || birthdayStudent.isEmpty() || className.isEmpty() || selectedGenderId == -1) {
                Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // get gender from radio
            val selectedRadioButton = findViewById<RadioButton>(selectedGenderId)
            val genderStudent = selectedRadioButton.text.toString()

            val isSaved = saveInfoStudent(nameStudent, birthdayStudent, className, genderStudent)

            if (isSaved) {
                if (checkButtonDelete == "true"){
                    Toast.makeText(this, "Cập nhật thông tin sinh viên thành công", Toast.LENGTH_SHORT).show()
                }
                else Toast.makeText(this, "Thêm sinh viên mới thành công", Toast.LENGTH_SHORT).show()

                finish() // back to MainActivity
            } else {
                Toast.makeText(this, "Thêm thất bại", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        val classNameTextView = findViewById<TextView>(R.id.idClass)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val response = data?.getStringExtra("SELECTED_CLASS")
            classNameTextView.text = response
            classNameTextView.hint = ""
        }
    }

    private fun saveInfoStudent(
        nameStudent: String,
        dateStudent: String,
        className: String,
        gender: String
    ): Boolean {
        val filename = "info.txt"
        val content = "$nameStudent,$dateStudent,$className,$gender"

        // read file and write it into mutable list
        val lines = try {
            openFileInput(filename).bufferedReader().readLines().toMutableList()
        } catch (e: Exception) {
            mutableListOf()
        }

        val index = lines.indexOfFirst { it.startsWith("$nameStudent,") }

        if (index != -1) {
            lines[index] = content
        } else {
            lines.add(content)
        }

        openFileOutput(filename, MODE_PRIVATE).bufferedWriter().use { writer ->
            writer.write(lines.joinToString("\n"))
        }

        return true
    }

    private fun deleteInfoStudent(nameStudent: String){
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