package com.example.todoapp.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import com.example.todoapp.R
import com.example.todoapp.databinding.FragmentCreateToDoBinding
import com.example.todoapp.model.Todo
import com.example.todoapp.viewmodel.DetailTodoViewModel
import com.google.android.material.snackbar.Snackbar


class CreateToDoFragment : Fragment() {
    private lateinit var binding: FragmentCreateToDoBinding
    private lateinit var viewmodel: DetailTodoViewModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        //untuk meng load layout di fragment
        binding = FragmentCreateToDoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewmodel = ViewModelProvider(this).get(DetailTodoViewModel::class.java)

        binding.btnAdd.setOnClickListener{
            //dapetin judul sm notes
            var title = binding.txtTitle.text.toString()
            var notes = binding.txtNotes.text.toString()
            var priority = 0

            //-----------CARA 1, untuk menemukan  radio button mana yang kecentang
//            //cek radio gorup
//            if(binding.radioGroupPriority.checkedRadioButtonId == R.id.radioHigh){
//                priority = 3
//            }else if(binding.radioGroupPriority.checkedRadioButtonId == R.id.radioMedium){
//                priority = 2
//            }else{
//                priority = 1
//            }

            //----------CARA 2, untuk menemukan  radio button mana yang kecentang
            val radio =  view.findViewById<RadioButton>(
                binding.radioGroupPriority.checkedRadioButtonId)
            priority = radio.tag.toString().toInt() //berdasarkan radio tagnya, bisa simpan ke dalam var priority

            val todo = Todo(title, notes, priority)

            viewmodel.addTodo(todo)
            Snackbar.make(it, "Todo created", Snackbar.LENGTH_SHORT).show()

            //destroy posisi teratas pada backstack, artinya kembali ke halaman sebelumnya. Posisi teratas itu ya dia sendiri
            it.findNavController().popBackStack()
        }
    }
}