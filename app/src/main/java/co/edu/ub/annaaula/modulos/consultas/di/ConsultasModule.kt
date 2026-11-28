package co.edu.ub.annaaula.modulos.consultas.di

import co.edu.ub.annaaula.modulos.consultas.data.remote.ConsultaApi
import co.edu.ub.annaaula.modulos.consultas.data.repository.ConsultaRepositoryImpl
import co.edu.ub.annaaula.modulos.consultas.domain.repository.ConsultaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ConsultasModule {

    // Cuando alguien pida ConsultaRepository, Hilt entrega ConsultaRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindConsultaRepository(impl: ConsultaRepositoryImpl): ConsultaRepository

    companion object {
        @Provides
        @Singleton
        fun provideConsultaApi(retrofit: Retrofit): ConsultaApi = retrofit.create(ConsultaApi::class.java)
    }
}
