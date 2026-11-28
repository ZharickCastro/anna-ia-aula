package co.edu.ub.annaaula.modulos.tareas.di

import co.edu.ub.annaaula.modulos.tareas.data.remote.TareaApi
import co.edu.ub.annaaula.modulos.tareas.data.repository.TareaRepositoryImpl
import co.edu.ub.annaaula.modulos.tareas.domain.repository.TareaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TareasModule {

    // Cuando alguien pida TareaRepository, Hilt entrega TareaRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindTareaRepository(impl: TareaRepositoryImpl): TareaRepository

    companion object {
        @Provides
        @Singleton
        fun provideTareaApi(retrofit: Retrofit): TareaApi = retrofit.create(TareaApi::class.java)
    }
}
