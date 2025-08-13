package com.example.qrcodecontactapp

import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val name = intent.getStringExtra("name") ?: ""
        val title = intent.getStringExtra("title") ?: ""
        val phone = intent.getStringExtra("phone") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val address = intent.getStringExtra("address") ?: ""
        val website = intent.getStringExtra("website") ?: ""
        val imageUriString = intent.getStringExtra("imageUri") ?: ""

        // Load profile image or fallback
        val profileImage = findViewById<ImageView>(R.id.profileImage1)
        if (imageUriString.isNotEmpty()) {
            profileImage.setImageURI(Uri.parse(imageUriString))
        } else {
            profileImage.setImageResource(R.drawable.default_avatar)
        }

        // Set text labels
        findViewById<TextView>(R.id.nameView).text = name
        findViewById<TextView>(R.id.titleView).text = title

        // Construct VCARD
        val vcard = """
BEGIN:VCARD
VERSION:3.0
N:$name
TITLE:$title
TEL;TYPE=WORK:$phone
EMAIL;TYPE=INTERNET:$email
ADR;TYPE=WORK:;;$address
URL:$website
END:VCARD
        """.trimIndent()

        // Generate QR code
        val qrCodeBitmap = generateQRCode(vcard)
        findViewById<ImageView>(R.id.qrImageView).setImageBitmap(qrCodeBitmap)
    }

    private fun generateQRCode(text: String): Bitmap {
        val matrix = QRCodeWriter().encode(text, BarcodeFormat.QR_CODE, 512, 512)
        val bitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.RGB_565)
        for (x in 0 until 512) {
            for (y in 0 until 512) {
                bitmap.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
            }
        }
        return bitmap
    }
}
