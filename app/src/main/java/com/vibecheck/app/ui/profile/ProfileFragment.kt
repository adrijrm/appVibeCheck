package com.vibecheck.app.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.vibecheck.app.data.model.DemoData
import com.vibecheck.app.databinding.FragmentProfileBinding
import com.vibecheck.app.ui.auth.LoginActivity
import com.vibecheck.app.utils.SessionManager
import android.view.LayoutInflater as LI
import android.view.ViewGroup as VG
import androidx.recyclerview.widget.RecyclerView
import com.vibecheck.app.data.model.Vibe
import com.vibecheck.app.databinding.ItemVibeHistoryBinding

class ProfileFragment : Fragment() {

    private var _b: FragmentProfileBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentProfileBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val user = SessionManager.currentUser ?: return

        b.tvAvatar.text       = user.avatar
        b.tvName.text         = user.name
        b.tvEmail.text        = user.email
        b.tvVibesCount.text   = DemoData.MY_VIBES.size.toString()
        b.tvPlacesCount.text  = user.placesVisited.toString()

        b.rvMyVibes.layoutManager = LinearLayoutManager(requireContext())
        b.rvMyVibes.adapter = VibeHistoryAdapter(DemoData.MY_VIBES)

        b.btnLogout.setOnClickListener {
            SessionManager.logout()
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finish()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class VibeHistoryAdapter(private val items: List<Vibe>) :
    RecyclerView.Adapter<VibeHistoryAdapter.VH>() {

    inner class VH(val b: ItemVibeHistoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(v: Vibe) {
            b.tvPlace.text    = v.placeName
            b.tvVibeType.text = v.vibeType
            b.tvMsg.text      = if (v.message.isNotEmpty()) "\"${v.message}\"" else ""
            b.tvTime.text     = v.timeAgo
        }
    }

    override fun onCreateViewHolder(p: VG, t: Int) =
        VH(ItemVibeHistoryBinding.inflate(LI.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(items[pos])
    override fun getItemCount() = items.size
}
