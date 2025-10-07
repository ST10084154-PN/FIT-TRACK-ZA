package za.co.fittrack.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import za.co.fittrack.data.Repository

class DashboardViewModel(application: Application): AndroidViewModel(application) {
    private val repo = Repository.getInstance(application)

    fun syncNow() {
        viewModelScope.launch { repo.syncPending() }
    }
}
