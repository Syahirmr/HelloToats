package com.example.hellotoats

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var mCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mShowCount = findViewById<TextView>(R.id.show_count)
        val buttonCountUp = findViewById<Button>(R.id.button_count)
        val buttonToast = findViewById<Button>(R.id.button_toast)
        val buttonSwitchPage = findViewById<Button>(R.id.button_switchpage)
        val buttonBrowser = findViewById<Button>(R.id.button_browser)

        // tombol hitung
        buttonCountUp.setOnClickListener {
            mCount++
            Log.d("mCount", mCount.toString())
            mShowCount.text = mCount.toString()
        }

        // tombol toast
        buttonToast.setOnClickListener {
            val tulisan: String = mShowCount.text.toString()
            val toast: Toast = Toast.makeText(this, "Angka yang dimunculkan $tulisan", Toast.LENGTH_LONG)
            toast.show()
        }

        // tombol pindah activity
        buttonSwitchPage.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }

        // tombol browser (google)
        buttonBrowser.setOnClickListener {
            val intentbrowse = Intent(Intent.ACTION_VIEW)
            intentbrowse.data = Uri.parse("https://www.google.com/")
            startActivity(intentbrowse)
        }

        // tombol kontak
        val buttonContact = findViewById<Button>(R.id.button_contact)
        buttonContact.setOnClickListener {
            val intentContact = Intent(Intent.ACTION_VIEW)
            intentContact.data = Uri.parse("content://contacts/people/")
            startActivity(intentContact)
        }

        // tombol maps (lokasi kampus misalnya)
        val buttonMap = findViewById<Button>(R.id.button_map)
        buttonMap.setOnClickListener {
            val intentMap = Intent(Intent.ACTION_VIEW)
            intentMap.data = Uri.parse("geo:-6.929309,107.717678?q=UIN Sunan Gunung Djati Bandung")
            startActivity(intentMap)
        }
    }
}
