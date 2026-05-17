package com.gokulahealth.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gokulahealth.model.Cow
import com.gokulahealth.repo.CowRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CowViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = CowRepository(application)

    private val _cows = MutableStateFlow<List<Cow>>(emptyList())
    val cows: StateFlow<List<Cow>> = _cows

    fun load() {
        viewModelScope.launch {
            _cows.value = repo.getCows()
        }
    }

    fun addCow(cow: Cow) {
        viewModelScope.launch {
            repo.addCow(cow)
            _cows.value = repo.getCows()
        }
    }
}
