package com.example.contactmanager


// Abstract class - base for all contact types
abstract class BaseContact {

    // Abstract method - must be implemented by child classes
    abstract fun getContactType(): String
}
