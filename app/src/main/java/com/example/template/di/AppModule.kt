package com.example.template.di

import android.app.Application
import androidx.room.Room
import com.example.template.data.local.dao.ExerciseDao
import com.example.template.data.local.db.ExerciseDatabase
import com.example.template.data.remote.ExerciseApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(app: Application): ExerciseDatabase {
        //these 2 lines encrypt db(don't forget to import dependencies):
        val passphrase = SQLiteDatabase.getBytes("super-secret".toCharArray())
        val factory = SupportFactory(passphrase)

        return Room.databaseBuilder(app,
            ExerciseDatabase::class.java, "exercise_db"
        ).openHelperFactory(factory).build()
    }

    @Provides
    fun provideExerciseDao(db: ExerciseDatabase): ExerciseDao = db.ExerciseDao()

    @Provides
    @Singleton
    fun provideExerciseApi(retrofit: Retrofit): ExerciseApi {
        return retrofit.create(ExerciseApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(/*TODO!!!!*/"YOUR_BASE_API_URL_HERE/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}