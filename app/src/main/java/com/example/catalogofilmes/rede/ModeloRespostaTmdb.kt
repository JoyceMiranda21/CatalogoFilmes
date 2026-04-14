package com.example.catalogofilmes.rede

import com.example.catalogofilmes.modelo.Filme
import com.google.gson.annotations.SerializedName

data class RespostaListaFilmes(
    @SerializedName("results")
    val resultados: List<FilmeDto>
)

data class FilmeDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val titulo: String,

    @SerializedName("overview")
    val sinopse: String,

    @SerializedName("vote_average")
    val nota: Double,

    @SerializedName("release_date")
    val dataLancamento: String,

    @SerializedName("poster_path")
    val caminhoPoster: String?
) {
    fun paraFilme(): Filme {
        return Filme(
            id = id,
            titulo = titulo,
            sinopse = sinopse.ifBlank { "Sinopse não disponível." },
            nota = nota,
            dataLancamento = dataLancamento.ifBlank { "Data não disponível" },
            caminhoPoster = caminhoPoster
        )
    }
}