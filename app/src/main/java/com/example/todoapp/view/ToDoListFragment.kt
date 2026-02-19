package com.example.todoapp.view

import TodoListAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.R
import com.example.todoapp.databinding.FragmentCreateToDoBinding
import com.example.todoapp.databinding.FragmentToDoListBinding
import com.example.todoapp.model.Todo
import com.example.todoapp.viewmodel.ListTodoViewModel

class ToDoListFragment : Fragment(), TodoItemListener{
    private lateinit var binding: FragmentToDoListBinding
    private var adapter: TodoListAdapter = TodoListAdapter(arrayListOf(), this)
    private lateinit var viewmodel : ListTodoViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentToDoListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //initialize viewmodel
        viewmodel = ViewModelProvider(this)[ListTodoViewModel::class.java]
        viewmodel.refresh() //select todo, hasil live nya di simpen di live data

        observeViewModel() //dari hasil live data di tampilin di adapternya

        //init recycle view
        binding.recViewTodo.layoutManager = LinearLayoutManager(context)
        binding.recViewTodo.adapter = adapter


        binding.btnFab.setOnClickListener{
            val action = ToDoListFragmentDirections.actionCreateTodo()
            it.findNavController().navigate(action)
        }
    }

    fun observeViewModel(){
        //ada 3 live data
        //mendengarkan atau memantau todoLD (kalau ada databaru or etc akan ke trigger)
        viewmodel.todoLD.observe(viewLifecycleOwner, Observer {
            //meng-update adapter agar isi recycler view muncul / diperbaharui
            adapter.updateTodoList(it)

            //pertama kali jalan itu it nya kosong
            if(it.isEmpty()) {
                binding.recViewTodo.visibility = View.GONE
                binding.txtError.text = "Your todo still empty."
            } else {
                binding.recViewTodo.visibility = View.VISIBLE
            }

        })

        //dengerin kondisi progress bar
        viewmodel.loadingLD.observe(viewLifecycleOwner, Observer {
            if(it == false) {
                binding.progressLoad.visibility = View.GONE
            } else {
                binding.progressLoad.visibility = View.VISIBLE
            }
        })

        //dengerin kondisi error
        viewmodel.todoLoadErrorLD.observe(viewLifecycleOwner, Observer {
            if (it == false) {
                binding.txtError.visibility = View.GONE
            } else {
                binding.txtError.visibility = View.VISIBLE
                binding.txtError.text = "Unable to show todo"
            }
        })

    }

    override fun onTodoChecked(todo: Todo) {
        viewmodel.clearTask(todo)
    }

}