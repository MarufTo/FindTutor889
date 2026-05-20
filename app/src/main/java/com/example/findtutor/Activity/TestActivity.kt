package com.example.findtutor.Activity

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.findtutor.databinding.ActivityTestBinding
import java.io.File
import java.io.FileOutputStream

class TestActivity : AppCompatActivity() {
    lateinit var binding: ActivityTestBinding
    private var selectedImageUri: Uri? = null
    private var savedImagePath: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.uploadPic.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, 100)
        }

        // Upload button -> storage এ save
        binding.Upload.setOnClickListener {
            val bitmap = (binding.uploadPic.drawable as BitmapDrawable).bitmap
            savedImagePath = saveImageToInternalStorage(this, bitmap, "profile_${System.currentTimeMillis()}.png")
        }

        // Show button -> saved path থেকে image load
        binding.show.setOnClickListener {
            savedImagePath?.let {
                val bitmap = BitmapFactory.decodeFile(it)
                binding.showPic.setImageBitmap(bitmap)
            }
        }
    }

    // Gallery থেকে image select হলে handle করা
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            binding.uploadPic.setImageURI(selectedImageUri)
        }
    }

    // Image storage এ save করা
    private fun saveImageToInternalStorage(context: Context, bitmap: Bitmap, fileName: String): String {
        val file = File(context.filesDir, fileName)
        val stream = FileOutputStream(file)
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        stream.flush()
        stream.close()
        return file.absolutePath
    }
}
