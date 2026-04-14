package com.example.catalogofilmes.ui.telas

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.catalogofilmes.dados.PreferenciasApp
import com.example.catalogofilmes.ui.componentes.CampoSenha

@Composable
fun TelaLogin(
    aoEntrarComSucesso: () -> Unit,
    aoIrParaCadastro: () -> Unit
) {
    val contexto = LocalContext.current
    val preferenciasApp = remember { PreferenciasApp(contexto) }

    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    Scaffold { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Login",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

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

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    val loginValido = preferenciasApp.validarLogin(
                        email = email.trim(),
                        senha = senha
                    )

                    if (loginValido) {
                        preferenciasApp.salvarSessaoLogada(true)
                        Toast.makeText(contexto, "Login realizado com sucesso", Toast.LENGTH_SHORT).show()
                        aoEntrarComSucesso()
                    } else {
                        Toast.makeText(
                            contexto,
                            "E-mail ou senha inválidos",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Entrar")
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = aoIrParaCadastro,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Criar conta")
            }
        }
    }
}