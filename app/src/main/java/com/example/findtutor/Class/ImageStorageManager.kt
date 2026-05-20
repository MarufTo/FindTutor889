package com.example.findtutor.Class

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.widget.ImageView
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.UUID

object ImageStorageManager {

    fun saveImageToInternalStorage(bitmap: Bitmap, context: Context): String {
        val filename = "${UUID.randomUUID()}.png"
        val file = File(context.filesDir, filename)

        try {
            val stream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
            stream.flush()
            stream.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
        return file.absolutePath
    }

    fun loadImageFromStorage(path: String, imageView: ImageView) {
        try {
            val file = File(path)
            if (file.exists()) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                imageView.setImageBitmap(bitmap)
            } else {
                imageView.setImageDrawable(null) // no image
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun deleteImageFromStorage(path: String): Boolean {
        try {
            val file = File(path)
            if (file.exists()) {
                return file.delete()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return false
    }
}
