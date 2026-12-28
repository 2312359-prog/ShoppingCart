package com.example.shoppingcart

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val onEdit: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartHolder>() {

    private var items: List<CartItem> = emptyList()

    fun submit(newItems: List<CartItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    class CartHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.rowImage)
        val title: TextView = view.findViewById(R.id.rowTitle)
        val price: TextView = view.findViewById(R.id.rowPrice)
        val quantity: TextView = view.findViewById(R.id.rowQuantity)
        val subtotal: TextView = view.findViewById(R.id.rowSubtotal)
        val edit: ImageButton = view.findViewById(R.id.editButton)
        val remove: ImageButton = view.findViewById(R.id.removeButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_row, parent, false)
        return CartHolder(view)
    }

    override fun onBindViewHolder(holder: CartHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context
        holder.image.setImageResource(item.product.imageRes)
        holder.title.text = item.product.name
        holder.price.text = context.getString(R.string.unit_price, formatPrice(item.product.price))
        holder.quantity.text = context.getString(R.string.quantity, item.quantity)
        holder.subtotal.text = context.getString(R.string.subtotal, formatPrice(item.subtotal))
        holder.edit.setOnClickListener { onEdit(item) }
        holder.remove.setOnClickListener { onRemove(item) }
    }

    override fun getItemCount() = items.size
}
