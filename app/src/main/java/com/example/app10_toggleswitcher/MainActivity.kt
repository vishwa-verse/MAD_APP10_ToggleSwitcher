package com.example.app10_toggleswitcher

import android.os.Bundle
import android.widget.ImageView
import android.widget.ToggleButton
import android.content.res.ColorStateList
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val img : ImageView = findViewById(R.id.imgv)
        val toggle : ToggleButton = findViewById(R.id.tbtn)

        toggle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                img.setImageResource(R.drawable.bulb_on)
                toggle.backgroundTintList = ColorStateList.valueOf(Color.GREEN)
            } else {
                img.setImageResource(R.drawable.bulb_off)
                toggle.backgroundTintList = ColorStateList.valueOf(Color.RED)
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}