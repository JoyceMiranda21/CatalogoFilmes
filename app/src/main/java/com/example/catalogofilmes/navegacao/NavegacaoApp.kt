package com.example.catalogofilmes.navegacao

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.catalogofilmes.dados.PreferenciasApp
import com.example.catalogofilmes.ui.telas.TelaCadastro
import com.example.catalogofilmes.ui.telas.TelaConfiguracoes
import com.example.catalogofilmes.ui.telas.TelaDetalhes
import com.example.catalogofilmes.ui.telas.TelaFavoritos
import com.example.catalogofilmes.ui.telas.TelaInicial
import com.example.catalogofilmes.ui.telas.TelaLogin

@Composable
fun NavegacaoApp() {
    val navController = rememberNavController()
    val contexto = LocalContext.current
    val preferenciasApp = remember { PreferenciasApp(contexto) }

    val destinoInicial = if (preferenciasApp.estaLogado()) {
        Rotas.TelaInicial
    } else {
        Rotas.TelaLogin
    }

    NavHost(
        navController = navController,
        startDestination = destinoInicial
    ) {
        composable(Rotas.TelaLogin) {
            TelaLogin(
                aoEntrarComSucesso = {
                    navController.navigate(Rotas.TelaInicial) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                aoIrParaCadastro = {
                    navController.navigate(Rotas.TelaCadastro)
                }
            )
        }

        composable(Rotas.TelaCadastro) {
            TelaCadastro(
                aoVoltar = {
                    navController.popBackStack()
                },
                aoCadastroConcluido = {
                    navController.popBackStack()
                }
            )
        }

        composable(Rotas.TelaInicial) {
            TelaInicial(
                aoAbrirDetalhes = { idFilme ->
                    navController.navigate(Rotas.detalhesComId(idFilme))
                },
                aoAbrirFavoritos = {
                    navController.navigate(Rotas.TelaFavoritos)
                },
                aoAbrirConfiguracoes = {
                    navController.navigate(Rotas.TelaConfiguracoes)
                }
            )
        }

        composable(
            route = "${Rotas.TelaDetalhes}/{idFilme}",
            arguments = listOf(
                navArgument("idFilme") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val idFilme = backStackEntry.arguments?.getInt("idFilme") ?: 0

            TelaDetalhes(
                idFilme = idFilme,
                aoVoltar = {
                    navController.popBackStack()
                }
            )
        }

        composable(Rotas.TelaFavoritos) {
            TelaFavoritos(
                aoVoltar = {
                    navController.popBackStack()
                },
                aoAbrirDetalhes = { idFilme ->
                    navController.navigate(Rotas.detalhesComId(idFilme))
                }
            )
        }

        composable(Rotas.TelaConfiguracoes) {
            TelaConfiguracoes(
                aoVoltar = {
                    navController.popBackStack()
                },
                aoSairDaConta = {
                    navController.navigate(Rotas.TelaLogin) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}