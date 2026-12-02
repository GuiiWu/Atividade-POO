# API de Livros

Atividade N3 I de Programação Orientada a Objetos (ADS - UNIFASIPE).

API REST feita com Spring Boot e Spring Data JPA que faz o CRUD da tabela `livros` em um banco MySQL.

O documento de entrega está em [docs/Atividade N3 I - Guilherme Bastian.pdf](docs/Atividade%20N3%20I%20-%20Guilherme%20Bastian.pdf).

## Tecnologias

- Java 17 ou superior
- Spring Boot 4 (Web MVC, Data JPA, Validation)
- MySQL 8 (banco padrão)
- SQLite (opcional, para rodar sem servidor de banco)
- Maven

## Estrutura

```
src/main/java/br/com/biblioteca/apilivros
├── controller/LivroController.java     rotas /livros
├── exception/LivroNaoEncontradoException.java
├── exception/TratadorDeErros.java      respostas 400 e 404
├── model/Livro.java                    entidade da tabela livros
├── repository/LivroRepository.java     JpaRepository
└── service/LivroService.java           regras do CRUD
```

O script da tabela está em `banco/livros.sql`.

## Como rodar no IntelliJ sem MySQL (SQLite)

1. File > Open e escolher a pasta do projeto. Esperar o Maven baixar as dependências.
2. No seletor de execução, no topo da tela, escolher **API (SQLite)** e clicar em Run.
3. Quando aparecer `Started ApiLivrosApplication` no console, a API está em `http://localhost:8080/livros`.

O perfil `sqlite` cria o arquivo `biblioteca.db` na pasta do projeto e a tabela `livros` automaticamente.

Se a opção **API (SQLite)** não aparecer, abrir `ApiLivrosApplication.java`, clicar em Run uma vez, depois em Run > Edit Configurations colocar `--spring.profiles.active=sqlite` em Program arguments e rodar de novo.

## Como rodar com MySQL

1. Subir o MySQL (o `docker-compose.yml` já cria o banco `biblioteca` e a tabela):

```
docker compose up -d
```

Se preferir usar um MySQL instalado, crie o banco `biblioteca`, rode o `banco/livros.sql` e ajuste usuário e senha no `application.properties`.

2. Rodar a API (no IntelliJ, opção **API (MySQL)**, ou pelo terminal):

```
mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

3. Rodar os testes:

```
mvnw test
```

## Rotas

| Método | Rota | Descrição | Retorno |
|---|---|---|---|
| POST | /livros | Salva um novo livro | 201 |
| GET | /livros | Lista todos os livros | 200 |
| GET | /livros/{id} | Busca um livro pelo id | 200 ou 404 |
| PUT | /livros/{id} | Atualiza um livro | 200, 400 ou 404 |
| DELETE | /livros/{id} | Exclui um livro | 204 ou 404 |

Corpo do POST e do PUT:

```json
{
  "titulo": "Nome do Livro",
  "autor": "Autor do Livro",
  "codigoIsbn": "123456",
  "preco": 54.99,
  "anoPublicacao": "2025-01-01"
}
```

Se faltar algum campo, o preço for negativo ou a data vier em outro formato, a API responde 400 dizendo o que está errado.
