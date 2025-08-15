# 🎬 CineNote

O **CineNote** é um aplicativo Android desenvolvido em **Kotlin** que permite gerenciar um catálogo pessoal de filmes e séries.  
Com ele, o usuário pode **cadastrar**, **editar**, **excluir** e **pesquisar** títulos, atribuindo uma **nota** e um **comentário** para cada um.

---

## 📱 Funcionalidades

- **Cadastro de títulos** com:
  - Nome do filme ou série
  - Nota (0 a 5 estrelas)
  - Comentário pessoal
- **Edição de títulos existentes**
- **Exclusão de títulos** diretamente na lista
- **Busca em tempo real** pelo nome do título
- **Lista ordenada** com os títulos mais recentes no topo
- **Persistência local** usando **Room Database**

---

## 🛠 Tecnologias utilizadas

- **Kotlin** – Linguagem principal do projeto
- **AndroidX** – Componentes modernos do Android
- **Room Database** – Persistência local de dados
- **RecyclerView + ListAdapter** – Exibição e atualização eficiente da lista de títulos
- **ViewModel + LiveData** – Gerenciamento de estado reativo
- **Data Binding** – Ligação direta entre layout e código
- **Material Design Components** – Interface moderna e intuitiva

---

## 📂 Estrutura do Projeto

- **MainActivity**  
  Exibe a lista de títulos cadastrados, gerencia a busca e o botão de adição.

- **CadastroActivity**  
  Tela para inserir ou editar um título.

- **Titulo**  
  Classe de entidade que representa um filme ou série no banco de dados.

- **TituloDao**  
  Interface com operações de CRUD para a entidade `Titulo`.

- **TituloRepository**  
  Camada intermediária entre o DAO e o ViewModel.

- **TituloViewModel**  
  Controla os dados e lógica de exibição, aplicando filtros de busca.

- **TituloAdapter**  
  Adapter do RecyclerView para exibir os títulos com suporte a clique e exclusão.

- **AppDatabase**  
  Configuração da base de dados usando Room.

---

## 📸 Fluxo do App

1. **Tela inicial (MainActivity)** – Lista todos os títulos cadastrados.  
2. **Botão "+"** – Abre o formulário de cadastro/edição.  
3. **CadastroActivity** – Salva o título no banco de dados (novo ou atualizado).  
4. **RecyclerView** – Atualiza automaticamente a lista via LiveData.  
5. **Botão de excluir** – Remove o título da base.  
6. **Barra de busca** – Filtra os títulos em tempo real.

---

## 🚀 Como rodar o projeto

1. **Clonar o repositório**
   ```bash
   git clone https://github.com/seu-usuario/cinenote.git

2. **Abrir no Android Studio**

Selecione "Open" e aponte para a pasta do projeto.

3. **Configurar o ambiente**

Certifique-se de ter o Android SDK 21+ instalado.

4. **Executar**

Rode no emulador ou dispositivo físico conectado.
   
