import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.databinding.TodoItemLayoutBinding
import com.example.todoapp.model.Todo
import com.example.todoapp.view.ToDoListFragmentDirections
import com.example.todoapp.view.TodoItemListener
import com.example.todoapp.view.TodoListListener

class TodoListAdapter(val todoList:ArrayList<Todo>, val listener: TodoItemListener)
    : RecyclerView.Adapter<TodoListAdapter.TodoViewHolder>(), TodoListListener {
    class TodoViewHolder(var binding: TodoItemLayoutBinding):
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        var binding = TodoItemLayoutBinding.inflate(
            LayoutInflater.from(parent.context), parent,false)
        return TodoViewHolder(binding)

    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int)
    {
//        holder.binding.checkTask.text = todoList[position].title
//
//        //kalau checkbox dipencet
//        holder.binding.checkTask.setOnCheckedChangeListener { btn, isChecked ->
//            if (btn.isPressed && isChecked) {
//                listener.onTodoChecked(todoList[position]) //dengan mengambil ini, artinya menginfo kah "eh fragment saya memencet onTodoCheck". Nanti yang nge delete itu fragment, adapter cmn nyuruh ngapusin
//            }
//        }
//        holder.binding.checkTask.isChecked = false
//        holder.binding.imgEdit.setOnClickListener {
//            val action =
//                ToDoListFragmentDirections.actionEditTodoFragment(todoList[position].uuid)
//
//            it.findNavController().navigate(action)
//        }

        //untuk akses UI atau mengisi variable todo yang ada di dlm layout
        holder.binding.todo = todoList[position]
        holder.binding.listener = this
        holder.binding.checkTask.isChecked = false //(buat ngilangin bug)


    }

    override fun getItemCount() = todoList.size

    fun updateTodoList(newTodoList: List<Todo>) {
        todoList.clear()
        todoList.addAll(newTodoList)
        notifyDataSetChanged()
    }

    override fun onTodoCheck(cb: CompoundButton, isChecked: Boolean, obj: Todo) {
        if (cb.isPressed && isChecked) {
                listener.onTodoChecked(obj)
            }
    }

    override fun onClick(v: View) {
        val uuid = v.tag.toString().toInt()
        val action = ToDoListFragmentDirections.actionEditTodoFragment(uuid)
        v.findNavController().navigate(action)

    }

}
