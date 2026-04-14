package com.example.catalogofilmes.dados

import com.example.catalogofilmes.BuildConfig
import com.example.catalogofilmes.modelo.Filme
import com.example.catalogofilmes.rede.ServicoTmdb
import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RepositorioFilmes {

    private val servico: ServicoTmdb by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .addConverterFactory(
                GsonConverterFactory.create(
                    GsonBuilder().create()
                )
            )
            .build()
            .create(ServicoTmdb::class.java)
    }

    suspend fun listarPopulares(): List<Filme> {
        return servico
            .listarFilmesPopulares(chaveApi = BuildConfig.TMDB_API_KEY)
            .resultados
            .map { it.paraFilme() }
    }

    suspend fun buscarFilmes(consulta: String): List<Filme> {
        if (consulta.isBlank()) {
            return listarPopulares()
        }

        return servico
            .buscarFilmes(
                chaveApi = BuildConfig.TMDB_API_KEY,
                consulta = consulta
            )
            .resultados
            .map { it.paraFilme() }
    }

    suspend fun buscarDetalhesFilme(idFilme: Int): Filme {
        return servico
            .buscarDetalhesFilme(
                idFilme = idFilme,
                chaveApi = BuildConfig.TMDB_API_KEY
            )
            .paraFilme()
    }
}