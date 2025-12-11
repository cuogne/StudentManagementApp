package com.cuogne.studentmanagementapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cuogne.studentmanagementapp.R
import com.cuogne.studentmanagementapp.data.model.StudentModel

class StudentAdapter(
    private val listStudents: ArrayList<StudentModel>,
    private val onItemClick: ((StudentModel) -> Unit)? = null
): RecyclerView.Adapter<StudentAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.info_student_with_linear, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val selectedStudent = listStudents[position]

        holder.nameStudent.text = selectedStudent.name
        holder.classStudent.text = selectedStudent.grade

        val dateAndGender = selectedStudent.dateOfBirth + " - " + selectedStudent.gender
        holder.dateAndGender.text = dateAndGender

        // handle click item
        holder.itemView.setOnClickListener {
            onItemClick?.invoke(selectedStudent)
        }
    }

    override fun getItemCount(): Int {
        return listStudents.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val nameStudent : TextView = itemView.findViewById(R.id.nameStudent)
        val classStudent: TextView = itemView.findViewById(R.id.classStudent)
        val dateAndGender: TextView = itemView.findViewById(R.id.DateAndGender)
    }
}