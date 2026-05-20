package com.example.fooddeliveryapp.DataBase

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ViewModels(val repository: RoomRepository): ViewModel() {
    val readData: LiveData<List<RoomTable>> =repository.readData.asLiveData()
    fun Add(roomTable: RoomTable){
        viewModelScope.launch {
            repository.getInsert(roomTable)
        }
    }

 fun Update(id:Int,quantity:Int){
     viewModelScope.launch {
         repository.getUpdate(id,quantity)
     }
    }
    fun Delete(id: Int){
        viewModelScope.launch {
            repository.getDelete(id)
        }
    }

}
class ViewModelFactory(val repository: RoomRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ViewModels::class.java)){
            return ViewModels(repository) as T
        }
        else{
            throw IllegalArgumentException("Unknow ViewModel class")
        }
    }
}