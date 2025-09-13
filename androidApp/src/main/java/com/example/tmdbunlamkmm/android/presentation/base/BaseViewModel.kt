package com.example.tmdbunlamkmm.android.presentation.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdbunlamkmm.android.data.core.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

open class BaseViewModel : ViewModel(){
    /**
     * Función genérica para evitar repetición en los fetch
     */
    /**
     * Función genérica para evitar repetición en los fetch
     */
    fun <T> fetchData(
        stateFlow: MutableStateFlow<Resource<T>>,
        useCase: suspend () -> Flow<Resource<T>>
    ) {
        viewModelScope.launch {
            useCase().collect { resource ->
                stateFlow.value = resource
            }
        }
    }
}