package com.example.qrcodecontactapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.qrcodecontactapp.data.AppDatabase
import com.example.qrcodecontactapp.model.Profile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FormActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    private val IMAGE_PICK_CODE = 1000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val db = AppDatabase.getDatabase(this)
        val dao = db.profileDao()

        findViewById<Button>(R.id.pickImageButton).setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, IMAGE_PICK_CODE)
        }

        findViewById<Button>(R.id.nextButton).setOnClickListener {
            val name = findViewById<EditText>(R.id.fullName).text.toString()
            val title = findViewById<EditText>(R.id.jobTitle).text.toString()
            val phone = findViewById<EditText>(R.id.phone).text.toString()
            val email = findViewById<EditText>(R.id.email).text.toString()
            val address = findViewById<EditText>(R.id.address).text.toString()
            val website = findViewById<EditText>(R.id.website).text.toString()
            val imageUri = selectedImageUri?.toString() ?: ""

            val profile = Profile(
                name = name,
                title = title,
                phone = phone,
                email = email,
                address = address,
                website = website,
                imageUri = imageUri
            )

            // Save profile and launch list
            CoroutineScope(Dispatchers.IO).launch {
                dao.insert(profile)
                runOnUiThread {
                    val intent = Intent(this@FormActivity, ProfileListActivity::class.java)
                    startActivity(intent)
                    finish() // optional: close FormActivity
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == IMAGE_PICK_CODE && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.data
            findViewById<ImageView>(R.id.previewImage).setImageURI(selectedImageUri)
        }
    }
}
