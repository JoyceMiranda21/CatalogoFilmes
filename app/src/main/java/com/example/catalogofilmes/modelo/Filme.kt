package com.example.catalogofilmes.modelo

data class Filme(
    val id: Int,
    val titulo: String,
    val sinopse: String,
    val nota: Double,
    val dataLancamento: String,
    val caminhoPoster: String?
) {
    fun urlPoster(): String? {
        if (caminhoPoster.isNullOrBlank()) return null
        return "https://image.tmdb.org/t/p/w500$caminhoPoster"
    }

    fun descricaoCurta(): String {
        if (sinopse.length <= 120) return sinopse
        return sinopse.take(120).trim() + "..."
    }
}