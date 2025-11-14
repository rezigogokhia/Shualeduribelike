package com.example.midterm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var quantity = 1
    private var unitPrice = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        val ivBack = findViewById<ImageView>(R.id.ivBack)
        val tvProductName = findViewById<TextView>(R.id.tvCartProductName)
        val tvUnitPrice = findViewById<TextView>(R.id.tvCartUnitPrice)
        val tvQuantity = findViewById<TextView>(R.id.tvCartQuantity)
        val tvTotal = findViewById<TextView>(R.id.tvCartTotal)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)


        unitPrice = intent.getIntExtra("price", 0)
        val productName = intent.getStringExtra("productName") ?: "Product"

        tvProductName.text = productName
        tvUnitPrice.text = "$${unitPrice}"
        tvQuantity.text = quantity.toString()
        tvTotal.text = "${unitPrice * quantity}$"


        ivBack.setOnClickListener { finish() }


        btnPlus.setOnClickListener {
            quantity += 1
            tvQuantity.text = quantity.toString()
            tvTotal.text = "${unitPrice * quantity}$"
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity -= 1
                tvQuantity.text = quantity.toString()
                tvTotal.text = "${unitPrice * quantity}$"
            }
        }


        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            intent.putExtra("total", unitPrice * quantity)
            startActivity(intent)
        }
    }
}