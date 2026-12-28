package com.example.shoppingcart

import android.content.Context

/** Single source of truth for the cart, shared by all screens. */
object CartManager {
    private const val PREFS = "cart_prefs"
    const val MAX_QUANTITY = 99

    private val cart = LinkedHashMap<Int, CartItem>()
    private var loaded = false

    val items: List<CartItem> get() = cart.values.map { it.copy() }
    val totalCount: Int get() = cart.values.sumOf { it.quantity }
    val grandTotal: Int get() = cart.values.sumOf { it.subtotal }

    fun load(context: Context) {
        if (loaded) return
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        ProductData.products.forEach { product ->
            val quantity = prefs.getInt(product.id.toString(), 0)
            if (quantity > 0) cart[product.id] = CartItem(product, quantity)
        }
        loaded = true
    }

    fun add(context: Context, product: Product) {
        val current = cart[product.id]?.quantity ?: 0
        setQuantity(context, product, current + 1)
    }

    /** A quantity of zero removes the item. */
    fun setQuantity(context: Context, product: Product, quantity: Int) {
        if (quantity <= 0) {
            cart.remove(product.id)
        } else {
            cart[product.id] = CartItem(product, quantity.coerceAtMost(MAX_QUANTITY))
        }
        save(context)
    }

    fun clear(context: Context) {
        cart.clear()
        save(context)
    }

    private fun save(context: Context) {
        val editor = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear()
        cart.values.forEach { editor.putInt(it.product.id.toString(), it.quantity) }
        editor.apply()
    }
}
