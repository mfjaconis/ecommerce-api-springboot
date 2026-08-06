# Ecommerce API — Spring Boot

API REST de **estudo** para um e-commerce backend: CRUD de clientes, departamentos, produtos e pedidos, com arquitetura em camadas, JPA e MySQL.

> Não é uma plataforma de e-commerce completa. O foco é praticar Spring Boot, modelagem relacional e boas práticas de API REST.

**Autor:** [Matheus Jaconis](https://www.linkedin.com/in/matheus-jaconis) · [GitHub](https://github.com/mfjaconis)

---

## Stack

| Tecnologia | Uso |
|---|---|
| Java 17 | Linguagem |
| Spring Boot 4 | Framework web e DI |
| Spring Data JPA / Hibernate | Persistência |
| MySQL | Banco relacional |
| Maven Wrapper (`mvnw`) | Build e execução |
| spring-security-crypto | Hash BCrypt de senhas |

---

## Arquitetura

Camadas clássicas de uma API Spring:

```text
Controller  →  Service (interface + impl)  →  DAO (Spring Data JPA)  →  MySQL
     ↑                    ↑
  HTTP/JSON         regras e validações
```

| Camada | Pacote | Responsabilidade |
|---|---|---|
| Controller | `controller` | Endpoints REST |
| Service | `service` | Regras de negócio e validação (ex.: 400/404) |
| DAO | `dao` | Acesso a dados (`JpaRepository`) |
| Model | `model` | Entidades JPA (`Customer`, `Department`, `Product`, `Orders`, `OrderedItem`) |

**Relacionamentos:** `Product` → `Department` · `Orders` → `Customer` · `OrderedItem` → `Orders` + `Product`

---

## Pré-requisitos

- JDK 17+
- MySQL 8+ em execução
- Banco criado (ex.: `ecommerce`) com tabelas alinhadas às entidades JPA

Credenciais **não** ficam versionadas: `application.properties` está no `.gitignore`. Use o exemplo:

```text
application-example.properties
```

---

## Como rodar

### 1. Configurar variáveis de ambiente

**PowerShell (Windows):**

```powershell
$env:DB_USER = "seu_usuario"
$env:DB_PASSWORD = "sua_senha"
$env:DB_URL = "jdbc:mysql://localhost:3306/ecommerce"
```

**Linux / macOS:**

```bash
export DB_USER=seu_usuario
export DB_PASSWORD=sua_senha
export DB_URL=jdbc:mysql://localhost:3306/ecommerce
```

### 2. (Opcional) Copiar o exemplo de properties

```powershell
Copy-Item application-example.properties src\main\resources\application.properties
```

O arquivo de exemplo já referencia `${DB_USER}`, `${DB_PASSWORD}` e `${DB_URL}`.

### 3. Subir a aplicação

Na raiz do projeto (`ecommerce/`):

```powershell
.\mvnw.cmd spring-boot:run
```

API em: `http://localhost:8080`

---

## Endpoints principais

Base URL: `http://localhost:8080`

### Clientes — `/customer`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/customer` | Lista clientes |
| `GET` | `/customer/{id}` | Busca por UUID |
| `POST` | `/customer` | Cria cliente (senha em texto no body → gravada com BCrypt) |
| `PUT` | `/customer/{id}` | Atualiza cliente (senha opcional; se enviada, é re-hasheada) |
| `DELETE` | `/customer/{id}` | Remove cliente |

> A senha é **write-only**: aceita no `POST`/`PUT`, mas **não aparece** nas respostas `GET`.

#### Exemplo — criar cliente

```http
POST /customer
Content-Type: application/json

{
  "name": "Ana Silva",
  "email": "ana@email.com",
  "password": "senhaSegura123",
  "document": "12345678900"
}
```

Resposta (sem `password`):

```json
{
  "id": "…",
  "name": "Ana Silva",
  "email": "ana@email.com",
  "document": "12345678900"
}
```

> Se a coluna `customer.password` no MySQL ainda for `VARCHAR(20)`, altere para `VARCHAR(60)` — o hash BCrypt precisa desse tamanho.

### Departamentos — `/departamentos`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/departamentos` | Lista departamentos |
| `GET` | `/departamentos/{id}` | Busca por id |
| `POST` | `/departamentos` | Cria departamento |
| `PUT` | `/departamentos/{id}` | Atualiza departamento |
| `DELETE` | `/departamentos/{id}` | Remove departamento |

### Produtos — `/produtos`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/produtos` | Lista produtos |
| `GET` | `/produtos/{id}` | Busca por id |
| `POST` | `/produtos` | Cria produto (exige `department.id`) |
| `PUT` | `/produtos/{id}` | Atualiza produto |
| `DELETE` | `/produtos/{id}` | Remove produto |

### Pedidos — `/pedidos`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/pedidos` | Lista pedidos (com itens) |
| `GET` | `/pedidos/{id}` | Busca por id |
| `POST` | `/pedidos` | Cria pedido **com itens** (calcula totais e baixa estoque) |
| `PUT` | `/pedidos/{id}` | Atualiza status / data / desconto (recalcula `netValue`) |
| `DELETE` | `/pedidos/{id}` | Remove pedido e **devolve** o estoque dos itens |

#### Regras ao criar pedido

1. Cliente (`customer.id`) deve existir  
2. Lista `items` obrigatória (ao menos 1 item)  
3. Cada item: `product.id` + `amount` > 0  
4. Produto deve existir e ter estoque suficiente  
5. `unitPrice` / `finalPrice` vêm do preço do produto (`price * amount`)  
6. `grossValue` = soma dos itens · `netValue` = gross − discount  
7. Estoque do produto é decrementado na mesma transação  

#### Exemplo — criar produto

```http
POST /produtos
Content-Type: application/json

{
  "name": "Teclado mecânico",
  "description": "Switch blue",
  "price": 349.90,
  "stock": 20,
  "photoLink": "https://exemplo.com/teclado.jpg",
  "department": { "id": 1 }
}
```

#### Exemplo — criar pedido com itens

```http
POST /pedidos
Content-Type: application/json

{
  "status": "NOVO",
  "discount": 50.0,
  "customer": { "id": "uuid-do-cliente" },
  "items": [
    { "product": { "id": 1 }, "amount": 2 },
    { "product": { "id": 3 }, "amount": 1 }
  ]
}
```

A API calcula `unitPrice`, `finalPrice`, `grossValue` e `netValue`. Não envie esses campos no create — eles são definidos pelo serviço.

> Garanta que a tabela `ordered_item` exista no MySQL (veja o script SQL do projeto). Se a coluna de estoque ainda se chamar `stoque`, renomeie para `stock`.

---

## O que este projeto cobre hoje

- CRUD de cliente, departamento, produto e pedido
- Itens de pedido (`OrderedItem`) com cálculo de totais
- Validação de estoque e baixa/devolução ao criar/excluir pedido
- Validação básica nos services (`400` / `404`)
- Relacionamentos JPA
- Credenciais via variáveis de ambiente
- Senha com hash **BCrypt** e **nunca retornada** no JSON (`WRITE_ONLY`)

## O que ainda não tem (próximos passos)

- [ ] Entidade `Address` (endereço do cliente)
- [ ] DTOs, Bean Validation e `@ControllerAdvice`
- [ ] Rotas padronizadas (tudo EN ou tudo PT)
- [ ] Autenticação JWT / Spring Security (login)
- [ ] Testes de service e controller (além de `contextLoads`)
- [ ] Migrações (Flyway/Liquibase) e alinhamento total SQL ↔ JPA
- [ ] Docker Compose / OpenAPI (Swagger)

---

## Sugestão de texto para o LinkedIn

Use uma narrativa honesta — estudo com CRUD e camadas, não “plataforma completa”:

> Backend Java | API REST de e-commerce em Spring Boot (projeto de estudo)  
> Camadas Controller / Service / DAO, JPA e MySQL, hash BCrypt de senha e criação de pedido com itens, cálculo de valores e controle de estoque.  
> Repo: https://github.com/mfjaconis/ecommerce-api-springboot  
> Próximo: autenticação JWT e testes.

---

## Licença

Projeto educacional / portfólio.
