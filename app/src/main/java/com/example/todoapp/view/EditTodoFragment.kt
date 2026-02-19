package com.example.todoapp.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import com.example.todoapp.R
import com.example.todoapp.databinding.FragmentCreateToDoBinding
import com.example.todoapp.model.Todo
import com.example.todoapp.viewmodel.DetailTodoViewModel
import com.google.android.material.snackbar.Snackbar

class EditTodoFragment : Fragment(), EditTodoListener{
    private lateinit var binding:FragmentCreateToDoBinding
    private lateinit var viewModel: DetailTodoViewModel

    override fun onCreateView(inflater: LayoutInflater, container:
    ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentCreateToDoBinding.inflate(inflater,container,
            false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this).get(DetailTodoViewModel::class.java)

        //init view model
        binding.txtJudulTodo.text = "Edit Todo"
        binding.btnAdd.text = "Save Changes"

        // init listener data binding
        binding.listener = this

        // retrieve the argument from clicked imgEdit
        val uuid = EditTodoFragmentArgs.fromBundle(requireArguments()).uuid
        // pass the uuid argument to DetailViewModel (fetch function)
                viewModel.fetch(uuid)
        // start to observe from LiveData and
        // put the data into the TextViews
                observeViewModel()

        var priority = 0
        val radio =  view.findViewById<RadioButton>(
            binding.radioGroupPriority.checkedRadioButtonId)
        priority = radio.tag.toString().toInt()

        //simpan todo
        /*binding.btnAdd.setOnClickListener{
            val todo = Todo(binding.txtTitle.text.toString(), binding.txtNotes.text.toString(), priority)
            todo.uuid = uuid
            viewModel.update(todo)

            // bisa pake SNACKBAR JUGA
            Toast.makeText(view.context, "Todo updated", Toast.LENGTH_SHORT).show()
            Navigation.findNavController(it).popBackStack()

        }*/

    }

    fun observeViewModel() {
        viewModel.todoLD.observe(viewLifecycleOwner, Observer {
            //update UI
            binding.todo = it
            /*binding.txtTitle.setText(it.title)
            binding.txtNotes.setText(it.notes)
            when(it.priority){
                1 -> binding.radioLow.isChecked = true
                2 -> binding.radioMedium.isChecked = true
                else -> binding.radioHigh.isChecked = true
            }*/
        })

    }

    override fun onRadioClick(v: View) {
        val priority = v.tag.toString().toInt()
        binding.todo.priority = priority

    }

    override fun onClick(v: View) {
        viewModel.update(binding.todo!!)
        //Toast.makeText(v.context, "Todo Updated", Toast.LENGTH_SHORT).show()
        Snackbar.make(v, "Todo updated", Snackbar.LENGTH_SHORT).show()
        v.findNavController().popBackStack()

    }


}