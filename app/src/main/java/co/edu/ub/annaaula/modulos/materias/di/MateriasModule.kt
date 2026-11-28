package co.edu.ub.annaaula.modulos.materias.di

import co.edu.ub.annaaula.modulos.materias.data.remote.MateriaApi
import co.edu.ub.annaaula.modulos.materias.data.repository.MateriaRepositoryImpl
import co.edu.ub.annaaula.modulos.materias.domain.repository.MateriaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MateriasModule {

    // Cuando alguien pida MateriaRepository, Hilt entrega MateriaRepositoryImpl
    @Binds
    @Singleton
    abstract fun bindMateriaRepository(impl: MateriaRepositoryImpl): MateriaRepository

    companion object {
        @Provides
        @Singleton
        fun provideMateriaApi(retrofit: Retrofit): MateriaApi = retrofit.create(MateriaApi::class.java)
    }
}
