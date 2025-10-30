package com.cuogne.studentmanagementapp

import android.app.Activity
import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class ClassAdapter(
    private val context: Activity,
    private val listClass: ArrayList<String>
) : ArrayAdapter<String>(context, R.layout.list_view_class, listClass) {

    var selectedPosition = -1

    private class ViewHolder {
        lateinit var nameClass: TextView
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            val inflater = context.layoutInflater
            view = inflater.inflate(R.layout.list_view_class, parent, false)

            holder = ViewHolder()
            holder.nameClass = view.findViewById<TextView>(R.id.nameClass)
            view.tag = holder
        } else {
            view = convertView
            holder = convertView.tag as ViewHolder
        }

        holder.nameClass.text = listClass[position]

        // if item is selected
        if (position == selectedPosition) {
            view.setBackgroundColor(Color.LTGRAY)
        } else {
            view.setBackgroundColor(Color.TRANSPARENT)
        }

        return view
    }
}