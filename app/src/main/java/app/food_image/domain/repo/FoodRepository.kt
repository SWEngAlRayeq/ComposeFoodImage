package app.food_image.domain.repo

import app.food_image.data.model.FoodResponse

interface FoodRepository {
    suspend fun getRandomFoodImage(): FoodResponse
}