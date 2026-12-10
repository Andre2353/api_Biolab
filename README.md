# API Biolab & Copa — Spring Boot REST APIs

[![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8+-4479A1?logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-Wrapper-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)

Repositório contendo duas APIs RESTful desenvolvidas em **Java** com **Spring Boot**, **Spring Data JPA** e **MySQL**, estruturadas em camadas (`Controller → Service → Repository`), utilizando **DTOs (`record`)**, **tratamento global de exceções (`@RestControllerAdvice`)** e **testes unitários** com JUnit 5 e Mockito.

---

## Arquitetura e Boas Práticas

- **Arquitetura em Camadas**: Separação clara de responsabilidades entre `controllers`, `services`, `repositories`, `entities`, `dto` e `exception`.
- **DTOs com Java `record`**: Evita exposição direta das entidades JPA nas respostas e requisições HTTP.
- **Tratamento Global de Exceções**: Respostas padronizadas em JSON com códigos HTTP semânticos (`400 Bad Request`, `404 Not Found`).
- **Configuração Externalizada**: Credenciais e portas configuráveis via variáveis de ambiente (sem senhas hardcoded no código).
- **Testes Unitários**: Cobertura da lógica de negócio nos serviços com JUnit 5 e Mockito.

---

## Estrutura do Projeto

```text
api_Biolab/
├── biolab/                         # API de Usuários (porta padrão: 8080)
│   └── src/
│       ├── main/java/com/example/biolab/
│       │   ├── controller/         # UsuarioController (/api/usuarios)
│       │   ├── dto/                # UsuarioRequestDTO, UsuarioResponseDTO
│       │   ├── entities/           # Usuario
│       │   ├── exception/          # ResourceNotFoundException, GlobalExceptionHandler
│       │   ├── repositories/       # UsuarioRepository
│       │   └── services/           # UsuarioService
│       └── test/java/com/example/biolab/services/
│           └── UsuarioServiceTest.java
├── copa/                           # API de Seleções (porta padrão: 8081)
│   └── src/
│       ├── main/java/com/biolab/copa/
│       │   ├── controllers/        # SelecaoController (/api/selecoes)
│       │   ├── dto/                # SelecaoRequestDTO, SelecaoResponseDTO
│       │   ├── entities/           # Selecao
│       │   ├── exception/          # ResourceNotFoundException, GlobalExceptionHandler
│       │   ├── repositories/       # SelecaoRepository
│       │   └── services/           # SelecaoService
│       └── test/java/com/biolab/copa/services/
│           └── SelecaoServiceTest.java
├── .env.example                    # Modelo de variáveis de ambiente
├── .gitignore
└── README.md
```

---

## Pré-requisitos

- **JDK 25** (ou compatível configurado no `pom.xml`)
- **MySQL 8+** em execução localmente
- **Maven Wrapper** (`./mvnw` ou `mvnw.cmd` já incluído em cada módulo)

---

## Configuração

1. Copie o arquivo `.env.example` e defina suas variáveis de ambiente:

```bash
export DB_USERNAME=root
export DB_PASSWORD=sua_senha
```

> Os bancos `biolab` e `copa` são criados automaticamente caso não existam (`createDatabaseIfNotExist=true`).

2. Execute a API desejada:

**API Biolab (porta 8080):**
```bash
cd biolab
./mvnw spring-boot:run
```

**API Copa (porta 8081):**
```bash
cd copa
./mvnw spring-boot:run
```

3. Execute os testes unitários:

```bash
cd biolab && ./mvnw test
cd copa && ./mvnw test
```

---

## Endpoints

### 1. API Biolab — Usuários (`http://localhost:8080/api/usuarios`)

| Método | Endpoint | Descrição | Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/usuarios` | Lista todos os usuários | `200 OK` |
| `GET` | `/api/usuarios/{id}` | Busca um usuário por ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/usuarios` | Cria um novo usuário | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/usuarios/{id}` | Atualiza um usuário existente | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/usuarios/{id}` | Remove um usuário | `204 No Content` / `404 Not Found` |

**Exemplo de criação (`POST /api/usuarios`):**
```json
{
  "nome": "Ana Silva",
  "email": "ana.silva@biolab.com"
}
```

---

### 2. API Copa — Seleções (`http://localhost:8081/api/selecoes`)

| Método | Endpoint | Descrição | Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/selecoes` | Lista todas as seleções | `200 OK` |
| `GET` | `/api/selecoes/{id}` | Busca uma seleção por ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/selecoes` | Cadastra uma nova seleção | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/selecoes/{id}` | Atualiza uma seleção existente | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/selecoes/{id}` | Remove uma seleção | `204 No Content` / `404 Not Found` |

**Exemplo de criação (`POST /api/selecoes`):**
```json
{
  "nome": "Brasil",
  "uniforme": "Amarelo e Verde",
  "mascote": "Canarinho"
}
```
