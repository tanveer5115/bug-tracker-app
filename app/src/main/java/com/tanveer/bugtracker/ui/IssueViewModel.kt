package com.tanveer.bugtracker.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tanveer.bugtracker.data.IssueEntity
import com.tanveer.bugtracker.data.IssueRepository
import kotlinx.coroutines.launch

class IssueViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val repository: IssueRepository
) : ViewModel() {

    var title: String
        get() = savedStateHandle["title"] ?: ""
        set(value) {
            savedStateHandle["title"] = value
        }

    var description: String
        get() = savedStateHandle["description"] ?: ""
        set(value) {
            savedStateHandle["description"] = value
        }

    fun submit(issue: IssueEntity) {
        viewModelScope.launch {
            repository.createIssue(issue)
        }
    }
}
