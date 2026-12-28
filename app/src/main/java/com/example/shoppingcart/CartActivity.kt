package com.example.shoppingcart

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : BaseActivity() {

    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)
        setupToolbar(getString(R.string.my_cart), showBack = true)

        adapter = CartAdapter(
            onEdit = { showQuantityDialog(it) },
            onRemove = { item ->
                CartManager.setQuantity(applicationContext, item.product, 0)
                refresh()
            }
        )
        val recycler = findViewById<RecyclerView>(R.id.cartRecycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        findViewById<Button>(R.id.checkoutButton).setOnClickListener { confirmOrder() }
        refresh()
    }

    private fun refresh() {
        val items = CartManager.items
        adapter.submit(items)
        findViewById<TextView>(R.id.grandTotal).text = formatPrice(CartManager.grandTotal)
        findViewById<View>(R.id.emptyText).visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        findViewById<View>(R.id.cartRecycler).visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
        findViewById<View>(R.id.summary).visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
        updateBadge()
    }

    private fun showQuantityDialog(item: CartItem) {
        val view = layoutInflater.inflate(R.layout.dialog_item_quantity_update, null)
        val quantityText = view.findViewById<TextView>(R.id.dialogQuantity)
        val subtotalText = view.findViewById<TextView>(R.id.dialogSubtotal)
        var quantity = item.quantity

        fun render() {
            quantityText.text = quantity.toString()
            subtotalText.text = getString(R.string.subtotal, formatPrice(item.product.price * quantity))
        }
        view.findViewById<TextView>(R.id.dialogName).text = item.product.name
        view.findViewById<Button>(R.id.minusButton).setOnClickListener {
            if (quantity > 0) quantity--
            render()
        }
        view.findViewById<Button>(R.id.plusButton).setOnClickListener {
            if (quantity < CartManager.MAX_QUANTITY) quantity++
            render()
        }
        render()

        AlertDialog.Builder(this)
            .setTitle(R.string.update_quantity)
            .setView(view)
            .setPositiveButton(R.string.confirm) { _, _ ->
                CartManager.setQuantity(applicationContext, item.product, quantity)
                refresh()
            }
            .setNegativeButton(R.string.cancel, null)
            .setNeutralButton(R.string.remove) { _, _ ->
                CartManager.setQuantity(applicationContext, item.product, 0)
                refresh()
            }
            .show()
    }

    private fun confirmOrder() {
        AlertDialog.Builder(this)
            .setTitle(R.string.checkout)
            .setMessage(getString(R.string.confirm_order, formatPrice(CartManager.grandTotal)))
            .setPositiveButton(R.string.place_order) { _, _ ->
                CartManager.clear(applicationContext)
                refresh()
                Toast.makeText(this, R.string.order_placed, Toast.LENGTH_LONG).show()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
}
