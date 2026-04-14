package com.example.catalogofilmes.dados

import android.content.Context
import com.example.catalogofilmes.modelo.Filme
import com.example.catalogofilmes.modelo.Usuario
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PreferenciasApp(contexto: Context) {

    private val preferencias = contexto.getSharedPreferences(
        "catalogo_filmes_preferencias",
        Context.MODE_PRIVATE
    )

    private val gson = Gson()

    companion object {
        private const val CHAVE_USUARIO = "usuario"
        private const val CHAVE_FAVORITOS = "favoritos"
        private const val CHAVE_LOGADO = "logado"
    }

    fun salvarUsuario(usuario: Usuario) {
        val usuarioJson = gson.toJson(usuario)
        preferencias.edit().putString(CHAVE_USUARIO, usuarioJson).apply()
    }

    fun obterUsuario(): Usuario? {
        val usuarioJson = preferencias.getString(CHAVE_USUARIO, null) ?: return null
        return gson.fromJson(usuarioJson, Usuario::class.java)
    }

    fun validarLogin(email: String, senha: String): Boolean {
        val usuario = obterUsuario() ?: return false
        return usuario.email == email && usuario.senha == senha
    }

    fun salvarSessaoLogada(logado: Boolean) {
        preferencias.edit().putBoolean(CHAVE_LOGADO, logado).apply()
    }

    fun estaLogado(): Boolean {
        return preferencias.getBoolean(CHAVE_LOGADO, false)
    }

    fun sairDaConta() {
        preferencias.edit().putBoolean(CHAVE_LOGADO, false).apply()
    }

    fun obterFavoritos(): MutableList<Filme> {
        val favoritosJson = preferencias.getString(CHAVE_FAVORITOS, null) ?: return mutableListOf()

        val tipoLista = object : TypeToken<MutableList<Filme>>() {}.type
        return gson.fromJson(favoritosJson, tipoLista) ?: mutableListOf()
    }

    fun salvarFavoritos(listaFavoritos: List<Filme>) {
        val favoritosJson = gson.toJson(listaFavoritos)
        preferencias.edit().putString(CHAVE_FAVORITOS, favoritosJson).apply()
    }

    fun ehFavorito(idFilme: Int): Boolean {
        return obterFavoritos().any { it.id == idFilme }
    }

    fun adicionarOuRemoverFavorito(filme: Filme): Boolean {
        val favoritos = obterFavoritos()
        val jaExiste = favoritos.any { it.id == filme.id }

        if (jaExiste) {
            favoritos.removeAll { it.id == filme.id }
            salvarFavoritos(favoritos)
            return false
        } else {
            favoritos.add(filme)
            salvarFavoritos(favoritos)
            return true
        }
    }
}