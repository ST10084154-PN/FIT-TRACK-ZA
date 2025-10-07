package za.co.fittrack.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import za.co.fittrack.R
import za.co.fittrack.data.Repository
import za.co.fittrack.data.model.ActivityEntity

class ActivityLogFragment : Fragment() {
    private lateinit var repo: Repository
    private lateinit var adapter: ActivityAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val v = inflater.inflate(R.layout.fragment_activity_log, container, false)
        repo = Repository.getInstance(requireContext())
        val etType = v.findViewById<EditText>(R.id.et_type)
        val etDuration = v.findViewById<EditText>(R.id.et_duration)
        val etCalories = v.findViewById<EditText>(R.id.et_calories)
        val btnAdd = v.findViewById<Button>(R.id.btn_add_activity)
        val rv = v.findViewById<RecyclerView>(R.id.rv_activities)
        rv.layoutManager = LinearLayoutManager(requireContext())
        adapter = ActivityAdapter(emptyList())
        rv.adapter = adapter

        btnAdd.setOnClickListener {
            val type = etType.text.toString().ifEmpty { "Walk" }
            val duration = etDuration.text.toString().toIntOrNull() ?: 30
            val calories = etCalories.text.toString().toIntOrNull() ?: 100
            val a = ActivityEntity(userId = "localUser", type = type, durationMinutes = duration, calories = calories, timestamp = System.currentTimeMillis())
            lifecycleScope.launch { repo.addActivity(a) }
            etType.text.clear(); etDuration.text.clear(); etCalories.text.clear()
        }

        lifecycleScope.launch {
            repo.getActivitiesFlow("localUser").collect { list ->
                adapter.update(list)
            }
        }

        return v
    }
}
