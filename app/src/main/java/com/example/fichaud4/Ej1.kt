package com.example.fichaud4

import android.content.ContentValues
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.photopicker.PhotoPickerSelectionParams
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ej1 : AppCompatActivity() {
    private var imageUri: Uri? = null
    private lateinit var imagePreview: ImageView
    private lateinit var txtUri: TextView
    private val launcherSeleccionarFoto = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            imagePreview.setImageURI(it)
            txtUri.text = it.toString()
        }
    }

    private lateinit var launcherTomarFoto: ActivityResultLauncher<Uri>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ej1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        imagePreview = findViewById(R.id.imagen)
        txtUri = findViewById(R.id.txtUri)

        val btnGaleria = findViewById<Button>(R.id.btnGaleria)
        val btnTomarFoto = findViewById<Button>(R.id.btnCamara)

        btnGaleria.setOnClickListener {
            launcherSeleccionarFoto.launch("image/*")
        }

        launcherTomarFoto = registerForActivityResult(
            ActivityResultContracts.TakePicture()
        ) { success ->
            if (success) imagePreview.setImageURI(imageUri)
        }

        btnTomarFoto.setOnClickListener {
            crearUriParaFoto()
            imageUri?.let { uri ->
                launcherTomarFoto.launch(uri)
            }
        }

        launcherTomarFoto = registerForActivityResult(
            ActivityResultContracts.TakePicture()
        ) { success ->
            if (success) {
                imagePreview.setImageURI(imageUri)
                txtUri.text = imageUri.toString()
            }
        }

    }

    private fun crearUriParaFoto() {
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "foto_${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(
                MediaStore.Images.Media.RELATIVE_PATH,
                "Pictures/PMDM"
            )
        }

        imageUri = contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            values
        )
    }
}