# 🚀 GUIA COMPLETO - Sistema Shiftly Pro com PostgreSQL

## 📋 Índice
1. [Pré-requisitos](#pré-requisitos)
2. [Subindo o Banco de Dados](#subindo-o-banco-de-dados)
3. [Rodando os Serviços](#rodando-os-serviços)
4. [Testando o Sistema](#testando-o-sistema)
5. [Comandos Úteis](#comandos-úteis)
6. [Troubleshooting](#troubleshooting)

---

## 🔧 Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- ✅ **Java 17+** - [Download aqui](https://www.oracle.com/java/technologies/downloads/)
- ✅ **Maven 3.8+** - [Download aqui](https://maven.apache.org/download.cgi)
- ✅ **Docker Desktop** - [Download aqui](https://www.docker.com/products/docker-desktop/)
- ✅ **Git** (opcional)

### Verificando Instalação:

```powershell
java -version      # Deve mostrar Java 17 ou superior
mvn -version       # Deve mostrar Maven 3.8 ou superior
docker --version   # Deve mostrar Docker instalado
```

---

## 🐘 Subindo o Banco de Dados

### Passo 1: Iniciar Docker Desktop

1. Abra o **Docker Desktop**
2. Aguarde até que o ícone fique verde (Docker rodando)

### Passo 2: Subir PostgreSQL e Redis

Execute o script:

```cmd
START_DATABASE.bat
```

Ou manualmente:

```powershell
docker-compose -f docker-compose.simple.yml up -d postgres redis
```

### Passo 3: Verificar se está rodando

```cmd
CHECK_DATABASE.bat
```

Ou:

```powershell
docker ps
```

Você deve ver:
- ✅ `shiftly-postgres` rodando na porta 5432
- ✅ `shiftly-redis` rodando na porta 6379

### 📊 Informações do Banco de Dados:

```
Host: localhost
Porta: 5432
Database: shiftly_pro
Usuário: shiftly
Senha: shiftly123
```

---

## 🏃‍♂️ Rodando os Serviços

Agora que o banco de dados está rodando, você pode iniciar os serviços!

### Ordem Recomendada:

#### 1. Auth Service (Porta 8081) - Autenticação

```powershell
cd auth-service
mvn spring-boot:run
```

Ou use sua IDE:
- Abra `AuthServiceApplication.java`
- Clique em Run ▶️

**Teste:** http://localhost:8081/swagger-ui.html

---

#### 2. API Service (Porta 8080) - API Principal

```powershell
cd api-service
mvn spring-boot:run
```

Ou:
```cmd
cd api-service
RUN.bat
```

**Teste:** http://localhost:8080/swagger-ui.html

---

#### 3. AI Service (Porta 8084) - Inteligência Artificial

```powershell
cd ai-service
mvn spring-boot:run
```

Ou pela IDE:
- Abra `AiServiceApplication.java`
- Clique em Run ▶️

**Teste:** http://localhost:8084/swagger-ui.html

---

#### 4. Blockchain Service (Porta 8082) - Blockchain

```powershell
cd blockchain-service
mvn spring-boot:run
```

**Teste:** http://localhost:8082/swagger-ui.html

---

#### 5. Timesheet Service (Porta 8083) - Registro de Ponto

```powershell
cd timesheet-service
mvn spring-boot:run
```

**Teste:** http://localhost:8083/swagger-ui.html

---

## 🧪 Testando o Sistema

### 1. Teste de Conectividade do Banco

**PowerShell:**
```powershell
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro -c "\dt"
```

Deve listar as tabelas criadas.

### 2. Teste da API Principal (API Service)

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/" -Method GET
```

**cURL:**
```bash
curl http://localhost:8080/
```

**Resposta esperada:**
```json
{
  "message": "🚀 Shiftly Pro - Sistema de Ponto Inteligente funcionando! 🎉",
  "version": "1.0.0",
  "status": "ONLINE"
}
```

### 3. Teste de Login

**PowerShell:**
```powershell
$body = @{
    email = "admin@shiftly.com"
    password = "admin123"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/v1/auth/login" -Method POST -ContentType "application/json" -Body $body
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@shiftly.com","password":"admin123"}'
```

### 4. Verificar Health de Todos os Serviços

```powershell
# API Service
Invoke-RestMethod http://localhost:8080/health

# Auth Service
Invoke-RestMethod http://localhost:8081/actuator/health

# Blockchain Service
Invoke-RestMethod http://localhost:8082/actuator/health

# AI Service
Invoke-RestMethod http://localhost:8084/actuator/health
```

---

## 📚 Swagger UI - Documentação Interativa

Cada serviço tem sua própria documentação Swagger:

| Serviço | Porta | Swagger UI |
|---------|-------|------------|
| API Service | 8080 | http://localhost:8080/swagger-ui.html |
| Auth Service | 8081 | http://localhost:8081/swagger-ui.html |
| Blockchain Service | 8082 | http://localhost:8082/swagger-ui.html |
| Timesheet Service | 8083 | http://localhost:8083/swagger-ui.html |
| AI Service | 8084 | http://localhost:8084/swagger-ui.html |

---

## 🔧 Comandos Úteis

### Gerenciar Banco de Dados:

```powershell
# Iniciar banco de dados
START_DATABASE.bat

# Verificar status
CHECK_DATABASE.bat

# Parar banco de dados
STOP_DATABASE.bat

# Ver logs do PostgreSQL
docker logs shiftly-postgres

# Ver logs do Redis
docker logs shiftly-redis

# Conectar ao PostgreSQL
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro

# Resetar banco de dados (CUIDADO!)
docker-compose -f docker-compose.simple.yml down -v
```

### Gerenciar Serviços:

```powershell
# Compilar todos os serviços
mvn clean install -DskipTests

# Compilar um serviço específico
cd api-service
mvn clean package -DskipTests

# Rodar com perfil específico
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Ver porta em uso
netstat -ano | findstr :8080

# Matar processo em uma porta
taskkill /PID <PID> /F
```

---

## 🐛 Troubleshooting

### Problema 1: Erro "password authentication failed for user 'shiftly'"

**Causa:** PostgreSQL não está rodando ou senha incorreta.

**Solução:**
```powershell
# 1. Verificar se PostgreSQL está rodando
docker ps

# 2. Se não estiver, iniciar:
START_DATABASE.bat

# 3. Verificar logs:
docker logs shiftly-postgres
```

---

### Problema 2: Porta já em uso

**Erro:** `Port 8080 is already in use`

**Solução:**
```powershell
# 1. Descubra qual processo está usando a porta
netstat -ano | findstr :8080

# 2. Mate o processo
taskkill /PID <número_do_PID> /F

# Ou rode em outra porta:
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8090"
```

---

### Problema 3: Docker não está rodando

**Erro:** `Cannot connect to the Docker daemon`

**Solução:**
1. Abra o **Docker Desktop**
2. Aguarde até o ícone ficar verde
3. Tente novamente

---

### Problema 4: Erro de compilação Maven

**Erro:** Erros ao compilar

**Solução:**
```powershell
# Limpar cache do Maven
mvn clean install -U

# Ou deletar .m2 repository
rm -Recurse -Force ~\.m2\repository\com\shiftly
mvn clean install
```

---

### Problema 5: Flyway migration error

**Erro:** `Flyway migration failed`

**Solução:**
```powershell
# Conectar ao banco e resetar Flyway
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro

# No psql:
DROP SCHEMA public CASCADE;
CREATE SCHEMA public;
\q

# Reiniciar o serviço
```

---

## 📊 Monitoramento

### Verificar Saúde dos Serviços:

```powershell
# Health Check
curl http://localhost:8080/actuator/health

# Métricas
curl http://localhost:8080/actuator/metrics

# Environment
curl http://localhost:8080/actuator/env
```

### Logs:

Todos os serviços salvam logs em `logs/`:
- `api-service.log`
- `auth-service.log`
- `ai-service.log`
- etc.

---

## 🎯 Fluxo Completo de Teste

### 1. Subir Infraestrutura

```cmd
START_DATABASE.bat
```

### 2. Iniciar Serviços (em terminais separados)

```powershell
# Terminal 1
cd auth-service && mvn spring-boot:run

# Terminal 2
cd api-service && mvn spring-boot:run

# Terminal 3
cd ai-service && mvn spring-boot:run

# Terminal 4
cd blockchain-service && mvn spring-boot:run
```

### 3. Testar API

```powershell
# Home
curl http://localhost:8080/

# Login
curl -X POST http://localhost:8080/api/v1/auth/login `
  -H "Content-Type: application/json" `
  -d '{"email":"admin@shiftly.com","password":"admin123"}'

# Registrar Ponto
curl -X POST http://localhost:8080/api/v1/timesheet/punch `
  -H "Content-Type: application/json" `
  -d '{"punchType":"ENTRY","location":{"latitude":-23.5505,"longitude":-46.6333}}'
```

---

## 🎓 Arquitetura do Sistema

```
┌─────────────────────────────────────────────────────────┐
│                    SHIFTLY PRO                          │
└─────────────────────────────────────────────────────────┘

┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│  PostgreSQL  │────▶│ Redis Cache  │────▶│  Services    │
│  (Port 5432) │     │ (Port 6379)  │     │              │
└──────────────┘     └──────────────┘     └──────────────┘
                                                   │
        ┌──────────────────────────────────────────┼──────────────┐
        │                                          │              │
  ┌─────▼─────┐  ┌─────────┐  ┌──────────┐  ┌─────▼─────┐  ┌─────────┐
  │API Service│  │  Auth   │  │Blockchain│  │    AI     │  │Timesheet│
  │ (8080)    │  │ (8081)  │  │  (8082)  │  │  (8084)   │  │ (8083)  │
  └───────────┘  └─────────┘  └──────────┘  └───────────┘  └─────────┘
```

---

## 🎉 Conclusão

Agora você tem:

✅ PostgreSQL e Redis rodando no Docker  
✅ Todos os serviços configurados para usar o banco  
✅ Migrações do Flyway criadas  
✅ Documentação Swagger em cada serviço  
✅ Scripts para facilitar o uso  
✅ Guia completo de troubleshooting  

---

## 📞 Próximos Passos

1. ✅ Desenvolva novos endpoints nos controllers
2. ✅ Adicione novas entidades JPA
3. ✅ Crie novas migrations do Flyway
4. ✅ Integre os serviços entre si
5. ✅ Adicione testes automatizados

---

**Boa codificação! 🚀**

**Shiftly Pro** - Sistema de Ponto Inteligente com PostgreSQL






