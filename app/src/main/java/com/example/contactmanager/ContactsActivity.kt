package com.example.contactmanager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactsActivity : AppCompatActivity() {
    private lateinit var adapter: ContactAdapter
    private val contactList = mutableListOf<BaseContact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contacts)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewContacts)

        // Receive Parcelable list from MainActivity
        val parcelableList =
            intent.getParcelableArrayListExtra<ContactParcelable>("contacts") ?: arrayListOf()

        // Convert Parcelable back to Contact or FavoriteContact
        val contactList = mutableListOf<BaseContact>()
        for (item in parcelableList) {
            if (item.isFavorite) {
                contactList.add(FavoriteContact(item.name, item.phone, item.email))
            } else {
                contactList.add(Contact(item.name, item.phone, item.email))
            }
        }

        // Set up RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ContactAdapter(contactList)
    }
}