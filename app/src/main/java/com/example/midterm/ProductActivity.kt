package com.example.midterm


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val tvProductName = findViewById<TextView>(R.id.tvProductName)
        val tvProductPrice = findViewById<TextView>(R.id.tvProductPrice)
        val ivProduct = findViewById<ImageView>(R.id.ivProduct)
        val btnAddToCart = findViewById<Button>(R.id.btnAddToCart)


        val productName = "Awesome Jacket"
        val productPrice = 120

        tvProductName.text = productName
        tvProductPrice.text = "$${productPrice}"

        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("price", productPrice)
            intent.putExtra("productName", productName)
            startActivity(intent)
        }
    }
}