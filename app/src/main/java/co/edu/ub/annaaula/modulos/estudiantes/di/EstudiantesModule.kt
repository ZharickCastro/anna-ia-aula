package co.edu.ub.annaaula.modulos.estudiantes.di

import co.edu.ub.annaaula.modulos.estudiantes.data.remote.EstudianteApi
import co.edu.ub.annaaula.modulos.estudiantes.data.repository.EstudianteRepositoryImpl
import co.edu.ub.annaaula.modulos.estudiantes.domain.repository.EstudianteRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class EstudiantesModule {

    // Cuando alguien pida EstudianteRepository, Hilt entrega EstudianteRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindEstudianteRepository(impl: EstudianteRepositoryImpl): EstudianteRepository

    companion object {
        @Provides
        @Singleton
        fun provideEstudianteApi(retrofit: Retrofit): EstudianteApi = retrofit.create(EstudianteApi::class.java)
    }
}
