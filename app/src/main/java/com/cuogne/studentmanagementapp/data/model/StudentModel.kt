package com.cuogne.studentmanagementapp.data.model

import org.mongodb.kbson.ObjectId

data class StudentModel(
    val idStudent: ObjectId,
    val name: String,
    val grade: String,
    val dateOfBirth: String,
    val gender: String
)