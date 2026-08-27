package com.example.contactmanager


import android.os.Parcel
import android.os.Parcelable

data class ContactParcelable(
    val isFavorite: Boolean,
    val name: String,
    val phone: String,
    val email: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readByte() != 0.toByte(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeByte(if (isFavorite) 1 else 0)
        parcel.writeString(name)
        parcel.writeString(phone)
        parcel.writeString(email)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<ContactParcelable> {
        override fun createFromParcel(parcel: Parcel): ContactParcelable {
            return ContactParcelable(parcel)
        }

        override fun newArray(size: Int): Array<ContactParcelable?> {
            return arrayOfNulls(size)
        }
    }
}
