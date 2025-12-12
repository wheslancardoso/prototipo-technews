# Authorization Server OAuth2

Servidor de autenticação OAuth2 para integração com o backend do consultório odontológico.

## Tecnologias

- **Spring Boot 3.2.0**
- **Spring Authorization Server 1.2.0**
- **PostgreSQL 15** (produção/Docker)
- **H2 Database** (desenvolvimento)
- **Java 17**
- **Docker & Docker Compose**

## Configuração

| Configuração | Valor |
|-------------|-------|
| Porta | `8082` |
| Context Path | `/auth-server` |
| Client ID | `teste` |
| Client Secret | `123456` |

## Endpoints

| Endpoint | Descrição |
|----------|-----------|
| `POST /oauth/token` | Obter access token |
| `POST /oauth/check_token` | Validar token (introspection) |
| `/h2-console` | Console H2 (apenas dev) |

## Usuários de Teste

| Username | Senha | Roles |
|----------|-------|-------|
| `admin` | `123456` | ROLE_ADMIN, ROLE_USER |
| `user` | `123456` | ROLE_USER |
| `dentista` | `123456` | ROLE_DENTISTA, ROLE_USER |

---

## 🐳 Executar com Docker (Recomendado)

```bash
# Subir PostgreSQL + Auth Server
docker-compose up --build

# Parar os containers
docker-compose down

# Parar e remover volumes (limpa o banco)
docker-compose down -v
```

O servidor estará disponível em: `http://localhost:8082/auth-server`

---

## 💻 Executar Localmente (Desenvolvimento)

```bash
# Usa H2 em memória (sem necessidade de banco externo)
./mvnw spring-boot:run
```

---

## Exemplo de Uso

### Obter Token

```bash
curl -X POST http://localhost:8082/auth-server/oauth/token \
  -H "Authorization: Basic dGVzdGU6MTIzNDU2" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=password&username=admin&password=123456"
```

### Validar Token

```bash
curl -X POST http://localhost:8082/auth-server/oauth/check_token \
  -H "Authorization: Basic dGVzdGU6MTIzNDU2" \
  -d "token=<ACCESS_TOKEN>"
```

---

## Estrutura do Projeto

```
auth-server/
├── docker-compose.yml          # PostgreSQL + Auth Server
├── Dockerfile                  # Build da imagem
├── pom.xml                     # Dependências Maven
├── src/main/
│   ├── java/.../authserver/
│   │   ├── config/             # Configurações OAuth2 e Security
│   │   ├── grant/              # Password Grant customizado
│   │   ├── model/              # Entidade User
│   │   ├── repository/         # UserRepository
│   │   └── service/            # UserDetailsService
│   └── resources/
│       └── application.properties
```

---

## ⚠️ Aviso

O **Password Grant Type** foi removido do OAuth 2.1 por questões de segurança.
Esta implementação é adequada apenas para **desenvolvimento/legado**.
