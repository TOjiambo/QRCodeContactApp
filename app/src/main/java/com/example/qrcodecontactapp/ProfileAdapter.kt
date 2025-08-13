package com.example.qrcodecontactapp

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.qrcodecontactapp.model.Profile

class ProfileAdapter(
    private val profiles: MutableList<Profile>,
    private val onDeleteClick: (Profile) -> Unit
) : RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {

    inner class ProfileViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText: TextView = view.findViewById(R.id.profileName)
        val titleText: TextView = view.findViewById(R.id.profileTitle)
        val imageView: ImageView = view.findViewById(R.id.profilePic)
        val deleteIcon: ImageView = view.findViewById(R.id.deleteIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_profile, parent, false)
        return ProfileViewHolder(view)
    }

    override fun getItemCount() = profiles.size

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val profile = profiles[position]
        holder.nameText.text = profile.name
        holder.titleText.text = profile.title

        if (!profile.imageUri.isNullOrEmpty()) {
            holder.imageView.setImageURI(Uri.parse(profile.imageUri))
        } else {
            holder.imageView.setImageResource(R.drawable.default_avatar)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ProfileActivity::class.java).apply {
                putExtra("name", profile.name)
                putExtra("title", profile.title)
                putExtra("phone", profile.phone)
                putExtra("email", profile.email)
                putExtra("address", profile.address)
                putExtra("website", profile.website)
                putExtra("imageUri", profile.imageUri ?: "")
            }
            context.startActivity(intent)
        }

        holder.deleteIcon.setOnClickListener {
            onDeleteClick(profile)
        }
    }

    fun updateList(newList: List<Profile>) {
        profiles.clear()
        profiles.addAll(newList)
        notifyDataSetChanged()
    }
}
