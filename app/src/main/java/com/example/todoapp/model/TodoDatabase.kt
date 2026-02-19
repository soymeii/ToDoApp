package com.example.todoapp.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.todoapp.util.DB_NAME
import com.example.todoapp.util.MIGRATION_1_2

//!!DB singleton CMN BOLEH SATU, kalau yang lain boleh banyak

//Marks a class as a RoomDatabase. Entities config is used to put entity (table) inside database. Version is used for migration purpose.
@Database(entities = arrayOf(Todo::class), version =  2) //array of bisa diisi banyak tabel
abstract class TodoDatabase : RoomDatabase() {
    abstract fun todoDao(): TodoDao

    companion object {
        //Volatile meaning that writes to this field are immediately made visible to other threads
        @Volatile private var instance: TodoDatabase ?= null
        private val LOCK = Any()

        fun buildDatabase(context: Context) =
            //Database Builder requires context, database class, and database name as String
            Room.databaseBuilder(
                context.applicationContext,
                TodoDatabase::class.java,
                "newtododb")
                .addMigrations(MIGRATION_1_2) //tambahin ini
                .build()


        //invoked = special methode that triggered when the object is initialized
        operator fun invoke(context:Context) {
            if(instance == null) {
                //synchronized = A thread that enters a synchronized method obtains a lock (an object being locked is the instance of the containing class) and no other thread can enter the method until the lock is released.
                synchronized(LOCK) {
                    instance ?: buildDatabase(context).also {
                        instance = it
                    }
                }
            }
        }



    }

}