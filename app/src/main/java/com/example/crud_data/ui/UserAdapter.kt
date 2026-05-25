package com.example.crud_data.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.crud_data.R
import com.example.crud_data.php.User

class UserAdapter(
    private val list: List<User>,
    private val onEditClick: ((User) -> Unit)? = null,
    private val onDeleteClick: ((User) -> Unit)? = null
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = list[position]
        holder.tvUsername.text = user.username ?: "No Name"
        holder.tvEmail.text = user.email ?: "No Email"
        
        holder.btnEdit.setOnClickListener { onEditClick?.invoke(user) }
        holder.btnDelete.setOnClickListener { onDeleteClick?.invoke(user) }

        // Hide buttons if no callback is provided
        if (onEditClick == null) holder.btnEdit.visibility = View.GONE
        if (onDeleteClick == null) holder.btnDelete.visibility = View.GONE
    }

    override fun getItemCount(): Int = list.size
}
