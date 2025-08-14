package app.food_image.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.food_image.domain.usecase.GetRandomFoodUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class FoodViewModel @Inject constructor(
    private val getRandomFoodUseCase: GetRandomFoodUseCase
) : ViewModel() {

    private val _foodImage = MutableStateFlow<String?>(null)
    val foodImage = _foodImage.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun loadFoodImage() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = getRandomFoodUseCase()
                _foodImage.value = response.image
            } catch (e: Exception) {
                _foodImage.value = e.localizedMessage
            } finally {
                _isLoading.value = false
            }
        }
    }


}