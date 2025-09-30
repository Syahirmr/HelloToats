package com.example.hellotoats

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Variabel count
    private var mCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi komponen
        val mShowCount = findViewById<TextView>(R.id.show_count)
        val buttonCountUp = findViewById<Button>(R.id.button_count)
        val buttonToast = findViewById<Button>(R.id.button_toast)

        // Event listener untuk tombol Count
        buttonCountUp.setOnClickListener(View.OnClickListener {
            mCount++
            if (mShowCount != null)
                mShowCount.text = mCount.toString()
        })

        // Event listener untuk tombol Toast
        buttonToast.setOnClickListener(View.OnClickListener {
            val tulisan: String = mShowCount?.text.toString()
            val toast: Toast = Toast.makeText(
                this,
                "Angka yang dimunculkan " + tulisan,
                Toast.LENGTH_LONG
            )
            toast.show()
        })
    }
}
