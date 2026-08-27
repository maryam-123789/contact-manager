package com.example.contactmanager


// FavoriteContact inherits from Contact
class FavoriteContact(
    name: String,
    phoneNumber: String,
    email: String
) : Contact(name, phoneNumber, email) {

    // Override displayInfo() - Polymorphism
    override fun displayInfo(): String {
        return super.displayInfo() + "\n★ This is a favorite contact"
    }

    // Override abstract method
    override fun getContactType(): String {
        return "Favorite Contact"
    }
}
