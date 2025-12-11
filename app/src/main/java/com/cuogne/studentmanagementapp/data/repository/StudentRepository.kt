package com.cuogne.studentmanagementapp.data.repository

import com.cuogne.studentmanagementapp.data.local.StudentRealm
import com.cuogne.studentmanagementapp.data.model.StudentModel
import io.realm.kotlin.Realm
import org.mongodb.kbson.ObjectId

class StudentRepository(private val realm: Realm) {
    fun getAll(): List<StudentModel> {
        val res = realm.query(StudentRealm::class).find()

        return res.map {entity -> StudentModel(
            idStudent = entity.idStudent,
            name = entity.name,
            grade = entity.grade,
            dateOfBirth = entity.dateOfBirth,
            gender = entity.gender
        )}
    }

    fun getById(idHexString: String): StudentModel? {
        val id = ObjectId(idHexString)
        val res = realm.query(StudentRealm::class, "idStudent == $0", id).first().find()
        return StudentModel(
            idStudent = res?.idStudent ?: ObjectId(),
            name = res?.name ?: "",
            grade = res?.grade ?: "",
            dateOfBirth = res?.dateOfBirth ?: "",
            gender = res?.gender ?: "",
        )
    }

    fun add(newStudent: StudentModel){
        realm.writeBlocking {
            copyToRealm(StudentRealm(
                name = newStudent.name,
                grade = newStudent.grade,
                dateOfBirth = newStudent.dateOfBirth,
                gender = newStudent.gender
            ))
        }
    }

    fun update(id: ObjectId, updateStudent: StudentModel){
        realm.writeBlocking {
            val studentToUpdate = query(StudentRealm::class, "idStudent == $0", id).first().find()
            studentToUpdate?.apply {
                name = updateStudent.name
                grade = updateStudent.grade
                dateOfBirth = updateStudent.dateOfBirth
                gender = updateStudent.gender
            }
        }
    }

    fun delete(id: ObjectId){
        realm.writeBlocking {
            val studentToDelete = query(StudentRealm::class, "idStudent == $0", id).first().find()
            studentToDelete?.let {
                delete(it)
            }
        }
    }
}