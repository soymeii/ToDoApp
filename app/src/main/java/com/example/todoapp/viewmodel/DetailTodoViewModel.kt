package com.example.todoapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.todoapp.model.Todo
import com.example.todoapp.model.TodoDatabase
import com.example.todoapp.util.buildDB
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class DetailTodoViewModel(application: Application)
    : AndroidViewModel(application), CoroutineScope {

    private val job = Job()
    val todoLD = MutableLiveData<Todo>()

    //untuk menambahkan to do baru, bakalan pakai fungsi insert
    //fun addTodo(list:List<Todo>) //kalau banyak to do list
    fun addTodo(todo: Todo)
    {
        launch {
            //val db = TodoDatabase.buildDatabase(getApplication())
            val db = buildDB(getApplication())
            db.todoDao().insertAll(todo)
            //db.todoDao().insertAll(*list.toTypedArray()) //KALAU BANYAK TO DO LIST
        }
    }

    //SELECT SINGLE TO DO
    fun fetch(uuid:Int) {
        launch {
            val db = buildDB(getApplication())
            todoLD.postValue(db.todoDao().selectTodo(uuid))
        }
    }

    //SAVE CHANGES (yg dicomment" itu cara lain)
//    fun update(title:String, notes:String, priority:Int, uuid:Int) {
    fun update(todo: Todo) {
        launch {
            val db = buildDB(getApplication())
//            db.todoDao().update(title, notes, priority, uuid)
            db.todoDao().updateTodo(todo)
        }
    }



    override val coroutineContext: CoroutineContext
        get() = job + Dispatchers.IO
}