package com.vibecheck.app.ui.places

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.vibecheck.app.data.model.Place
import com.vibecheck.app.databinding.ItemPlaceBinding

class PlacesAdapter(
    private val items: List<Place>,
    private val onClick: (Place) -> Unit
) : RecyclerView.Adapter<PlacesAdapter.VH>() {

    inner class VH(val b: ItemPlaceBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(p: Place) {
            b.tvEmoji.text    = p.emoji
            b.tvName.text     = p.name
            b.tvArea.text     = p.area
            b.tvVibe.text     = p.currentVibe
            b.tvScore.text    = "${p.vibeScore} pts"
            b.tvUsers.text    = "👥 ${p.activeUsers}"
            b.progress.progress = minOf(p.vibeScore, 100)
            b.root.setOnClickListener { onClick(p) }
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemPlaceBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(items[pos])
    override fun getItemCount() = items.size
}
