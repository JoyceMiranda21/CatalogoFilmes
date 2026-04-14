package com.example.catalogofilmes.rede

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ServicoTmdb {

    @GET("movie/popular")
    suspend fun listarFilmesPopulares(
        @Query("api_key") chaveApi: String,
        @Query("language") idioma: String = "pt-BR",
        @Query("page") pagina: Int = 1
    ): RespostaListaFilmes

    @GET("search/movie")
    suspend fun buscarFilmes(
        @Query("api_key") chaveApi: String,
        @Query("query") consulta: String,
        @Query("language") idioma: String = "pt-BR",
        @Query("page") pagina: Int = 1,
        @Query("include_adult") incluirAdulto: Boolean = false
    ): RespostaListaFilmes

    @GET("movie/{movie_id}")
    suspend fun buscarDetalhesFilme(
        @Path("movie_id") idFilme: Int,
        @Query("api_key") chaveApi: String,
        @Query("language") idioma: String = "pt-BR"
    ): FilmeDto
}