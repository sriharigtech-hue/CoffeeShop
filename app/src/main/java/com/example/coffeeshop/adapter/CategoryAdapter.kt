package com.example.coffeeshop.adapter
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.coffeeshop.R
import com.example.coffeeshop.activity.ItemsListActivity
import com.example.coffeeshop.databinding.ViewholderCategoryBinding
import com.example.coffeeshop.domain.CategoryModel
import com.google.firebase.database.Transaction

class CategoryAdapter(val items: MutableList<CategoryModel>) :
RecyclerView.Adapter<CategoryAdapter.Viewholder>(){
    private lateinit var context: Context
    private var selectedPosition = 1
    private var lastSelectedPosition = -1


    inner  class Viewholder(val binding: ViewholderCategoryBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int,): CategoryAdapter. Viewholder {
        context = parent.context
        val binding = ViewholderCategoryBinding.inflate(LayoutInflater.from(context),parent,false)
        return Viewholder(binding)
    }

    override fun onBindViewHolder(holder: CategoryAdapter.Viewholder, position: Int, ) {

        val item = items[position]
        holder.binding.titleCard.text = item.title
        holder.binding.root.setOnClickListener {
            lastSelectedPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(lastSelectedPosition)
            notifyItemChanged(selectedPosition)

            Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(context, ItemsListActivity::class.java).apply{
                    putExtra("id", item.id.toString())
                    putExtra("title", item.title)
                }
                ContextCompat.startActivity(context,intent, null)
            }, 500)

            }

        if (selectedPosition == position) {
            holder.binding.titleCard.setBackgroundResource((R.drawable.dark_brown_bg))
            holder.binding.titleCard.setTextColor(context.resources.getColor(R.color.white))
        } else {
            holder.binding.titleCard.setBackgroundResource((R.drawable.white_bg))
            holder.binding.titleCard.setTextColor(context.resources.getColor(R.color.darkBrown))
        }


    }

    override fun getItemCount(): Int = items.size






}