package za.co.fittrack.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import za.co.fittrack.databinding.FragmentSettingsBinding
import za.co.fittrack.data.local.AppDatabase
import za.co.fittrack.data.model.User

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        val db = AppDatabase.getInstance(requireContext())
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            // Simple demonstration: store value on a fake settings user
            lifecycleScope.launch {
                saveSettings(isChecked)
            }
        }
        return binding.root
    }

    private suspend fun saveSettings(notificationsOn: Boolean) {
        withContext(Dispatchers.IO) {
            // For prototype, we store a user record with biometricsEnabled as notifications flag
            val dao = AppDatabase.getInstance(requireContext()).appDao()
            val existing = dao.getUser("localUser")
            val user = User(id = "localUser", email = existing?.email ?: "local@fittrack", biometricsEnabled = notificationsOn)
            dao.insertUser(user)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
