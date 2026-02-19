package com.example.todoapp.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

//Data Access Objects are the main classes where you define your database interactions. They can include a variety of query methods.
@Dao
interface TodoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(vararg todo:Todo) //will insert its parameters into the database
    //vararg artinya boleh nyemplungin 10todo/100todo. --> insertAll(A,B,C,D....)
    //kalau engga dia harus insertkan todo1=..,todo2=..,..++ pakai sesuai jmlh parameternya

    // FREE QUERY
    @Query("SELECT * FROM todo ORDER BY priority DESC") //This query is verified at compile time by Room to ensure that it compiles fine against the database.
    fun selectAllTodo(): List<Todo>

    // FREE QUERY WITH PARAMETER
    @Query("SELECT * FROM todo WHERE uuid= :id") //The arguments of the method will be bound to the bind arguments in the SQL statement.
    fun selectTodo(id:Int): Todo

    @Delete
    fun deleteTodo(todo:Todo)
//   cara 1 - untuk update
    @Query("UPDATE todo SET title=:title, notes=:notes, priority=:priority " +
            "WHERE uuid = :id")
    fun update(title:String, notes:String, priority:Int, id:Int)

//    cara 2 - untuk update
    @Update
    fun updateTodo(todo:Todo)



}


//saran satu DAO itu satu class. Tabel ukur berarti DAO nya satu