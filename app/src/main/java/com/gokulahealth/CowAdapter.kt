package com.gokulahealth

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gokulahealth.model.Cow

class CowAdapter : ListAdapter<Cow, CowAdapter.VH>(DIFF) {
    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Cow>() {
            override fun areItemsTheSame(oldItem: Cow, newItem: Cow) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Cow, newItem: Cow) = oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_cow, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        private val title = view.findViewById<TextView>(R.id.title)
        fun bind(cow: Cow) {
            title.text = "${cow.name ?: "Cow"} (${cow.earTag})"
        }
    }
}
