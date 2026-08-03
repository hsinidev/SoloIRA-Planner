package com.example.soloiraplanner.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.soloiraplanner.data.database.IraContributionEntity
import com.example.soloiraplanner.domain.repository.IraRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppViewModel @Inject constructor(
    private val repository: IraRepository
) : ViewModel() {
    val contributions: StateFlow<List<IraContributionEntity>> = repository.getContributions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalContributed: StateFlow<Double> = contributions.map { list ->
        list.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    // Calculate Compound Growth projections over 20 years at 8% annual return
    val growthProjections: StateFlow<List<Double>> = totalContributed.map { contributedVal ->
        val list = mutableListOf<Double>()
        var balance = contributedVal
        val rate = 0.08
        for (year in 1..20) {
            balance = balance * (1.0 + rate)
            list.add(balance)
        }
        list
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.getContributions().first().let {
                if (it.isEmpty()) {
                    repository.addContribution(6000.0, 2026)
                    repository.addContribution(6500.0, 2025)
                }
            }
        }
    }

    fun addContribution(amount: Double, year: Int) {
        viewModelScope.launch {
            repository.addContribution(amount, year)
        }
    }
}
