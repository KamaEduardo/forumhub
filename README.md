# FórumHub API

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)
![JWT](https://img.shields.io/badge/Auth-JWT-black)
![Status](https://img.shields.io/badge/status-concluido-brightgreen)

API REST desenvolvida em **Java com Spring Boot** para gerenciamento de tópicos de um fórum.
O projeto foi desenvolvido como parte do **Challenge Back-End da Alura**, com foco na construção de uma API segura utilizando autenticação JWT e persistência em banco de dados relacional.

---

## Demonstração

![Demonstração da API](assets/forumhub-demonstraçao.gif)

---

## Sobre o projeto

O **FórumHub** simula o funcionamento do backend de um fórum de perguntas e respostas.
A API permite que usuários autenticados criem, atualizem e removam tópicos, enquanto qualquer utilizador pode visualizar os tópicos existentes.

O objetivo do projeto é aplicar boas práticas no desenvolvimento de APIs REST com:

* Spring Boot
* Spring Security
* JWT
* JPA/Hibernate
* Flyway
* MySQL

---

## Tecnologias utilizadas

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* JWT (Auth0 Java JWT)
* Flyway Migration
* MySQL
* Lombok
* Maven

---

## Funcionalidades da API

A API implementa um CRUD completo de tópicos.

### Criar tópico

```
POST /topicos
```

Requer autenticação JWT.

Exemplo de requisição:

```json
{
  "titulo": "Erro no Spring",
  "mensagem": "Não consigo conectar ao banco",
  "autor": "Carlos",
  "curso": "Spring Boot"
}
```

---

### Listar tópicos

```
GET /topicos
```

Endpoint público.

Retorna todos os tópicos cadastrados.

---

### Detalhar tópico

```
GET /topicos/detalhar/{id}
```

Retorna os dados de um tópico específico.

---

### Atualizar tópico

```
PUT /topicos/{id}
```

Requer autenticação JWT.

---

### Deletar tópico

```
DELETE /topicos/{id}
```

Requer autenticação JWT.

---

## Autenticação

A API utiliza **JWT (JSON Web Token)** para autenticação.

### Gerar token

```
POST /login
```

Exemplo de requisição:

```json
{
  "login": "admin@gmail.com",
  "senha": "123"
}
```

Resposta:

```
TOKEN_JWT
```

---

### Utilizando o token

Para acessar endpoints protegidos, envie o token no header:

```
Authorization: Bearer SEU_TOKEN
```

---

## Configuração do banco de dados

Crie o banco no MySQL:

```sql
CREATE DATABASE forum_hub;
```

Configure o arquivo:

```
src/main/resources/application.properties
```

Exemplo:

```
spring.datasource.url=jdbc:mysql://localhost:3306/forum_hub
spring.datasource.username=root
spring.datasource.password=sua_senha
```

As tabelas são criadas automaticamente através do **Flyway Migration**.

---

## Executando o projeto

Clone o repositório:

```
git clone https://github.com/seu-usuario/forumhub.git
```

Entre na pasta do projeto:

```
cd forumhub
```

Execute a aplicação:

```
mvn spring-boot:run
```

A API estará disponível em:

```
http://localhost:8080
```

---

## Testando a API

A API pode ser testada utilizando ferramentas como:

* Thunder Client
* Postman
* Insomnia

---

## Estrutura do projeto

```
src/main/java/com/forumhub

config
controller
dto
model
repository
security
service
```

---

## Autor

Projeto desenvolvido por **Kama Eduardo** como parte do Challenge Back-End da Alura Oracle Next Education.
