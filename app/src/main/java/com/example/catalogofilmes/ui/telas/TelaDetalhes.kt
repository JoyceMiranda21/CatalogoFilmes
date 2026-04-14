package com.example.catalogofilmes.ui.telas

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.catalogofilmes.dados.PreferenciasApp
import com.example.catalogofilmes.dados.RepositorioFilmes
import com.example.catalogofilmes.modelo.Filme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaDetalhes(
    idFilme: Int,
    aoVoltar: () -> Unit
) {
    val contexto = LocalContext.current
    val preferenciasApp = remember { PreferenciasApp(contexto) }
    val repositorioFilmes = remember { RepositorioFilmes() }
    val escopoCoroutine = rememberCoroutineScope()

    var filme by remember {
        mutableStateOf(preferenciasApp.obterFavoritos().find { it.id == idFilme })
    }

    var carregando by remember { mutableStateOf(filme == null) }
    var mensagemErro by remember { mutableStateOf("") }
    var ehFavorito by remember { mutableStateOf(preferenciasApp.ehFavorito(idFilme)) }

    LaunchedEffect(idFilme) {
        if (filme == null) {
            escopoCoroutine.launch {
                carregando = true
                mensagemErro = ""

                try {
                    filme = repositorioFilmes.buscarDetalhesFilme(idFilme)
                } catch (erro: Exception) {
                    mensagemErro = "Não foi possível carregar os detalhes do filme."
                } finally {
                    carregando = false
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes") },
                navigationIcon = {
                    IconButton(onClick = aoVoltar) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { paddingInterno ->
        when {
            carregando -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingInterno),
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }

            mensagemErro.isNotBlank() -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingInterno)
                        .padding(24.dp)
                ) {
                    Text(
                        text = mensagemErro,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            filme != null -> {
                val filmeAtual = filme!!

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingInterno)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    AsyncImage(
                        model = filmeAtual.urlPoster(),
                        contentDescription = filmeAtual.titulo,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(420.dp)
                            .background(Color.LightGray),
                        contentScale = ContentScale.Crop,
                        placeholder = ColorPainter(Color(0xFFD9D9D9)),
                        error = ColorPainter(Color(0xFFBDBDBD)),
                        fallback = ColorPainter(Color(0xFFBDBDBD))
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = filmeAtual.titulo,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Nota: %.1f".format(filmeAtual.nota),
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Data de lançamento: ${filmeAtual.dataLancamento}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Sinopse",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = filmeAtual.sinopse,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            val agoraEhFavorito = preferenciasApp.adicionarOuRemoverFavorito(filmeAtual)
                            ehFavorito = agoraEhFavorito

                            Toast.makeText(
                                contexto,
                                if (agoraEhFavorito) {
                                    "Adicionado aos favoritos"
                                } else {
                                    "Removido dos favoritos"
                                },
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = if (ehFavorito) {
                                Icons.Default.Favorite
                            } else {
                                Icons.Default.FavoriteBorder
                            },
                            contentDescription = "Favoritar"
                        )

                        Spacer(modifier = Modifier.height(0.dp))

                        Text(
                            text = if (ehFavorito) {
                                " Remover dos favoritos"
                            } else {
                                " Adicionar aos favoritos"
                            }
                        )
                    }
                }
            }
        }
    }
}