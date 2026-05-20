package com.example.fooddeliveryapp.RoomDataBase

import androidx.annotation.WorkerThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import androidx.room.Update
import kotlinx.coroutines.launch

class SnackViewModel(private val repository: SnackRepository) : ViewModel(){
    val readData: LiveData<List<SnackTable>> =repository.readData.asLiveData()

 fun Insert(snackTable: SnackTable){
        viewModelScope.launch {
            repository.getInsert(snackTable)
        }
    }
    fun Delete(id: Int){
        viewModelScope.launch {
            repository.getDelete(id)
        }
    }
    fun Update(id: Int,quantity: Int){
        viewModelScope.launch {
            repository.getUpdate(id,quantity)
        }
    }

}
class ViewModelFactoryss(val repository: SnackRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(SnackViewModel::class.java))
        {
            return SnackViewModel(repository) as T
        }
        else
        {
            throw IllegalArgumentException("UnKnown viewModel class")
        }
    }
}