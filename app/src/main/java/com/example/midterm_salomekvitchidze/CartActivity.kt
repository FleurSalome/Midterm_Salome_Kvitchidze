package com.example.midterm_salomekvitchidze

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        findViewById<View>(R.id.cta).setOnClickListener {
            startActivity(Intent(this, ProductActivity::class.java))
        }
    }
}
