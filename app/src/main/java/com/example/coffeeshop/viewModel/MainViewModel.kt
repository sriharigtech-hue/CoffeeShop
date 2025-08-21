package com.example.coffeeshop.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.coffeeshop.domain.BannerModel
import com.example.coffeeshop.domain.CategoryModel

import com.example.coffeeshop.domain.ItemsModel
import com.example.coffeeshop.repository.MainRepository

class MainViewModel:ViewModel() {
    private val repository=MainRepository()


    fun loadBanner(): LiveData<MutableList<BannerModel>> {
        return repository.loadBanner()

    }
    fun loadCategory(): LiveData<MutableList<CategoryModel>> {
        return repository.loadCategory()

    }

    fun loadPopular(): LiveData<MutableList<ItemsModel>> {
        return repository.loadPopular()
    }
    fun loadItemCategory(categoryId: String): LiveData<MutableList<ItemsModel>> {
        return repository.loadItemCategory(categoryId)
    }

}