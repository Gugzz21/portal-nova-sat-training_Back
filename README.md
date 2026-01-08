---

````
# Projeto Backend – API (Spring Boot)

Este projeto é uma API backend desenvolvida em **Java + Spring Boot**, seguindo boas práticas de organização, separação de responsabilidades e foco em aprendizado para os estagiários.

---

## 🧰 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven (via Maven Wrapper)
- PostgreSQL
- Lombok
- Swagger / OpenAPI
- JUnit 5 / Mockito

---

## 📋 Requisitos para rodar o projeto

Antes de começar, certifique-se de ter instalado:

- **Java 17 ou superior**
- **Git**
- **VS Code**, IntelliJ ou Eclipse (livre escolha)

> ⚠️ Importante:  
> O projeto **não funciona com Java 8**.

---

## 🚀 Como rodar o projeto

### 1️⃣ Clonar o repositório
```bash
git clone <url-do-repositorio>
cd projeto-backend
```

### 2️⃣ Rodar a aplicação

#### Windows (PowerShell)

```powershell
.\mvnw spring-boot:run
```

#### Linux / macOS

```bash
./mvnw spring-boot:run
```

> O Maven Wrapper (`mvnw`) já baixa tudo automaticamente.
> **Não é necessário instalar Maven manualmente.**

---

### 3️⃣ Acessar a aplicação

* API:

  ```
  http://localhost:8080
  ```

* Swagger (documentação da API):

  ```
  http://localhost:8080/swagger-ui.html
  ```

---

## 🧱 Estrutura do Projeto

```txt
src/main/java/com/suaempresa/projeto
│
├── config        → Configurações globais (Security, Swagger, etc)
├── controller    → Camada de entrada da API (HTTP)
├── service       → Regras de negócio
├── repository    → Acesso ao banco de dados
├── dto           → Contratos de entrada e saída da API
├── entity        → Entidades do banco de dados
├── mapper        → Conversão entre Entity e DTO
├── exception     → Exceções e tratamento global de erros
└── ProjetoApplication.java → Classe principal
```

---

## 🔄 Fluxo da Aplicação

```
Controller → Service → Repository → Banco
        ↓
       DTO
```

---

## 📌 Regras de Ouro do Projeto (OBRIGATÓRIO)

Essas regras devem ser seguidas em **todas as implementações**:

* ❌ Controller **NÃO** acessa Repository
* ❌ Controller **NÃO** contém regra de negócio
* ❌ Entity **NUNCA** é retornada diretamente na API
* ✅ Sempre usar DTO para requests e responses
* ✅ Toda regra de negócio fica no Service
* ✅ Conversão Entity ↔ DTO é responsabilidade do Mapper
* ✅ Tratamento de erros deve usar Exceptions customizadas

---

## 🧠 Boas Práticas de Código

* Métodos pequenos e objetivos
* Nomes claros (evite abreviações confusas)
* Uma responsabilidade por classe
* Commits pequenos e descritivos
* Código deve ser legível antes de ser “inteligente”

---

## 🧪 Testes (quando aplicável)

* Testes de regra de negócio ficam em `service`
* Use **JUnit 5** e **Mockito**
* Priorize testar Services antes de Controllers

---

## 🌱 Evolução do Projeto

Com o crescimento do sistema, a estrutura poderá evoluir para organização por **domínio** (ex: `usuario`, `pedido`, etc).

Essa mudança será comunicada previamente.

---

## ❓ Dúvidas

Se tiver dúvidas:

* Leia este README novamente
* Verifique exemplos existentes no projeto
* Pergunte antes de assumir algo

---

## ✅ Checklist antes de abrir um PR

* [ ] Código segue a estrutura do projeto
* [ ] Controller sem regra de negócio
* [ ] DTOs utilizados corretamente
* [ ] Código compila
* [ ] Commit claro e objetivo

---

Bom desenvolvimento 🚀

```

---