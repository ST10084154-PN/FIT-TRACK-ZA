package za.co.fittrack.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import za.co.fittrack.databinding.FragmentDashboardBinding
import android.util.Log
import za.co.fittrack.R


class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        binding.tvWelcome.text = getString(R.string.welcome)
        Log.d("DashboardFragment", "Dashboard opened")
        // TODO: bind to ViewModel and show charts
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
