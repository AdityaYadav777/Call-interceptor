package com.aditya.projectrdx.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ViewModel1: ViewModel() {
    val mdata= MutableStateFlow<List<String>> (emptyList())
    val data = mdata.asStateFlow()



    fun settingData(){

        val list =listOf<Int>(1,2,3,4)

        list.forEach {

        }
    }





}