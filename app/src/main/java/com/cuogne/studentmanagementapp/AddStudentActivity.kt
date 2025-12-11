package com.cuogne.studentmanagementapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class AddStudentActivity : AppCompatActivity() {
    private lateinit var saveStudentButton: Button
    private lateinit var deleteStudentButton: Button
    private lateinit var genderRadioGroup: RadioGroup
    private lateinit var fullNameEditText: EditText
    private lateinit var birthdayEditText: EditText
    private lateinit var spinnerClass: Spinner
    private var currentStudentId: String? = null
    private lateinit var btnWebView: Button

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
        btnWebView = findViewById(R.id.btnWebView)
    }

    private fun receiveIntentData() {
        currentStudentId = intent.getStringExtra("STUDENT_ID")
    }

    private fun setupUI() {
        lifecycleScope.launch {
            if (currentStudentId != null) {
                try {
                    val student = RealmDatabase.getStudentById(currentStudentId!!)

                    if (student != null) {
                        fullNameEditText.setText(student.name)
                        birthdayEditText.setText(student.date)
                        setupClassSpinner(student.idClass)
                        setupGenderSelection(student.gender)

                        // visible button if has data
                        deleteStudentButton.visibility = View.VISIBLE
                        btnWebView.visibility = View.VISIBLE
                    } else {
                        Toast.makeText(this@AddStudentActivity, "Không tìm thấy sinh viên để chỉnh sửa.", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@AddStudentActivity, "Lỗi khi tải dữ liệu sinh viên: ${e.message}", Toast.LENGTH_LONG).show()
                    e.printStackTrace()
                    finish()
                }
            } else {
                setupClassSpinner(null)
                deleteStudentButton.visibility = View.GONE
            }
        }

        // btn delete
        deleteStudentButton.setOnClickListener {
            handleDelete()
        }

        // btn save
        saveStudentButton.setOnClickListener {
            handleSave()
        }

        // btn go to web view
        btnWebView.setOnClickListener {
            val intent = Intent(this, WebViewActivity::class.java)
            intent.putExtra("name", fullNameEditText.text.toString())
            intent.putExtra("birthday", birthdayEditText.text.toString())
            intent.putExtra("class", spinnerClass.selectedItem.toString())
            intent.putExtra("gender", findViewById<RadioButton>(genderRadioGroup.checkedRadioButtonId).text.toString())
            startActivity(intent)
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
        currentStudentId?.let { id ->
            RealmDatabase.deleteStudent(id)
            Toast.makeText(this@AddStudentActivity, "Xóa sinh viên thành công", Toast.LENGTH_SHORT).show()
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

        if (currentStudentId != null) {
            RealmDatabase.updateStudent(
                idHexString = currentStudentId!!,
                name = name,
                idClass = className,
                date = birthday,
                gender = gender
            )
            Toast.makeText(this@AddStudentActivity, "Cập nhật thông tin thành công", Toast.LENGTH_SHORT).show()
        } else {
            RealmDatabase.addStudent(
                name = name,
                idClass = className,
                date = birthday,
                gender = gender
            )
            Toast.makeText(this@AddStudentActivity, "Thêm sinh viên mới thành công", Toast.LENGTH_SHORT).show()
        }
        finish()
    }
}
