package za.co.fittrack.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import za.co.fittrack.R
import za.co.fittrack.data.model.ActivityEntity
import java.text.SimpleDateFormat
import java.util.*

class ActivityAdapter(private var items: List<ActivityEntity>) : RecyclerView.Adapter<ActivityAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvType: TextView = view.findViewById(R.id.tv_type)
        val tvMeta: TextView = view.findViewById(R.id.tv_meta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_activity, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val a = items[position]
        holder.tvType.text = a.type
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        holder.tvMeta.text = "${a.durationMinutes} min • ${a.calories} kcal • ${sdf.format(Date(a.timestamp))}"
    }

    override fun getItemCount(): Int = items.size

    fun update(newItems: List<ActivityEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}
