package com.example.todoapp.view

import com.example.todoapp.model.Todo

//di dalam interface itu gaada body function
//fun .. { }
//cmn bisa deklarasi nama function saja

interface TodoItemListener {
    fun onTodoChecked(todo: Todo)
}