# Cardapio Digital

Este projeto é uma API RESTful para um cardápio digital, desenvolvida com Spring Boot e Java. A aplicação permite listar e cadastrar itens de comida.

## 🚀 Tecnologias Utilizadas

*   **Java 25**: Linguagem de programação.
*   **Spring Boot 3.5.9**: Framework para desenvolvimento da aplicação.
*   **Maven**: Gerenciador de dependências e build.
*   **PostgreSQL**: Banco de dados relacional.
*   **Docker & Docker Compose**: Para containerização do banco de dados.
*   **Lombok**: Biblioteca para reduzir código boilerplate.

## 📋 Pré-requisitos

Para executar este projeto, você precisará ter instalado em sua máquina:

*   [Java JDK 25](https://jdk.java.net/)
*   [Maven](https://maven.apache.org/)
*   [Docker](https://www.docker.com/) e [Docker Compose](https://docs.docker.com/compose/)

## 🔧 Configuração e Execução

### 1. Banco de Dados

O projeto utiliza um arquivo `docker-compose.yml` para subir uma instância do PostgreSQL. Para iniciar o banco de dados, execute o seguinte comando na pasta `Docker`:

```bash
cd Docker
docker-compose up -d
```

Isso iniciará um container PostgreSQL na porta `5432` com as seguintes credenciais (configuradas em `docker-compose.yml` e `application.properties`):
*   **Database**: `food`
*   **User**: `dduartess`
*   **Password**: `123456789`

### 2. Executando a Aplicação

Após subir o banco de dados, volte para a raiz do projeto e execute a aplicação usando o Maven:

```bash
./mvnw spring-boot:run
```

A aplicação estará rodando em `http://localhost:8080`.

## 🔌 Endpoints da API

A API possui os seguintes endpoints principais no controller `FoodController`:

### Listar Comidas
*   **URL**: `/food`
*   **Método**: `GET`
*   **Descrição**: Retorna uma lista de todas as comidas cadastradas.
*   **Resposta**: Array de objetos JSON contendo `id`, `title`, `image` e `price`.

### Cadastrar Comida
*   **URL**: `/food`
*   **Método**: `POST`
*   **Descrição**: Cadastra um novo item no cardápio.
*   **Corpo da Requisição (JSON)**:
    ```json
    {
      "title": "Nome da Comida",
      "image": "URL da Imagem",
      "price": 100
    }
    ```

## 📂 Estrutura do Projeto

O projeto segue a estrutura padrão do Spring Boot:

*   `src/main/java/com/dduartess/Cardapio`: Código fonte Java.
    *   `controller`: Controladores REST (ex: `FoodController`).
    *   `entities`: Entidades JPA e DTOs (ex: `Food`, `FoodRequestDTO`, `FoodResponseDTO`).
    *   `repositories`: Interfaces de repositório JPA (ex: `FoodRepository`).
*   `src/main/resources`: Arquivos de configuração (`application.properties`).
*   `Docker`: Arquivos de configuração do Docker (`docker-compose.yml`).

## 🔜 Próximos Passos

*   **Desenvolvimento Front-end**: Construir uma interface utilizando **React** para consumir a API.
*   **Integração**: Conectar o front-end aos endpoints de listagem e cadastro de comidas para permitir a interação completa do usuário.

## 👤 Autor

Desenvolvido por [dduartess].
