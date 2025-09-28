package com.example.mysukitechnicalapp.di

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import com.example.mysukitechnicalapp.BuildConfig
import com.example.mysukitechnicalapp.data.local.SessionManager
import com.example.mysukitechnicalapp.data.remote.api_service.AuthenticationApiService
import com.example.mysukitechnicalapp.data.remote.interceptor.AuthTokenInterceptor
import com.example.mysukitechnicalapp.data.remote.repository.AuthRepositoryImpl
import com.example.mysukitechnicalapp.domain.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    @Named("supabase_url")
    fun provideSupabaseUrl(): String = BuildConfig.SUPABASE_URL

    @Provides
    @Singleton
    @Named("supabase_anon_key")
    fun provideSupabaseAnonKey(): String = BuildConfig.SUPABASE_ANON_KEY

    @Provides
    @Singleton
    fun provideOkHttpClient(
        @Named("supabase_anon_key") anonKey: String,
        authTokenInterceptor: AuthTokenInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authTokenInterceptor)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .addInterceptor { chain ->
                val original = chain.request()
                val requestBuilder = original.newBuilder()
                    .header("apikey", anonKey)
                val request = requestBuilder.build()

                Log.d("NetworkModule", "=== HTTP REQUEST ===")
                Log.d("NetworkModule", "Method: ${request.method}")
                Log.d("NetworkModule", "URL: ${request.url}")
                Log.d("NetworkModule", "Headers:")
                request.headers.forEach { header ->
                    Log.d("NetworkModule", "  ${header.first}: ${header.second}")
                }

                chain.proceed(request)
            }
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        @Named("supabase_url") baseUrl: String
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideSupabaseAuthService(retrofit: Retrofit): AuthenticationApiService {
        return retrofit.create(AuthenticationApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        service: AuthenticationApiService,
        sessionManager: SessionManager
    ): AuthRepository {
        return AuthRepositoryImpl(service, sessionManager)
    }

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            produceFile = { context.dataStoreFile("user_session.preferences_pb") }
        )
    }

    @Provides
    @Singleton
    fun provideSessionManager(dataStore: DataStore<Preferences>): SessionManager {
        return SessionManager(dataStore)
    }
}