package com.example.catalogofilmes.navegacao

object Rotas {
    const val TelaLogin = "tela_login"
    const val TelaCadastro = "tela_cadastro"
    const val TelaInicial = "tela_inicial"
    const val TelaDetalhes = "tela_detalhes"
    const val TelaFavoritos = "tela_favoritos"
    const val TelaConfiguracoes = "tela_configuracoes"

    fun detalhesComId(idFilme: Int): String {
        return "$TelaDetalhes/$idFilme"
    }
}