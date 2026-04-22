package com.vibecheck.app.data.model

// ── Demo user ─────────────────────────────────────────────────────────────
data class DemoUser(
    val name: String  = "Ana García",
    val email: String = "ana@demo.com",
    val avatar: String = "AG",          // initials
    val vibesPosted: Int = 12,
    val placesVisited: Int = 8
)

// ── Place ──────────────────────────────────────────────────────────────────
data class Place(
    val id: String,
    val name: String,
    val area: String,
    val emoji: String,
    val latitude: Double,
    val longitude: Double,
    var vibeScore: Int,
    var currentVibe: String,
    var activeUsers: Int,
    val category: String = "General"
)

// ── Vibe ───────────────────────────────────────────────────────────────────
data class Vibe(
    val id: String,
    val placeId: String,
    val placeName: String,
    val vibeType: String,
    val intensity: Int,
    val message: String,
    val userName: String,
    val userInitials: String,
    val timeAgo: String
)

// ── Vibe types ─────────────────────────────────────────────────────────────
enum class VibeType(val label: String, val emoji: String, val colorHex: String) {
    FIRE   ("Ardiendo",  "🔥", "#E07E6A"),
    TRENDY ("De moda",   "✨", "#A98FD4"),
    PARTY  ("Fiesta",    "🎉", "#E8C96A"),
    CHILL  ("Relajado",  "🌿", "#7AAB8A"),
    QUIET  ("Tranquilo", "☕", "#6AADD4"),
    DEAD   ("Muerto",    "😴", "#AAAAAA");
    val fullLabel get() = "$emoji $label"
}

// ── Seed data ──────────────────────────────────────────────────────────────
object DemoData {

    val DEMO_USER = DemoUser()

    val PLACES = mutableListOf(
        Place("p1","Zona Gastro Angelópolis","Angelópolis","🍜",19.0231,-98.2389,94,"🔥 Ardiendo",38,"Comida"),
        Place("p2","Parque Lineal",          "Angelópolis","🌿",19.0267,-98.2344,68,"🌿 Relajado", 22,"Parque"),
        Place("p3","Zócalo de Puebla",       "Centro Hist.","🎀",19.0433,-98.1980,87,"✨ De moda",  55,"Plaza"),
        Place("p4","Café Quinto Piso",       "Cholula",    "☕",19.0589,-98.3073,44,"☕ Tranquilo",  9,"Café"),
        Place("p5","Rooftop La Estrella",    "Centro",     "🌙",19.0401,-98.2012,96,"🎉 Fiesta",   73,"Bar"),
        Place("p6","Antro Distrito",         "Reserva",    "🎵",19.0050,-98.2350,82,"🔥 Ardiendo", 41,"Antro"),
        Place("p7","Mercado El Carmen",      "Centro Hist.","🛒",19.0450,-98.2010,60,"😊 Normal",   17,"Mercado"),
        Place("p8","Cholula Gran Plaza",     "Cholula",    "🛍️",19.0620,-98.3040,55,"🛍 Normal",   24,"Mall")
    )

    val VIBES = mutableListOf(
        Vibe("v1","p1","Zona Gastro","🔥 Ardiendo",90,"¡Lleno y delicioso! La terraza está increíble 🙌","Ana G.","AG","hace 5 min"),
        Vibe("v2","p3","Zócalo","✨ De moda",80,"Hay música en vivo en el atrio ✨","Luis M.","LM","hace 12 min"),
        Vibe("v3","p5","Rooftop","🎉 Fiesta",95,"La fila da vuelta al edificio 😱 pero vale la pena","Sofía R.","SR","hace 3 min"),
        Vibe("v4","p2","Parque Lineal","🌿 Relajado",60,"Fresco y tranquilo, ideal para correr 🌸","Carlos T.","CT","hace 20 min"),
        Vibe("v5","p6","Antro Distrito","🔥 Ardiendo",88,"Open bar hasta las 12 🍹🔥","Mia P.","MP","hace 8 min"),
        Vibe("v6","p4","Café Quinto","☕ Tranquilo",45,"Perfecto para trabajar con laptop 💻","Diego V.","DV","hace 1 hr")
    )

    // Vibes the demo user has posted (for profile)
    val MY_VIBES = mutableListOf(
        Vibe("mv1","p1","Zona Gastro","🔥 Ardiendo",90,"¡Increíble el ambiente hoy!","Ana G.","AG","hace 2 hrs"),
        Vibe("mv2","p3","Zócalo","✨ De moda",75,"Evento fotográfico chulísimo","Ana G.","AG","ayer"),
        Vibe("mv3","p5","Rooftop","🎉 Fiesta",95,"La mejor noche del año 🎉","Ana G.","AG","hace 3 días")
    )
}
