package com.example.shoppingcart

data class Product(val id: Int, val name: String, val price: Int, val imageRes: Int)

data class CartItem(val product: Product, var quantity: Int) {
    val subtotal: Int get() = product.price * quantity
}

object ProductData {
    val products = listOf(
        Product(1, "Wireless Headphones", 4500, R.drawable.img_headphones),
        Product(2, "Smart Watch", 6800, R.drawable.img_watch),
        Product(3, "Smartphone", 42000, R.drawable.img_phone),
        Product(4, "Laptop", 95000, R.drawable.img_laptop),
        Product(5, "Digital Camera", 58000, R.drawable.img_camera),
        Product(6, "Backpack", 2500, R.drawable.img_bag)
    )
}

fun formatPrice(amount: Int): String = "Rs. %,d".format(amount)
