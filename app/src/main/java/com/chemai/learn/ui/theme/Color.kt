package com.chemai.learn.ui.theme

import androidx.compose.ui.graphics.Color

/*
 * ChemAI palette — ported from the iWill design reference (light "glass" style)
 * and re-applied to a chemistry learning context. Light-mode values are the
 * extracted iWill tokens; dark-mode values are contrast-adjusted derivatives of
 * the same hues (iWill ships light-only).
 */
object ChemAiPalette {
    // Surfaces and ink
    val Surface = Color(0xFFFDFEFF)
    val SurfaceMuted = Color(0xB8FDFEFF)      // rgba(253,254,255,0.72)
    val DoneFill = Color(0xFFEEF5F6)
    val Glass = Color(0x8CFFFFFF)             // rgba(255,255,255,0.55)
    val GlassLight = Color(0x59FFFFFF)        // rgba(255,255,255,0.35)
    val Ink = Color(0xFF17191B)
    val InkSoft = Color(0xFF3D4448)
    val InkMuted = Color(0xFF51595E)
    val Outline = Color(0xFFE9EBEC)

    // Signature tints
    val Mint = Color(0xFFA0EEDD)
    val MintSoft = Color(0xFFC4F1E6)
    val IcyBlue = Color(0xFFE0F2F8)
    val Sky = Color(0xFFCBE5F6)
    val Lavender = Color(0xFFD0B8F2)
    val Lemon = Color(0xFFFFF06E)
    val Coral = Color(0xFFFF9685)

    // Status
    val Success = Color(0xFF0E6B55)
    val Danger = Color(0xFFA4271A)
    val DangerSoft = Color(0xFFFDE2DE)
    val Warning = Color(0xFF8A5A00)

    // Bottom-nav selection indicator (soft mint)
    val PrimaryMintIndicator = Color(0xFFC4F1E6)

    // Hero gradient: mint -> icy blue -> sky (diagonal)
    val HeroGradient = listOf(Color(0xFF9DECD9), Color(0xFFD3EEF4), Color(0xFFCDE6F6))
}

/**
 * Pastel accents used by dashboard quick-access cards and progress rings.
 * Reused from the iWill swatch row so cards stay visually consistent.
 */
@androidx.compose.runtime.Immutable
data class ChemAccent(
    val name: String,
    val swatch: Color,   // chip / card fill
    val accent: Color,   // stronger tone for rings and progress
    val accentSoft: Color
)

object ChemAccents {
    val Lavender = ChemAccent("lavender", Color(0xFFD0B8F2), Color(0xFFA98BEA), Color(0xFFEADFFB))
    val Lemon = ChemAccent("lemon", Color(0xFFFFF06E), Color(0xFFE3C94E), Color(0xFFF7EDD3))
    val Coral = ChemAccent("coral", Color(0xFFFF9685), Color(0xFFFF9F7A), Color(0xFFFFE4D6))
    val Mint = ChemAccent("mint", Color(0xFFA0EEDD), Color(0xFF5FD9BD), Color(0xFFD9F4EC))
    val Sky = ChemAccent("sky", Color(0xFFBFE3F7), Color(0xFF5AAEF0), Color(0xFFDCECFC))
    val Peach = ChemAccent("peach", Color(0xFFFFD3B6), Color(0xFFF2A56B), Color(0xFFFFE9DA))
    val Sage = ChemAccent("sage", Color(0xFFCFE8C4), Color(0xFF8FBE7C), Color(0xFFE8F3E2))
    val Periwinkle = ChemAccent("periwinkle", Color(0xFFC9D0F6), Color(0xFF8B96E8), Color(0xFFE4E8FB))

    /** Ordered palette for cycling through cards. */
    val All = listOf(Lavender, Lemon, Coral, Mint, Sky, Peach, Sage, Periwinkle)
}
