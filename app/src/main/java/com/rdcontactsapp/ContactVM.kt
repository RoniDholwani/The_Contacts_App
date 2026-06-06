package com.rdcontactsapp

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ContactVM(application: Application) : AndroidViewModel(application) {

    private val repository: ContactRepo = ContactRepo(application)
    val allContacts: LiveData<List<Contacts>> = repository.getAllContacts()

    // For temporary image storage during add/edit
    private var tempImagePath: String? = null

    // Get contact by ID
    fun getContactById(contactId: Int, callback: (Contacts?) -> Unit) {
        viewModelScope.launch {
            val contact = repository.getContactById(contactId)
            callback(contact)
        }
    }

    // Add new contact
    fun addContact(name: String, phoneNo: String, email: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            val contact = Contacts(
                name = name,
                phoneNo = phoneNo,
                email = email,
                imagePath = tempImagePath ?: ""
            )
            repository.insertContact(contact)
            tempImagePath = null // Clear temp image path after saving
            onComplete()
        }
    }

    // Update existing contact
    fun updateContact(
        id: Int,
        name: String,
        phoneNo: String,
        email: String,
        imagePath: String,
        onComplete: () -> Unit
    ) {
        viewModelScope.launch {
            val contact = Contacts(
                id = id,
                name = name,
                phoneNo = phoneNo,
                email = email,
                imagePath = imagePath
            )
            repository.updateContact(contact)
            tempImagePath = null // Clear temp image path after updating
            onComplete()
        }
    }

    // Delete contact
    fun deleteContact(contact: Contacts, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.deleteContact(contact)
            onComplete()
        }
    }

    // Save temporary image (for add/edit screen preview)
    fun saveTempImage(bitmap: Bitmap): String {
        val path = repository.saveImageToInternalStorage(bitmap)
        tempImagePath = path
        return path
    }

    // Save temporary image from URI (for add/edit screen preview)
    fun saveTempImageFromUri(uri: Uri): String {
        val path = repository.copyImageFromUri(uri)
        tempImagePath = path
        return path
    }

    // Get temporary image path
    fun getTempImagePath(): String? {
        return tempImagePath
    }

    // Set temporary image path (when editing with existing image)
    fun setTempImagePath(path: String?) {
        tempImagePath = path
    }

    // Clear temporary image
    fun clearTempImage() {
        tempImagePath?.let { repository.deleteImageFile(it) }
        tempImagePath = null
    }

    // Get bitmap from path
    fun getBitmapFromPath(imagePath: String): Bitmap? {
        return repository.getBitmapFromPath(imagePath)
    }

    override fun onCleared() {
        super.onCleared()
        // Don't clear temp image here as it might be needed
        // Clear it explicitly when saving or cancelling
    }
}