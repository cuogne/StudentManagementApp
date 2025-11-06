@file:OptIn(kotlinx.serialization.InternalSerializationApi::class)
package com.cuogne.studentmanagementapp

import kotlinx.serialization.Serializable
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Serializable
@Parcelize
data class Student(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val idClass: String,
    val date: String,
    val gender: String
) : Parcelable
