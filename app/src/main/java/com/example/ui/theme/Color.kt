package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// "Sophisticated Dark" Design System Palette
val SophisticatedDarkBg = Color(0xFF0D0B14)        // Deep obsidian plum background
val SophisticatedNavBg = Color(0xFF15121B)         // Deep plum slate for bottom bar/details
val SophisticatedCardBg = Color(0xFF1A1423)        // Primary deep card container
val SophisticatedHighlightBg = Color(0xFF2D2438)   // Secondary dark card / button active states
val SophisticatedAccent = Color(0xFFD8B4FE)        // Bright lavender amethyst accent
val SophisticatedMidtone = Color(0xFFA78BFA)       // Midtone lilac for subtexts and borders
val SophisticatedText = Color(0xFFF3E8FF)          // High-contrast clean lavender-white text

// Material 3 mappings for the theme
val PurplePrimary = SophisticatedAccent
val PurpleSecondary = SophisticatedMidtone
val PurpleTertiary = Color(0xFFD4AF37)             // Keep subtle luxury gold for jewelry flair
val PurpleBackground = SophisticatedDarkBg
val PurpleSurface = SophisticatedCardBg
val PurpleOnPrimary = SophisticatedDarkBg
val PurpleOnSecondary = SophisticatedDarkBg
val PurpleOnBackground = SophisticatedText
val PurpleOnSurface = SophisticatedText
val DarkCard = SophisticatedCardBg
