package com.cuogne.studentmanagementapp

import Student
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration
import io.realm.kotlin.ext.query
import org.mongodb.kbson.ObjectId // Thêm import này cho ObjectId

object RealmDatabase {

    private val config = RealmConfiguration.Builder(schema = setOf(Student::class))
        .schemaVersion(1)
        .build()

    private val realm: Realm = Realm.open(config)

    fun getAllStudent(): List<Student> {
        return realm.query<Student>().find()
    }

    fun getStudentById(idHexString: String): Student? {
        val objectId = ObjectId(idHexString)
        return realm.query<Student>("_id == $0", objectId).first().find()
    }


    fun addStudent(name: String, idClass: String, date: String, gender: String) {
        realm.writeBlocking {
            copyToRealm(Student(name = name, idClass = idClass, date = date, gender = gender))
        }
    }


    fun updateStudent(idHexString: String, name: String, idClass: String, date: String, gender: String) {
        realm.writeBlocking {
            val objectId = ObjectId(idHexString)
            val studentToUpdate = query<Student>("_id == $0", objectId).first().find()
            studentToUpdate?.apply {
                this.name = name
                this.idClass = idClass
                this.date = date
                this.gender = gender
            }
        }
    }


    fun deleteStudent(idHexString: String) {
        realm.writeBlocking {
            val objectId = ObjectId(idHexString)
            val studentToDelete = query<Student>("_id == $0", objectId).first().find()
            studentToDelete?.let {
                delete(it)
            }
        }
    }
}