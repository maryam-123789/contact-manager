package com.example.contactmanager


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adapter for RecyclerView
class ContactAdapter(private var contactList: List<BaseContact>) :
    RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    // ViewHolder class
    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvPhone: TextView = itemView.findViewById(R.id.tvPhone)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contactList[position]

        if (contact is Contact) {
            holder.tvName.text = contact.getName()
            holder.tvPhone.text = contact.getPhoneNumber()
            holder.tvEmail.text = contact.getEmail()
        }
        if (contact is FavoriteContact) {
            holder.itemView.findViewById<ImageView>(R.id.ivFavorite).visibility = View.VISIBLE
        }else{
            holder.itemView.findViewById<ImageView>(R.id.ivFavorite).visibility = View.GONE
        }
    }

    override fun getItemCount(): Int {
        return contactList.size
    }
}