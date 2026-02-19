package com.example.todoapp.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity //Room will create “todo” table in database
data class Todo (
    @ColumnInfo(name="title") //specify a column name for the field in table database || Optional, kalau nama di db sm disini beda. In this case ga guna soalnya nama nya sama wkwk
    var title:String,

    @ColumnInfo(name="notes")
    var notes:String,

    @ColumnInfo(name="priority")
    var priority:Int
){
    @PrimaryKey(autoGenerate = true) //Each entity class requires one primary key. Autogenerate (Auto increment (?) ) config set to true to let SQLite generate the unique id
    var uuid:Int =0

}


// how to make this?
// model > klik kanan > new > kotlin class file > pilih yang "File" --> fungsi nya berisikan banyak class, biasanya kan buat satu" perclass
