// File: HandleJsonFile.kt
package com.cuogne.studentmanagementapp

import android.content.Context
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.io.IOException

object HandleJsonFile {

    private const val FILE_NAME = "students.json"

    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    fun readStudents(context: Context): MutableList<Student> {
        val file = File(context.filesDir, FILE_NAME)
        if (!file.exists()) {
            return mutableListOf()
        }
        return try {
            val jsonString = file.readText()
            if (jsonString.isBlank()) {
                mutableListOf()
            }
            else json.decodeFromString(jsonString)

        } catch (e: IOException) {
            e.printStackTrace()
            mutableListOf()
        }
    }

    private fun writeStudents(context: Context, students: List<Student>) {
        try {
            val file = File(context.filesDir, FILE_NAME)
            val jsonString = json.encodeToString(students)
            file.writeText(jsonString)
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun saveStudent(context: Context, studentToSave: Student, originalStudent: Student?) {
        val students = readStudents(context)

        if (originalStudent != null) {
            val index = students.indexOfFirst { it.id == originalStudent.id }
            if (index != -1) {
                students[index] = studentToSave.copy(id = originalStudent.id)
            } else {
                students.add(studentToSave)
            }
        } else {
            students.add(studentToSave)
        }

        writeStudents(context, students)
    }

    fun deleteStudent(context: Context, studentToDelete: Student) {
        val students = readStudents(context)
        val updatedStudents = students.filterNot { it.id == studentToDelete.id }
        writeStudents(context, updatedStudents)
    }
}
