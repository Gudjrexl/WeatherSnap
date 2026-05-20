package com.example.weathersnap.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.Model.ReportEntity
import com.example.weathersnap.Repository.ReportRepository

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(

    private val repository: ReportRepository

) : ViewModel() {


    private val _saveSuccess =
        MutableStateFlow(false)

    val saveSuccess =
        _saveSuccess.asStateFlow()

    fun saveReport(
        report: ReportEntity
    ) {

        viewModelScope.launch {

            _saveSuccess.value =
                repository.saveReport(report)
        }
    }



    val reports =
        repository.getReports()






}