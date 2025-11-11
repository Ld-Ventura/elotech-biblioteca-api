# API de Gestão de Biblioteca e Recomendação de Livros

API RESTful desenvolvida em Java com Spring Boot para gerenciar uma biblioteca, incluindo cadastro de livros, usuários, empréstimos e integração com a API do Google Books.

## 📜 Sobre o Projeto

O objetivo desta API é fornecer um back-end robusto para uma aplicação de gestão de biblioteca. Ela gerencia as entidades principais (Usuários, Livros, Categorias, Empréstimos) e suas interações.

## ✨ Funcionalidades Principais

- **CRUD de Usuários**: Gerenciamento completo de usuários com filtros e paginação.
- **CRUD de Livros**: Gerenciamento completo de livros com filtros avançados e paginação.
- **CRUD de Categorias**: Gerenciamento de categorias de livros.
- **Sistema de Empréstimos**: Lógica para registrar empréstimos e devoluções, respeitando a disponibilidade dos livros.
- **Integração com Google Books**: Endpoint para buscar livros na API do Google e facilitar o cadastro.

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3+**
- **Spring Data JPA** (para persistência de dados)
- **H2 Database**  como banco de dados
- **Maven** como gerenciador de dependências
- **Lombok** para redução de boilerplate
- **SpringDoc OpenAPI** para documentação automática da API via Swagger

## ⚙️ Configuração do Ambiente

Antes de começar, certifique-se de ter o Java (JDK 17 ou superior) e o Maven (ou Gradle) instalados.

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/Ld-Ventura/elotech-biblioteca-api.git
    cd elotech-biblioteca-api
    ```
2. **Instale as dependências:**
    ```bash
    mvn clean install (necessario para as QClass do QueryDSL)
    ```

## ▶️ Executando a Aplicação

Para iniciar o servidor da API, execute o seguinte comando na raiz do projeto:

```bash
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

## 📚 Documentação da API (Swagger )

Após iniciar a aplicação, a documentação completa dos endpoints, gerada pelo Swagger, pode ser acessada em:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html )

## 🔑 Endpoints Principais

- `GET /auth/me`: Retorna os dados do usuário logado.
- `/api/usuario/**`: Endpoints para o CRUD de Usuários.
- `/api/livro/**`: Endpoints para o CRUD de Livros.
- `/api/emprestimo/**`: Endpoints para o CRUD de Empréstimos.
- `/api/categoria/**`: Endpoints para o CRUD de Categorias.
- `GET /api/google-books/buscar`: Busca livros na API do Google.

---
*Desenvolvido por Lucas Ventura*
