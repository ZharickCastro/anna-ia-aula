package co.edu.ub.annaaula.modulos.grupos.di

import co.edu.ub.annaaula.modulos.grupos.data.remote.GrupoApi
import co.edu.ub.annaaula.modulos.grupos.data.repository.GrupoRepositoryImpl
import co.edu.ub.annaaula.modulos.grupos.domain.repository.GrupoRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class GruposModule {

    // Cuando alguien pida GrupoRepository, Hilt entrega GrupoRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindGrupoRepository(impl: GrupoRepositoryImpl): GrupoRepository

    companion object {
        @Provides
        @Singleton
        fun provideGrupoApi(retrofit: Retrofit): GrupoApi = retrofit.create(GrupoApi::class.java)
    }
}
