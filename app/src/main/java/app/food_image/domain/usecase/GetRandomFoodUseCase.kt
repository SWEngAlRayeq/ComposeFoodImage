package app.food_image.domain.usecase

import app.food_image.data.model.FoodResponse
import app.food_image.domain.repo.FoodRepository
import javax.inject.Inject

class GetRandomFoodUseCase @Inject constructor(
    private val foodRepository: FoodRepository
) {
    suspend operator fun invoke(): FoodResponse =
        foodRepository.getRandomFoodImage()
}