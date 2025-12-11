package com.cuogne.studentmanagementapp.di

import com.cuogne.studentmanagementapp.data.local.StudentRealm
import io.realm.kotlin.RealmConfiguration

object RealmConfig {
    fun config(): RealmConfiguration{
        return RealmConfiguration.Builder(schema = setOf(StudentRealm::class))
            .name("db_student")
            .build()
    }
}