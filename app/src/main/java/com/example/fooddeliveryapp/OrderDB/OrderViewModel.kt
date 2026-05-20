package com.example.fooddeliveryapp.OrderDB

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class OrderViewModel(val repository: OrderRepository): ViewModel() {
    val readData: LiveData<List<OrderTable>> =repository.readData.asLiveData()
    fun getInsert(orderTable: OrderTable){
        viewModelScope.launch {
            repository.insert(orderTable)
        }
    }
    fun getUpdate(id: Int,price: String){
        viewModelScope.launch {
            repository.update(id,price)
        }
    }
    fun getDelete(id: Int){
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}
class ViewModelFactory(val repository: OrderRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OrderViewModel::class.java)) {
            return OrderViewModel(repository) as  T
        } else {
            throw IllegalArgumentException("Unknow class viewModel")
        }
    }
}