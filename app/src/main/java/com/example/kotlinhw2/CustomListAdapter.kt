package com.example.kotlinhw2

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class CustomListAdapter(
    private val context: Context,
    private var dataSource: List<ListItemModel>
) : BaseAdapter() {

    private val inflater: LayoutInflater =
        context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    fun updateData(newData: List<ListItemModel>) {
        dataSource = newData
        notifyDataSetChanged()
    }

    override fun getCount(): Int {
        return dataSource.size
    }

    override fun getItem(position: Int): Any {
        return dataSource[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val rowView = inflater.inflate(R.layout.list_item_layout, parent, false)

        val iconImageView = rowView.findViewById<ImageView>(R.id.ivItemIcon)
        val nameTextView = rowView.findViewById<TextView>(R.id.tvItemName)

        val item = getItem(position) as ListItemModel

        nameTextView.text = item.text
        iconImageView.setImageResource(item.imageResId)

        return rowView
    }
}