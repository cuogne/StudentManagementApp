package com.cuogne.studentmanagementapp

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddStudentActivity : AppCompatActivity() {
    private lateinit var saveStudentButton: Button
    private lateinit var deleteStudentButton: Button
    private lateinit var genderRadioGroup: RadioGroup
    private lateinit var fullNameEditText: EditText
    private lateinit var birthdayEditText: EditText
    private lateinit var spinnerClass: Spinner
    private var originalStudent: Student? = null // data of original student

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        initViews()
        receiveIntentData()
        setupUI()
    }

    private fun initViews() {
        saveStudentButton = findViewById(R.id.btnSaveStudent)
        deleteStudentButton = findViewById(R.id.btnDeleteStudent)
        genderRadioGroup = findViewById(R.id.radioGroupGender)
        fullNameEditText = findViewById(R.id.editTextFullName)
        birthdayEditText = findViewById(R.id.editTextBirthday)
        spinnerClass = findViewById(R.id.spinnerClass)
    }

    private fun receiveIntentData() {
        // receive data from MainActivity
        // because send and write data in json, use Parcelable
        originalStudent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("STUDENT_DATA", Student::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("STUDENT_DATA")
        }
    }

    private fun setupUI() {
        if (originalStudent != null) {
            val student = originalStudent!!
            fullNameEditText.setText(student.name)
            birthdayEditText.setText(student.date)
            setupClassSpinner(student.idClass)
            setupGenderSelection(student.gender)
            deleteStudentButton.visibility = View.VISIBLE
        } else {
            setupClassSpinner(null)
            deleteStudentButton.visibility = View.GONE
        }

        // btn delete
        deleteStudentButton.setOnClickListener {
            handleDelete()
        }

        // btn save
        saveStudentButton.setOnClickListener {
            handleSave()
        }
    }

    private fun setupClassSpinner(selectedClass: String?) {
        val classList = listOf(
            "23HTTT", "23KTPM1", "23KTPM2", "23MMT", "23KHMT1", "23KHMT2",
            "23CNTT", "23TGMT", "23TNT", "23APCS", "23KHDL", "23ATTT", "23KTMT"
        )

        ArrayAdapter(
            this,
            R.layout.custom_spinner,
            classList
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerClass.adapter = adapter
        }

        selectedClass?.let {
            val position = classList.indexOf(it)
            if (position >= 0) {
                spinnerClass.setSelection(position)
            }
        }
    }

    private fun setupGenderSelection(selectedGender: String?) {
        selectedGender?.let { gender ->
            // duyet qua tung radio con
            for (i in 0 until genderRadioGroup.childCount) {
                val radioButton = genderRadioGroup.getChildAt(i) as RadioButton
                if (radioButton.text.toString().equals(gender, ignoreCase = true)) {
                    radioButton.isChecked = true
                    break
                }
            }
        }
    }

    private fun handleDelete() {
        originalStudent?.let {
            HandleJsonFile.deleteStudent(this, it)
            Toast.makeText(this, "Xóa sinh viên thành công", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun handleSave() {
        val name = fullNameEditText.text.toString().trim()
        val birthday = birthdayEditText.text.toString().trim()
        val className = spinnerClass.selectedItem.toString()
        val selectedGenderId = genderRadioGroup.checkedRadioButtonId

        if (name.isEmpty() || birthday.isEmpty() || className.isEmpty() || selectedGenderId == -1) {
            Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val gender = findViewById<RadioButton>(selectedGenderId).text.toString()
        val studentToSave = Student(
            name = name,
            idClass = className,
            date = birthday,
            gender = gender
        )

        HandleJsonFile.saveStudent(this, studentToSave, originalStudent)

        val msg = if (originalStudent != null) {
            "Cập nhật thông tin thành công"
        } else {
            "Thêm sinh viên mới thành công"
        }

        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        finish()
    }
}
