package com.example.coffeeshop.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.coffeeshop.R
import com.example.coffeeshop.databinding.ActivityDetailBinding
import com.example.coffeeshop.domain.ItemsModel
import com.example.coffeeshop.helper.ManagmentCart

class DetailActivity : AppCompatActivity() {
    lateinit var  binding: ActivityDetailBinding
    private lateinit var item: ItemsModel
 private lateinit var managmentCart: ManagmentCart

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        managmentCart = ManagmentCart(this)

        bundle()
        initSizeList()


    }

    private fun initSizeList() {
        binding.apply {
            smallBtn.setOnClickListener {
                smallBtn.setBackgroundResource(R.drawable.stoke_brown_bg)
                mediumBtn.setBackgroundResource(0)
                largeBtn.setBackgroundResource(0)
            }
            mediumBtn.setOnClickListener {
                smallBtn.setBackgroundResource(0)
                mediumBtn.setBackgroundResource(R.drawable.stoke_brown_bg)
                largeBtn.setBackgroundResource(0)
            }
            largeBtn.setOnClickListener {
                smallBtn.setBackgroundResource(0)
                mediumBtn.setBackgroundResource(0)
                largeBtn.setBackgroundResource(R.drawable.stoke_brown_bg)
            }


        }
    }

    private fun bundle() {
        binding.apply {
            item = intent.getSerializableExtra("object") as ItemsModel
            Glide.with(this@DetailActivity).load(item.picUrl[0]).into(binding.picMain)
            titleTxt.text = item.title
            priceTXT.text = "$"+item.price
            descriptionTxt.text = item.description
            ratingTxt.text = item.rating.toString()
            addToCartBtn.setOnClickListener {
            item.numberInCart=Integer.valueOf(numberItemTxt.text.toString())
                managmentCart.insertItems(item)

            }

            backBtn.setOnClickListener {
             finish()
            }
            plusCart.setOnClickListener {
                numberItemTxt.text = (item.numberInCart+1).toString()
                item.numberInCart ++
            }
            minusBtn.setOnClickListener {
                if (item.numberInCart>0){
                    numberItemTxt.text = (item.numberInCart-1).toString()
                    item.numberInCart --
                }
            }
        }
    }
}