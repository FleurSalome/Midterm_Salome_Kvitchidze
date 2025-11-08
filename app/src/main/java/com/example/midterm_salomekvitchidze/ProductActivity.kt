package com.example.midterm_salomekvitchidze  // ← keep this as your real package

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    private val unitPrice = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        findViewById<TextView?>(R.id.priceOld)?.let { old ->
            old.paintFlags = old.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
        }

        findViewById<View>(R.id.btnAddToCart).setOnClickListener {
            val i = Intent(this, MyCartActivity::class.java).apply {
                putExtra(AppKeys.EXTRA_PRICE, unitPrice)
                putExtra(AppKeys.EXTRA_QTY, 2) // start at 2 like your mock (optional)
            }
            startActivity(i)
        }
    }
}
