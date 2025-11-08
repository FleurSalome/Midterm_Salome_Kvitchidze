package com.example.midterm_salomekvitchidze

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var unitPrice: Int = 0
    private var qty: Int = 1

    private lateinit var priceText: TextView
    private lateinit var qtyText: TextView
    private lateinit var totalText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        priceText = findViewById(R.id.itemPrice)
        qtyText   = findViewById(R.id.txtQty)
        totalText = findViewById(R.id.totalPrice)

        val plusBtn  = findViewById<View>(R.id.btnPlus)
        val minusBtn = findViewById<View>(R.id.btnMinus)
        val placeBtn = findViewById<View>(R.id.btnPlaceOrder)
        val backChip = findViewById<View>(R.id.btnBack)

        unitPrice = intent.getIntExtra(AppKeys.EXTRA_PRICE, 0)
        qty       = intent.getIntExtra(AppKeys.EXTRA_QTY, 1)

        updateUI()

        plusBtn.setOnClickListener {
            qty += 1
            updateUI()
        }

        minusBtn.setOnClickListener {
            if (qty > 1) {
                qty -= 1
                updateUI()
            }
        }

        placeBtn.setOnClickListener {
            val intent = Intent(this, PaymentSuccessActivity::class.java)
            startActivity(intent)
        }

        backChip.setOnClickListener { finish() }
    }

    private fun updateUI() {
        priceText.text = "${unitPrice}$"
        qtyText.text = qty.toString()
        val total = unitPrice * qty
        totalText.text = "$total $"
    }
}
