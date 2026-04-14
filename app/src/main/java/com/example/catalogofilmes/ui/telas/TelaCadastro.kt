package com.example.catalogofilmes.ui.telas

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.catalogofilmes.dados.PreferenciasApp
import com.example.catalogofilmes.modelo.Usuario
import com.example.catalogofilmes.ui.componentes.CampoSenha

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCadastro(
    aoVoltar: () -> Unit,
    aoCadastroConcluido: () -> Unit
) {
    val contexto = LocalContext.current
    val preferenciasApp = remember { PreferenciasApp(contexto) }

    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmarSenha by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cadastro") }
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nome") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("E-mail") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            CampoSenha(
                valor = senha,
                aoMudarValor = { senha = it },
                rotulo = "Senha"
            )

            Spacer(modifier = Modifier.height(12.dp))

            CampoSenha(
                valor = confirmarSenha,
                aoMudarValor = { confirmarSenha = it },
                rotulo = "Confirmar senha"
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    when {
                        nome.isBlank() || email.isBlank() || senha.isBlank() || confirmarSenha.isBlank() -> {
                            Toast.makeText(
                                contexto,
                                "Preencha todos os campos",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        senha != confirmarSenha -> {
                            Toast.makeText(
                                contexto,
                                "As senhas não conferem",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        else -> {
                            preferenciasApp.salvarUsuario(
                                Usuario(
                                    nome = nome.trim(),
                                    email = email.trim(),
                                    senha = senha
                                )
                            )

                            Toast.makeText(
                                contexto,
                                "Cadastro realizado com sucesso",
                                Toast.LENGTH_SHORT
                            ).show()

                            aoCadastroConcluido()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cadastrar")
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = aoVoltar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Voltar")
            }
        }
    }
}