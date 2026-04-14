# 🎬 Catálogo de Filmes

Aplicativo Android desenvolvido como projeto acadêmico com o objetivo de praticar conceitos de desenvolvimento mobile utilizando Kotlin e Jetpack Compose.

---

## 📱 Sobre o projeto

O **Catálogo de Filmes** é um aplicativo que permite ao usuário:

- Criar conta (cadastro)
- Fazer login
- Pesquisar filmes
- Visualizar informações e imagens dos filmes
- Favoritar filmes
- Acessar configurações básicas do app

Os dados dos filmes são obtidos através de uma API externa (TMDB).

---

## 🚀 Funcionalidades

✔ Tela de Login funcional  
✔ Tela de Cadastro funcional  
✔ Busca de filmes com botão (não automática)  
✔ Listagem de filmes com imagem e detalhes  
✔ Sistema de favoritos  
✔ Tela de configurações  
✔ Armazenamento local de dados do usuário  

---

## 🛠 Tecnologias utilizadas

- Kotlin
- Jetpack Compose
- Retrofit (requisições HTTP)
- Gson (conversão de JSON)
- API do TMDB
- SharedPreferences (armazenamento local)

---

## 🧠 Conceitos aplicados

Durante o desenvolvimento, foram utilizados conceitos importantes como:

- Navegação entre telas
- Consumo de API REST
- Gerenciamento de estado (State)
- Recompose no Jetpack Compose
- Armazenamento local simples
- Separação de responsabilidades no código

---

## 📂 Estrutura do projeto

O projeto foi organizado em pacotes para facilitar a manutenção:

- `telas/` → telas do app (login, cadastro, home, etc)
- `componentes/` → componentes reutilizáveis (cards, botões)
- `api/` → comunicação com a API
- `model/` → classes de dados
- `repositorio/` → lógica de acesso aos dados

---

## 🔑 API utilizada

Este projeto utiliza a API do TMDB.

Para rodar o projeto, você precisa criar uma chave em:
👉 https://www.themoviedb.org/

Depois adicionar no projeto.

---

## ▶️ Como executar o projeto

1. Clone o repositório:

```bash
git clone https://github.com/SEU-USUARIO/CatalogoFilmes.git
