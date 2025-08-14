package app.food_image.di

import app.food_image.data.remote.FoodApi
import app.food_image.data.repo_impl.FoodRepositoryImpl
import app.food_image.domain.repo.FoodRepository
import app.food_image.domain.usecase.GetRandomFoodUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideBaseUrl() = "https://foodish-api.com/"

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }

    @Provides
    @Singleton
    fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

    @Provides
    @Singleton
    fun provideFoodApi(baseUrl: String, client: OkHttpClient): FoodApi =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FoodApi::class.java)

    @Provides
    @Singleton
    fun provideFoodRepository(api: FoodApi): FoodRepository =
        FoodRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideUseCase(repo: FoodRepository) =
        GetRandomFoodUseCase(repo)
}