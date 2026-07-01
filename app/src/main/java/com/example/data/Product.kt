package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val instagramUrl: String,
    val imageUrl: String = "",
    val vectorBgType: Int = 0, // 0 to 5 for beautiful procedural vector gradients
    val timestamp: Long = System.currentTimeMillis()
) {
    companion object {
        fun getPreloadedProducts(): List<Product> {
            return listOf(
                Product(
                    title = "Royal Amethyst Halo Ring",
                    price = 4500.0,
                    description = "A majestic 18k white gold ring featuring an exquisite cushion-cut amethyst surrounded by a delicate halo of sparkling brilliant diamonds.",
                    category = "Rings",
                    instagramUrl = "https://www.instagram.com",
                    vectorBgType = 0
                ),
                Product(
                    title = "Starlight Pearl Choker",
                    price = 8200.0,
                    description = "Hand-selected freshwater pearls strung on an adjustable elegant gold thread, punctuated by a dainty diamond-encrusted starburst pendant.",
                    category = "Necklaces",
                    instagramUrl = "https://www.instagram.com",
                    vectorBgType = 1
                ),
                Product(
                    title = "Orchid Blush Drop Earrings",
                    price = 3100.0,
                    description = "Dainty linear drops with hand-carved blush quartz stones and petite gold-plated petals that sway gracefully with every movement.",
                    category = "Earrings",
                    instagramUrl = "https://www.instagram.com",
                    vectorBgType = 2
                ),
                Product(
                    title = "Emperor Gold Link Bracelet",
                    price = 12500.0,
                    description = "A bold yet fluid heavy-link chain bracelet crafted in solid 22k yellow gold with an invisible clasp and high-polish finish.",
                    category = "Bracelets",
                    instagramUrl = "https://www.instagram.com",
                    vectorBgType = 3
                ),
                Product(
                    title = "Tiara Dewdrop Studs",
                    price = 2800.0,
                    description = "Sparkling teardrop-cut white sapphires set in minimalist 14k rose gold claw settings. The perfect everyday touch of royal brilliance.",
                    category = "Earrings",
                    instagramUrl = "https://www.instagram.com",
                    vectorBgType = 4
                )
            )
        }
    }
}
