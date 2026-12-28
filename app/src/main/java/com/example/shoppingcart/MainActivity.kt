package com.example.shoppingcart

import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        setupToolbar(getString(R.string.app_name), showBack = false)

        val recycler = findViewById<RecyclerView>(R.id.productRecycler)
        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = ProductAdapter(ProductData.products) { product ->
            CartManager.add(applicationContext, product)
            updateBadge()
            Toast.makeText(this, getString(R.string.added, product.name), Toast.LENGTH_SHORT).show()
        }
    }
}
