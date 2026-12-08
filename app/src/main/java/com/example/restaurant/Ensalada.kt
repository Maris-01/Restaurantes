package com.example.restaurant

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class Ensalada : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.enableEdgeToEdge(getWindow())
        setContentView(R.layout.activity_ensa1)

        //el botón de regreso
        val breg = findViewById<ImageButton?>(R.id.breg)
        if (breg != null) {
            breg.setOnClickListener(View.OnClickListener { v: View? -> finish() })
        }

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(android.R.id.content),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val bars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(bars.left, bars.top, bars.right, bars.bottom)
                insets
            })
    }
}