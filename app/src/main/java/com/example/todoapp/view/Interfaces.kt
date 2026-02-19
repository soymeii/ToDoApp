package com.example.todoapp.view

import android.view.View
import android.widget.CompoundButton
import com.example.todoapp.model.Todo

//pake type "File" biar bisa isinya banyak interfaces

interface TodoListListener{
    //holder.binding.checkTask.setOnCheckedChangeListener { btn, isChecked -> [TODOLIST ADAPTER]
    //dari code diatas bisa dilihat dia minta parameter btn dan isChecked. Nah cb itu checkbox itu sendiri, dan isChecked itu true or false
    fun onTodoCheck(cb: CompoundButton,
                        isChecked: Boolean,
                        obj: Todo)

    fun onClick(v: View)
}

interface EditTodoListener{
    fun onRadioClick(v: View)
    fun onClick(v: View)
}
