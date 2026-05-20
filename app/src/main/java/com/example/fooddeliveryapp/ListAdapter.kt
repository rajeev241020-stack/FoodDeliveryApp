package com.example.fooddeliveryapp

import android.content.Context
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListAdapter
import android.widget.TextView

class ListAdapter(val contexts: Context,val arrayContact: ArrayList<Menu_data>): ArrayAdapter<Menu_data>(contexts,0,arrayContact) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var view = convertView
        if (view == null) {
            view = LayoutInflater.from(contexts).inflate(R.layout.menu_layout, parent, false)
        }
            val item = arrayContact[position]

            val name = view.findViewById<TextView>(R.id.menu_name)
            val price = view.findViewById<ImageView>(R.id.image_list)

            name.text = item.title
            price.setImageResource(item.img)
            return view
        }


    override fun getCount(): Int {
        return arrayContact.size
    }


}