package com.example.catalogofilmes.ui.telas

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.catalogofilmes.dados.PreferenciasApp
import com.example.catalogofilmes.dados.RepositorioFilmes
import com.example.catalogofilmes.modelo.Filme
import com.example.catalogofilmes.ui.componentes.CardFilme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaInicial(
    aoAbrirDetalhes: (Int) -> Unit,
    aoAbrirFavoritos: () -> Unit,
    aoAbrirConfiguracoes: () -> Unit
) {
    val contexto = LocalContext.current
    val preferenciasApp = remember { PreferenciasApp(contexto) }
    val repositorioFilmes = remember { RepositorioFilmes() }
    val escopoCoroutine = rememberCoroutineScope()

    var textoBusca by remember { mutableStateOf("") }
    var listaFilmes by remember { mutableStateOf<List<Filme>>(emptyList()) }
    var carregando by remember { mutableStateOf(true) }
    var mensagemErro by remember { mutableStateOf("") }

    val usuario = preferenciasApp.obterUsuario()

    fun carregarPopulares() {
        escopoCoroutine.launch {
            carregando = true
            mensagemErro = ""

            try {
                listaFilmes = repositorioFilmes.listarPopulares()
            } catch (erro: Exception) {
                mensagemErro = "Erro ao carregar filmes. Verifique internet e API KEY."
            } finally {
                carregando = false
            }
        }
    }

    fun buscarFilmes() {
        escopoCoroutine.launch {
            carregando = true
            mensagemErro = ""

            try {
                listaFilmes = repositorioFilmes.buscarFilmes(textoBusca.trim())
            } catch (erro: Exception) {
                mensagemErro = "Erro ao buscar filmes. Verifique internet e API KEY."
            } finally {
                carregando = false
            }
        }
    }

    LaunchedEffect(Unit) {
        carregarPopulares()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Catálogo de Filmes")
                },
                actions = {
                    IconButton(onClick = aoAbrirFavoritos) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favoritos"
                        )
                    }

                    IconButton(onClick = aoAbrirConfiguracoes) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Configurações"
                        )
                    }
                }
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Olá, ${usuario?.nome ?: "usuário"}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = textoBusca,
                    onValueChange = { textoBusca = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Buscar filme") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        buscarFilmes()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar"
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (carregando) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            } else if (mensagemErro.isNotBlank()) {
                Text(
                    text = mensagemErro,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 16.dp)
                )
            } else if (listaFilmes.isEmpty()) {
                Text(
                    text = "Nenhum filme encontrado.",
                    modifier = Modifier.padding(top = 16.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(listaFilmes, key = { it.id }) { filme ->
                        CardFilme(
                            filme = filme,
                            aoClicar = {
                                aoAbrirDetalhes(filme.id)
                            }
                        )
                    }
                }
            }
        }
    }
}