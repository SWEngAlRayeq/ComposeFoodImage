package app.food_image.data.remote

import app.food_image.data.model.FoodResponse
import retrofit2.http.GET

interface FoodApi {

    @GET("api/")
    suspend fun getRandomFoodImage(): FoodResponse

}