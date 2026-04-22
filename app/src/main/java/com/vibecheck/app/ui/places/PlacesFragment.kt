package com.vibecheck.app.ui.places

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.chip.Chip
import com.vibecheck.app.data.model.DemoData
import com.vibecheck.app.data.model.Place
import com.vibecheck.app.data.model.Vibe
import com.vibecheck.app.data.model.VibeType
import com.vibecheck.app.databinding.BottomSheetVibeBinding
import com.vibecheck.app.databinding.FragmentPlacesBinding
import com.vibecheck.app.utils.SessionManager
import java.util.UUID

class PlacesFragment : Fragment() {

    private var _b: FragmentPlacesBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentPlacesBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        b.rvPlaces.layoutManager = LinearLayoutManager(requireContext())
        refreshList()
    }

    private fun refreshList() {
        val sorted = DemoData.PLACES.sortedByDescending { it.vibeScore }
        b.rvPlaces.adapter = PlacesAdapter(sorted) { place ->
            VibeBottomSheet.newInstance(place) { refreshList() }
                .show(parentFragmentManager, "VibeSheet")
        }
        b.tvTotal.text = "${sorted.size} lugares activos"
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ── VibeBottomSheet (shared by Map + Places) ───────────────────────────────
class VibeBottomSheet : BottomSheetDialogFragment() {

    private var _b: BottomSheetVibeBinding? = null
    private val b get() = _b!!
    private var selectedVibe: String? = null
    private var onDone: (() -> Unit)? = null

    companion object {
        private const val ARG_ID    = "place_id"
        private const val ARG_NAME  = "place_name"
        private const val ARG_EMOJI = "place_emoji"

        fun newInstance(place: Place, onDone: (() -> Unit)? = null) =
            VibeBottomSheet().apply {
                arguments = Bundle().apply {
                    putString(ARG_ID,    place.id)
                    putString(ARG_NAME,  place.name)
                    putString(ARG_EMOJI, place.emoji)
                }
                this.onDone = onDone
            }
    }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        BottomSheetVibeBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val placeId   = arguments?.getString(ARG_ID)    ?: ""
        val placeName = arguments?.getString(ARG_NAME)  ?: ""
        val emoji     = arguments?.getString(ARG_EMOJI) ?: "📍"

        b.tvPlaceName.text = "$emoji $placeName"

        VibeType.values().forEach { type ->
            val chip = Chip(requireContext()).apply {
                text        = type.fullLabel
                isCheckable = true
                setOnCheckedChangeListener { _, checked -> if (checked) selectedVibe = type.fullLabel }
            }
            b.chipGroupVibes.addView(chip)
        }

        b.seekIntensity.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, p: Int, f: Boolean) { b.tvIntensityVal.text = p.toString() }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        b.btnSubmit.setOnClickListener {
            val vibe = selectedVibe ?: run { b.tvError.visibility = View.VISIBLE; return@setOnClickListener }
            b.tvError.visibility = View.GONE

            val user = SessionManager.currentUser!!
            val newVibe = Vibe(
                id           = UUID.randomUUID().toString(),
                placeId      = placeId,
                placeName    = placeName,
                vibeType     = vibe,
                intensity    = b.seekIntensity.progress,
                message      = b.etMessage.text.toString().trim(),
                userName     = user.name,
                userInitials = user.avatar,
                timeAgo      = "ahora mismo"
            )
            // Save to demo lists
            DemoData.VIBES.add(0, newVibe)
            DemoData.MY_VIBES.add(0, newVibe)
            // Update place score
            DemoData.PLACES.find { it.id == placeId }?.apply {
                vibeScore    = minOf(99, vibeScore + b.seekIntensity.progress / 10)
                currentVibe  = vibe
            }
            onDone?.invoke()
            dismiss()
        }

        b.btnCancel.setOnClickListener { dismiss() }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
