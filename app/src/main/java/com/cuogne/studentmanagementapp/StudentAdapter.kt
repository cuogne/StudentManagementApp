package com.cuogne.studentmanagementapp

import Student
import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val context: Activity,
    private val listStudent: ArrayList<Student>,
): RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    var onItemClick: ((Student) -> Unit)? = null // lambda function to handle click event

    inner class ViewHolder(listStudentView: View): RecyclerView.ViewHolder(listStudentView){
        // get attribute of student
        val name: TextView = listStudentView.findViewById(R.id.nameStudent)
        val grade: TextView = listStudentView.findViewById(R.id.classStudent)
        val dateAndGender: TextView = listStudentView.findViewById(R.id.DateAndGender)

        init {
            listStudentView.setOnClickListener {
                onItemClick?.invoke(listStudent[getAbsoluteAdapterPosition()])
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val inflater = context.layoutInflater
        val layoutId = if (viewType == 1)
            R.layout.info_student_with_grid_view
        else
            R.layout.info_student_with_linear

        val view = inflater.inflate(layoutId, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.name.text = listStudent[position].name
        holder.grade.text = listStudent[position].idClass
        holder.dateAndGender.text = "${listStudent[position].date} - ${listStudent[position].gender}"
    }

    override fun getItemCount(): Int {
        return listStudent.size
    }

    var isGrid: Boolean = false
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun getItemViewType(position: Int): Int {
        // 0 is Linear
        // 1 is Grid
        return if (isGrid) 1 else 0
    }

}