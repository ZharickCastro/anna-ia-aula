package co.edu.ub.annaaula.di

import co.edu.ub.annaaula.data.repository.AuthRepositoryImpl
import co.edu.ub.annaaula.data.repository.ConsultaRepositoryImpl
import co.edu.ub.annaaula.data.repository.DocenteRepositoryImpl
import co.edu.ub.annaaula.data.repository.EscuelaRepositoryImpl
import co.edu.ub.annaaula.data.repository.EstudianteRepositoryImpl
import co.edu.ub.annaaula.data.repository.GrupoRepositoryImpl
import co.edu.ub.annaaula.data.repository.MateriaRepositoryImpl
import co.edu.ub.annaaula.data.repository.ServidorRepositoryImpl
import co.edu.ub.annaaula.data.repository.TareaRepositoryImpl
import co.edu.ub.annaaula.domain.repository.AuthRepository
import co.edu.ub.annaaula.domain.repository.ConsultaRepository
import co.edu.ub.annaaula.domain.repository.DocenteRepository
import co.edu.ub.annaaula.domain.repository.EscuelaRepository
import co.edu.ub.annaaula.domain.repository.EstudianteRepository
import co.edu.ub.annaaula.domain.repository.GrupoRepository
import co.edu.ub.annaaula.domain.repository.MateriaRepository
import co.edu.ub.annaaula.domain.repository.ServidorRepository
import co.edu.ub.annaaula.domain.repository.TareaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Le dice a Hilt qué clase entregar cuando alguien pide un repositorio.
 * Ej.: un caso de uso pide EscuelaRepository (la interfaz del dominio) y Hilt le entrega
 * EscuelaRepositoryImpl (la clase de data que llama a la API).
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindConsultaRepository(impl: ConsultaRepositoryImpl): ConsultaRepository

    @Binds
    @Singleton
    abstract fun bindDocenteRepository(impl: DocenteRepositoryImpl): DocenteRepository

    @Binds
    @Singleton
    abstract fun bindEscuelaRepository(impl: EscuelaRepositoryImpl): EscuelaRepository

    @Binds
    @Singleton
    abstract fun bindEstudianteRepository(impl: EstudianteRepositoryImpl): EstudianteRepository

    @Binds
    @Singleton
    abstract fun bindGrupoRepository(impl: GrupoRepositoryImpl): GrupoRepository

    @Binds
    @Singleton
    abstract fun bindMateriaRepository(impl: MateriaRepositoryImpl): MateriaRepository

    @Binds
    @Singleton
    abstract fun bindTareaRepository(impl: TareaRepositoryImpl): TareaRepository

    @Binds
    @Singleton
    abstract fun bindServidorRepository(impl: ServidorRepositoryImpl): ServidorRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}
