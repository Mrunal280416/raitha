package com.raithavarta.utils

import com.raithavarta.models.FarmerStoryEntity
import com.raithavarta.models.TipEntity

object DummyDataProvider {
    val cropTypes = listOf("All", "Paddy", "Coconut", "Tomato", "Areca Nut", "Cotton", "Maize")

    fun tips(): List<TipEntity> = listOf(
        TipEntity(1, "Paddy Leaf Folder Alert", "Check folded leaves early in the morning.", "Remove affected leaves and keep field water at 2 cm.", "Spray neem extract every 10 days if pests cross threshold.", "Avoid spraying before rain; choose a calm evening.", "Apply urea only after standing water reduces.", "Paddy", "https://images.unsplash.com/photo-1536617621572-1d5f1e6269a0"),
        TipEntity(2, "Coconut Root Feeding", "Weak palms need slow nutrition support.", "Give balanced micronutrient mix near the root zone.", "Clean crown area and monitor rhinoceros beetle holes.", "Mulch basins before hot days to save soil moisture.", "Use compost with potash for better nut setting.", "Coconut", "https://images.unsplash.com/photo-1551220187-5c8d29a18d8d"),
        TipEntity(3, "Tomato Blight Watch", "Remove spotted leaves before disease spreads.", "Keep plants airy and avoid overhead watering.", "Use copper-based spray only as advised by local officers.", "After humid nights, inspect lower leaves first.", "Give calcium through drip to reduce fruit cracking.", "Tomato", "https://images.unsplash.com/photo-1592841200221-a6898f307baa"),
        TipEntity(4, "Areca Yellowing Care", "Yellow leaves may signal root stress.", "Improve drainage and remove water stagnation.", "Use neem cake to reduce soil pest pressure.", "After heavy rain, open channels around palms.", "Apply lime only after soil testing.", "Areca Nut", "https://images.unsplash.com/photo-1625246333195-78d9c38ad449"),
        TipEntity(5, "Cotton Sucking Pest Tip", "Look under leaves for whitefly and jassid.", "Use yellow sticky traps at field borders.", "Prefer neem oil first; rotate chemicals if needed.", "Do not spray during strong wind.", "Avoid excess nitrogen because it attracts pests.", "Cotton", "https://images.unsplash.com/photo-1594179047519-f347310d3322"),
        TipEntity(6, "Maize Fall Armyworm", "Small window-like leaf damage is an early sign.", "Put sand and lime mix in whorls for young plants.", "Use pheromone traps and follow local spray advice.", "Inspect after cloudy, humid evenings.", "Side dress nitrogen when plants are knee high.", "Maize", "https://images.unsplash.com/photo-1551754655-cd27e38d2076")
    )

    fun stories(): List<FarmerStoryEntity> = listOf(
        FarmerStoryEntity(1, "Savitha", "Mandya", "Saved paddy crop by following weekly pest alerts and using neem spray before pest spread.", "https://images.unsplash.com/photo-1595475207225-428b62bda831"),
        FarmerStoryEntity(2, "Ramesh", "Tumakuru", "Improved coconut yield with basin mulching, drip watering, and regular micronutrient feeding.", "https://images.unsplash.com/photo-1500651230702-0e2d8a49d4ad"),
        FarmerStoryEntity(3, "Basavaraj", "Dharwad", "Reduced tomato loss by removing diseased leaves early and using weather-aware spraying.", "https://images.unsplash.com/photo-1628352081506-83c43123ed6d")
    )
}
