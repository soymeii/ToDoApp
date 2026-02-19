package com.example.todoapp.util

import android.content.Context
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.todoapp.model.TodoDatabase


val DB_NAME = "tododb"

fun buildDB(context: Context): TodoDatabase {
    val db = TodoDatabase.buildDatabase(context)
    return db
}
// DATABASE MIGRATION

//STEP 1. Define Migration Policy (method)
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL(
            "ALTER TABLE todo ADD COLUMN priority INTEGER DEFAULT 3 not null")

//  default 3 artinya user lama yang uda bikin 100 to do, trus dia update, otomatis high priorty
//  kenapa interge? kenapa 3? kenapa not null? UJIAN

//  Database migration hanya terjadi ketika user lawas trus upgrade
//  Database tidak ada migration kalau km user baru trus baru install
    }
}

//STEP 2. ada di TodoDatabase.kt
