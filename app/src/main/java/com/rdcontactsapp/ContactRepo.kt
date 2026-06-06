package com.rdcontactsapp

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.lifecycle.LiveData
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

class ContactRepo(private val context: Context) {

    private val contactsDao: ContactsDao
    private val internalImagesDir: File

    init {
        val database = ContactDB.getDatabase(context)
        contactsDao = database.contactsDao()
        internalImagesDir = File(context.filesDir, "contact_images")
        if (!internalImagesDir.exists()) {
            internalImagesDir.mkdirs()
        }
    }

    // Get all contacts as LiveData
    fun getAllContacts(): LiveData<List<Contacts>> {
        return contactsDao.getAllContacts()
    }

    // Get contact by ID
    suspend fun getContactById(contactId: Int): Contacts? {
        return contactsDao.getContactById(contactId)
    }

    // Insert new contact
    suspend fun insertContact(contact: Contacts): Long {
        return contactsDao.insertContact(contact)
    }

    // Update existing contact
    suspend fun updateContact(contact: Contacts) {
        contactsDao.updateContact(contact)
    }

    // Delete contact and its image
    suspend fun deleteContact(contact: Contacts) {
        // Delete associated image file if exists
        if (contact.imagePath.isNotEmpty()) {
            val imageFile = File(contact.imagePath)
            if (imageFile.exists()) {
                imageFile.delete()
            }
        }
        contactsDao.deleteContact(contact)
    }

    // Save image to internal storage
    fun saveImageToInternalStorage(bitmap: Bitmap): String {
        val fileName = "contact_${UUID.randomUUID().toString()}.jpg"
        val file = File(internalImagesDir, fileName)

        FileOutputStream(file).use { outputStream ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStream)
        }

        return file.absolutePath
    }

    // Copy image from gallery to internal storage
    fun copyImageFromUri(uri: android.net.Uri): String {
        val fileName = "contact_${UUID.randomUUID().toString()}.jpg"
        val file = File(internalImagesDir, fileName)

        context.contentResolver.openInputStream(uri)?.use { inputStream ->
            FileOutputStream(file).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }

        return file.absolutePath
    }

    // Delete image file
    fun deleteImageFile(imagePath: String) {
        if (imagePath.isNotEmpty()) {
            val file = File(imagePath)
            if (file.exists()) {
                file.delete()
            }
        }
    }

    // Get bitmap from image path
    fun getBitmapFromPath(imagePath: String): Bitmap? {
        return try {
            val file = File(imagePath)
            if (file.exists()) {
                BitmapFactory.decodeFile(imagePath)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    // Clean up temporary images that are not associated with any contact
    suspend fun cleanupUnusedImages() {
        val allContacts = contactsDao.getAllContacts()
        // This would need a non-LiveData version, but for cleanup we can use the directory
        val imageFiles = internalImagesDir.listFiles() ?: return

        // We'll handle this more efficiently when needed
    }

    // Delete all contacts
    suspend fun deleteAllContacts() {
        contactsDao.deleteAllContacts()
        // Clean up image directory
        internalImagesDir.listFiles()?.forEach { it.delete() }
    }
}