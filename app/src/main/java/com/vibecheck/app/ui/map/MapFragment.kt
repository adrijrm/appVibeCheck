package com.vibecheck.app.ui.map

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.*
import com.vibecheck.app.R
import com.vibecheck.app.data.model.DemoData
import com.vibecheck.app.data.model.Place
import com.vibecheck.app.databinding.FragmentMapBinding
import com.vibecheck.app.ui.places.VibeBottomSheet

class MapFragment : Fragment(), OnMapReadyCallback {

    private var _b: FragmentMapBinding? = null
    private val b get() = _b!!
    private var gMap: GoogleMap? = null

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentMapBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFrag = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFrag.getMapAsync(this)

        b.fabVibe.setOnClickListener {
            val top = DemoData.PLACES.maxByOrNull { it.vibeScore } ?: return@setOnClickListener
            openVibeSheet(top)
        }
    }

    override fun onMapReady(map: GoogleMap) {
        gMap = map
        map.uiSettings.isZoomControlsEnabled = true
        map.uiSettings.isMapToolbarEnabled   = false

        // Soft beige map style
        try {
            map.setMapStyle(MapStyleOptions.loadRawResourceStyle(requireContext(), R.raw.map_style))
        } catch (_: Exception) {}

        // Center on Puebla
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(19.0414, -98.2063), 13f))

        // Add markers
        DemoData.PLACES.forEach { place ->
            val hue = when {
                place.vibeScore >= 85 -> BitmapDescriptorFactory.HUE_RED
                place.vibeScore >= 60 -> BitmapDescriptorFactory.HUE_YELLOW
                else                  -> BitmapDescriptorFactory.HUE_CYAN
            }
            map.addMarker(
                MarkerOptions()
                    .position(LatLng(place.latitude, place.longitude))
                    .title(place.emoji + " " + place.name)
                    .snippet(place.currentVibe + " · " + place.vibeScore + " pts")
                    .icon(BitmapDescriptorFactory.defaultMarker(hue))
            )?.tag = place.id
        }

        map.setOnMarkerClickListener { marker ->
            val place = DemoData.PLACES.find { it.id == marker.tag }
            place?.let { openVibeSheet(it) }
            false
        }
    }

    private fun openVibeSheet(place: Place) {
        VibeBottomSheet.newInstance(place)
            .show(parentFragmentManager, "VibeSheet")
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
