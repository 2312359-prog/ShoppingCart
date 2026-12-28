package com.example.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

/** Sets up the reusable toolbar and keeps its badge up to date. */
abstract class BaseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CartManager.load(applicationContext)
    }

    protected fun setupToolbar(title: String, showBack: Boolean) {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        supportActionBar?.setDisplayHomeAsUpEnabled(showBack)
        toolbar.setNavigationOnClickListener { finish() }

        findViewById<TextView>(R.id.toolbarTitle).text = title
        findViewById<View>(R.id.cartIcon).setOnClickListener {
            if (this !is CartActivity) startActivity(Intent(this, CartActivity::class.java))
        }
    }

    protected fun updateBadge() {
        val badge = findViewById<TextView>(R.id.cartBadge)
        val count = CartManager.totalCount
        badge.text = if (count > 99) "99+" else count.toString()
        badge.visibility = if (count == 0) View.GONE else View.VISIBLE
    }

    override fun onResume() {
        super.onResume()
        updateBadge()
    }
}
