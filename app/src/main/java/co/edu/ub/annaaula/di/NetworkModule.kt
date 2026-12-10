package co.edu.ub.annaaula.di

import co.edu.ub.annaaula.data.remote.AuthApi
import co.edu.ub.annaaula.data.remote.AutorizacionInterceptor
import co.edu.ub.annaaula.data.remote.ConsultaApi
import co.edu.ub.annaaula.data.remote.DocenteApi
import co.edu.ub.annaaula.data.remote.EscuelaApi
import co.edu.ub.annaaula.data.remote.EstudianteApi
import co.edu.ub.annaaula.data.remote.GrupoApi
import co.edu.ub.annaaula.data.remote.MateriaApi
import co.edu.ub.annaaula.data.remote.ServidorApi
import co.edu.ub.annaaula.data.remote.TareaApi
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    val BASE_URL: String = co.edu.ub.annaaula.BuildConfig.URL_AULA

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder().serializeNulls().create()

    @Provides
    @Singleton
    fun provideOkHttp(autorizacion: AutorizacionInterceptor): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(autorizacion)
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(180, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    @Provides
    @Singleton
    fun provideRetrofit(gson: Gson, client: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create(gson))
        .build()


    @Provides
    @Singleton
    fun provideConsultaApi(retrofit: Retrofit): ConsultaApi = retrofit.create(ConsultaApi::class.java)

    @Provides
    @Singleton
    fun provideDocenteApi(retrofit: Retrofit): DocenteApi = retrofit.create(DocenteApi::class.java)

    @Provides
    @Singleton
    fun provideEscuelaApi(retrofit: Retrofit): EscuelaApi = retrofit.create(EscuelaApi::class.java)

    @Provides
    @Singleton
    fun provideEstudianteApi(retrofit: Retrofit): EstudianteApi = retrofit.create(EstudianteApi::class.java)

    @Provides
    @Singleton
    fun provideGrupoApi(retrofit: Retrofit): GrupoApi = retrofit.create(GrupoApi::class.java)

    @Provides
    @Singleton
    fun provideMateriaApi(retrofit: Retrofit): MateriaApi = retrofit.create(MateriaApi::class.java)

    @Provides
    @Singleton
    fun provideTareaApi(retrofit: Retrofit): TareaApi = retrofit.create(TareaApi::class.java)

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideServidorApi(retrofit: Retrofit): ServidorApi = retrofit.create(ServidorApi::class.java)
}
