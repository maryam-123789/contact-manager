package com.example.contactmanager

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    private val contactList = mutableListOf<BaseContact>()
    private val PREFS_NAME = "contact_prefs"
    private val KEY_CONTACTS = "contacts_json"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnAddContact = findViewById<Button>(R.id.btnAddContact)
        val btnShowContacts = findViewById<Button>(R.id.btnShowContacts)

        // Load saved contacts from SharedPreferences
        loadContacts()

        btnAddContact.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val isFavorite = findViewById<CheckBox>(R.id.cbFavorite).isChecked // Checkbox state

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val contact: BaseContact = if (isFavorite) {
                FavoriteContact(name, phone, email) // Create Favorite Contact
            } else {
                Contact(name, phone, email) // Normal Contact
            }

            contactList.add(contact)
            saveContacts()
            Toast.makeText(this, "Contact Added!", Toast.LENGTH_SHORT).show()

            // Clear fields and uncheck checkbox
            etName.text.clear()
            etPhone.text.clear()
            etEmail.text.clear()
            findViewById<CheckBox>(R.id.cbFavorite).isChecked = false
        }

        btnShowContacts.setOnClickListener {
            val intent = Intent(this, ContactsActivity::class.java)
            intent.putParcelableArrayListExtra(
                "contacts",
                ArrayList(contactList.map {
                    ContactParcelable(
                        it is FavoriteContact,
                        if (it is Contact) it.getName() else "",
                        if (it is Contact) it.getPhoneNumber() else "",
                        if (it is Contact) it.getEmail() else ""
                    )
                })
            )
            startActivity(intent)
        }
    }

    private fun saveContacts() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()

        val contactParcelList = contactList.map {
            ContactParcelable(
                it is FavoriteContact,
                if (it is Contact) it.getName() else "",
                if (it is Contact) it.getPhoneNumber() else "",
                if (it is Contact) it.getEmail() else ""
            )
        }

        val json = Gson().toJson(contactParcelList)
        editor.putString(KEY_CONTACTS, json)
        editor.apply()
    }

    private fun loadContacts() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_CONTACTS, null) ?: return

        val type = object : TypeToken<List<ContactParcelable>>() {}.type
        val savedList: List<ContactParcelable> = Gson().fromJson(json, type)

        contactList.clear()
        savedList.forEach {
            if (it.isFavorite) {
                contactList.add(FavoriteContact(it.name, it.phone, it.email))
            } else {
                contactList.add(Contact(it.name, it.phone, it.email))
            }
        }
    }
}