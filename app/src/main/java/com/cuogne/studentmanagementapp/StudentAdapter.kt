package com.cuogne.studentmanagementapp

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class StudentAdapter(
    private val context: Activity,
    private val dataSource: ArrayList<Student>
) : ArrayAdapter<Student>(context, R.layout.info_student, dataSource) {

//    // getView() se duoc goi khi can hien thi 1 item len ListView
//    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
//        val inflater = context.layoutInflater // Lay ra inflater tu Activity hien tai
//
//        // thoi phong layout item_student tu 1 file xml thanh 1 View
//        // dai dien duy nhat cho toan bo layout cua 1 hang
//        val rowView = inflater.inflate(R.layout.item_student, null, true)
//
//        // anh xa view co ban
//        val name = rowView.findViewById<TextView>(R.id.nameStudent)
//        val grade = rowView.findViewById<TextView>(R.id.classStudent)
//        val dateAndGender = rowView.findViewById<TextView>(R.id.DateAndGender)
//
//        name.text = dataSource[position].name
//        grade.text = dataSource[position].idClass
//
//        val student = dataSource[position].date + " - " + dataSource[position].gender
//        dateAndGender.text = student
//
//        return rowView
//    }

    private class ViewHolder {
        lateinit var name: TextView
        lateinit var grade: TextView
        lateinit var dateAndGender: TextView
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null){
            val inflater = context.layoutInflater
            view = inflater.inflate(R.layout.info_student, parent, false)

            holder = ViewHolder()

            holder.name = view.findViewById(R.id.nameStudent)
            holder.grade = view.findViewById(R.id.classStudent)
            holder.dateAndGender = view.findViewById(R.id.DateAndGender)

            view.tag = holder
        } else {
            view = convertView
            holder = convertView.tag as ViewHolder
        }

        holder.name.text = dataSource[position].name
        holder.grade.text = dataSource[position].idClass
        holder.dateAndGender.text = "${dataSource[position].date} - ${dataSource[position].gender}"

        return view
    }
}