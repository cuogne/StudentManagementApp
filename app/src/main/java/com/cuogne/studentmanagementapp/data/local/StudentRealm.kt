package com.cuogne.studentmanagementapp.data.local

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.ObjectId

open class StudentRealm(
    @PrimaryKey
    var idStudent: ObjectId = ObjectId(),
    var name: String,
    var grade: String,
    var dateOfBirth: String,
    var gender: String
) : RealmObject