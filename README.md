# 📦 Inventory Management API

API REST desenvolvida com Spring Boot para gerenciamento de ativos de TI.

Projeto criado com foco em aprendizado de desenvolvimento Backend utilizando Java, Spring Boot, JPA, PostgreSQL e boas práticas de desenvolvimento.

---

## 🚀 Tecnologias Utilizadas

- Java 21+
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Maven
- Hibernate
- Swagger / OpenAPI
- Git
- GitHub

---

## 📋 Funcionalidades

### CRUD Completo de Ativos

- Criar ativo
- Listar ativos
- Buscar ativo por ID
- Atualizar ativo
- Excluir ativo

### Filtros

- Buscar por nome
- Buscar por categoria
- Buscar por status

### Paginação

- Listagem paginada de ativos

### Tratamento de Exceções

- Validação de campos obrigatórios
- Recurso não encontrado (404)
- Erros de validação (400)
- Erros internos do servidor (500)

---

## 🗄️ Estrutura da Entidade

```json
{
  "id": 1,
  "nome": "Notebook Dell Latitude",
  "categoria": "Notebook",
  "patrimonio": "PAT-001",
  "status": "DISPONIVEL",
  "localizacao": "TI",
  "responsavel": "Carlos Pereira"
}
```

---

## 📡 Endpoints

### Criar Ativo

```http
POST /ativos
```

### Listar Todos

```http
GET /ativos
```

### Buscar por ID

```http
GET /ativos/{id}
```

### Atualizar

```http
PUT /ativos/{id}
```

### Excluir

```http
DELETE /ativos/{id}
```

---

## 🔎 Filtros

### Buscar por Nome

```http
GET /ativos/busca?nome=Notebook
```

### Buscar por Categoria

```http
GET /ativos/categoria?categoria=Notebook
```

### Buscar por Status

```http
GET /ativos/status?status=DISPONIVEL
```

---

## 📄 Paginação

```http
GET /ativos/paginado?page=0&size=5
```

Exemplo:

```http
GET /ativos/paginado?page=0&size=2
```

---

## ⚙️ Como Executar o Projeto

### Clonar o Repositório

```bash
git clone https://github.com/carloska24/inventory-management-api.git
```

### Entrar na Pasta

```bash
cd inventory-management-api
```

### Configurar PostgreSQL

Criar banco:

```sql
CREATE DATABASE inventory;
```

Configurar o arquivo:

```properties
application.properties
```

com os dados do PostgreSQL local.

### Executar

```bash
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

---

## 📚 Documentação Swagger

Após iniciar a aplicação:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido como parte da minha transição de carreira para Desenvolvimento Backend, aplicando conceitos de:

- APIs REST
- Spring Boot
- Persistência de Dados
- PostgreSQL
- Tratamento de Exceções
- Boas Práticas de Backend
- Git e GitHub

---

## 👨‍💻 Autor

Carlos Pereira

LinkedIn:
https://www.linkedin.com/

GitHub:
https://github.com/carloska24
