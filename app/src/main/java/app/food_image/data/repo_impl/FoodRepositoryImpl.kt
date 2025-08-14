package app.food_image.data.repo_impl

import app.food_image.data.model.FoodResponse
import app.food_image.data.remote.FoodApi
import app.food_image.domain.repo.FoodRepository
import javax.inject.Inject

class FoodRepositoryImpl @Inject constructor(
    private val foodApi: FoodApi
) : FoodRepository {
    override suspend fun getRandomFoodImage(): FoodResponse {
        return foodApi.getRandomFoodImage()
    }
}