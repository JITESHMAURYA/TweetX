//OLD

//package com.example.twitterclone.ui.theme
//
//import androidx.compose.ui.graphics.Color
//
//val TwitterBlue          = Color(0xFF1D9BF0)
//val TwitterBlack         = Color(0xFF000000)
//val TwitterDarkSurface   = Color(0xFF16181C)
//val TwitterBorder        = Color(0xFF2F3336)
//val TwitterSecondaryText = Color(0xFF71767B)
//val TwitterRed           = Color(0xFFF4212E)


package com.example.twitterclone.ui.theme

import androidx.compose.ui.graphics.Color

// ── Core Palette ─────────────────────────────────────────────────────────────
val Midnight        = Color(0xFF070B13)   // deepest background
val Abyss           = Color(0xFF0C1120)   // secondary background
val Obsidian        = Color(0xFF111827)   // card surface
val Graphite        = Color(0xFF1A2336)   // elevated surface
val IronBorder      = Color(0xFF1E2D47)   // subtle divider
val SteelBorder     = Color(0xFF253450)   // visible border

// ── Accent ────────────────────────────────────────────────────────────────────
val ElectricBlue    = Color(0xFF4A90FA)   // primary accent
val NeonViolet      = Color(0xFF8B5CF6)   // secondary accent
val CyberTeal       = Color(0xFF06B6D4)   // tertiary accent
val AccentGlow      = Color(0x334A90FA)   // glow layer

// ── Text ──────────────────────────────────────────────────────────────────────
val SnowWhite       = Color(0xFFF8FAFC)
val CloudGray       = Color(0xFFCBD5E1)
val SlateGray       = Color(0xFF64748B)
val DimGray         = Color(0xFF334155)

// ── Status ────────────────────────────────────────────────────────────────────
val CoralRed        = Color(0xFFF43F5E)
val CoralRedDim     = Color(0x33F43F5E)
val EmeraldGreen    = Color(0xFF10B981)
val AmberGold       = Color(0xFFF59E0B)

// ── Gradients (used as list arguments to Brush) ───────────────────────────────
val GradientStart   = ElectricBlue
val GradientEnd     = NeonViolet
val GradientList    = listOf(ElectricBlue, NeonViolet)
val GradientTeal    = listOf(CyberTeal, ElectricBlue)

// ── Legacy aliases (keeps existing references compiling) ─────────────────────
val TwitterBlue          = ElectricBlue
val TwitterBlack         = Midnight
val TwitterDarkSurface   = Abyss
val TwitterBorder        = IronBorder
val TwitterSecondaryText = SlateGray
val TwitterRed           = CoralRed