package com.example.coffeeshop.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.coffeeshop.domain.BannerModel
import com.example.coffeeshop.domain.CategoryModel
import com.example.coffeeshop.domain.ItemModel
import com.example.coffeeshop.repository.MainRepository

class MainViewModel:ViewModel() {
    private val repository=MainRepository()


    fun loadBanner(): LiveData<MutableList<BannerModel>> {
        return repository.loadBanner()

    }
    fun loadCategory(): LiveData<MutableList<CategoryModel>> {
        return repository.loadCategory()

    }

    fun loadPopular(): LiveData<MutableList<ItemModel>> {
        return repository.loadPopular()
    }
}