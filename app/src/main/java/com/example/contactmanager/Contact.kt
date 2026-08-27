package com.example.contactmanager


// Contact class inheriting from BaseContact
open class Contact(
    private var name: String,
    private var phoneNumber: String,
    private var email: String
) : BaseContact() {

    // Encapsulation - Getters and Setters
    fun getName(): String {
        return name
    }

    fun setName(newName: String) {
        name = newName
    }

    fun getPhoneNumber(): String {
        return phoneNumber
    }

    fun setPhoneNumber(newPhoneNumber: String) {
        phoneNumber = newPhoneNumber
    }

    fun getEmail(): String {
        return email
    }

    fun setEmail(newEmail: String) {
        email = newEmail
    }

    // Method to display contact info
    open fun displayInfo(): String {
        return "Name: $name\nPhone: $phoneNumber\nEmail: $email"
    }

    // Implementation of abstract method
    override fun getContactType(): String {
        return "Normal Contact"
    }
}