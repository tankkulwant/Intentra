package com.kulwanttank.intentra.presentation.home

import androidx.lifecycle.ViewModel
import com.kulwanttank.intentra.domain.model.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.TaskClicked -> { /* Handle navigation in UI */ }
            is HomeAction.AddTaskClicked -> { /* Show add dialog or navigate */ }
        }
    }
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val tasks: List<Task> = emptyList(),
    val error: String? = null
)

sealed interface HomeAction {
    data class TaskClicked(val taskId: Long) : HomeAction
    data object AddTaskClicked : HomeAction
}
