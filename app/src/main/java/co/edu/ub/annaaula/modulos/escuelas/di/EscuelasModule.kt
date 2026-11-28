package co.edu.ub.annaaula.modulos.escuelas.di

import co.edu.ub.annaaula.modulos.escuelas.data.remote.EscuelaApi
import co.edu.ub.annaaula.modulos.escuelas.data.repository.EscuelaRepositoryImpl
import co.edu.ub.annaaula.modulos.escuelas.domain.repository.EscuelaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class EscuelasModule {

    // Cuando alguien pida EscuelaRepository, Hilt entrega EscuelaRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindEscuelaRepository(impl: EscuelaRepositoryImpl): EscuelaRepository

    companion object {
        @Provides
        @Singleton
        fun provideEscuelaApi(retrofit: Retrofit): EscuelaApi = retrofit.create(EscuelaApi::class.java)
    }
}
