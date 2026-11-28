package co.edu.ub.annaaula.modulos.docentes.di

import co.edu.ub.annaaula.modulos.docentes.data.remote.DocenteApi
import co.edu.ub.annaaula.modulos.docentes.data.repository.DocenteRepositoryImpl
import co.edu.ub.annaaula.modulos.docentes.domain.repository.DocenteRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DocentesModule {

    // Cuando alguien pida DocenteRepository, Hilt entrega DocenteRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindDocenteRepository(impl: DocenteRepositoryImpl): DocenteRepository

    companion object {
        @Provides
        @Singleton
        fun provideDocenteApi(retrofit: Retrofit): DocenteApi = retrofit.create(DocenteApi::class.java)
    }
}
