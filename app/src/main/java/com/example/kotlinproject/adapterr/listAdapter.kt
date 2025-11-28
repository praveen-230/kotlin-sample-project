package com.example.kotlinproject.adapterr



import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlinproject.R
import com.example.kotlinproject.model.PostsResponseItem

class PostsAdapter(private var postsList: List<PostsResponseItem>) :
    RecyclerView.Adapter<PostsAdapter.PostsViewHolder>() {

    class PostsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTxt: TextView = itemView.findViewById(R.id.titleTxt)
        val bodyTxt: TextView = itemView.findViewById(R.id.bodyTxt)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostsViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostsViewHolder, position: Int) {
        val post = postsList[position]
        holder.titleTxt.text = post.title
        holder.bodyTxt.text = post.body
    }

    override fun getItemCount() = postsList.size

    fun updateData(newPosts: List<PostsResponseItem>) {
        postsList = newPosts
        notifyDataSetChanged()
    }
}
