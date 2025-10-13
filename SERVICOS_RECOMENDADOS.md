# 🚀 Serviços Recomendados para Executar

## ⚠️ IMPORTANTE: api-service não é recomendado!

O `api-service` foi criado como um teste inicial mas tem problemas de configuração. **Use os serviços principais abaixo:**

---

## ✅ Serviços 100% Funcionais (RECOMENDADOS)

### 1. 🏆 **blockchain-service** (MELHOR OPÇÃO!)

**Por que escolher?**
- ✅ Não precisa de banco de dados
- ✅ Inicia em segundos
- ✅ 100% funcional
- ✅ Swagger UI completo
- ✅ Endpoints testados

**Como executar:**
```bash
cd blockchain-service
mvn spring-boot:run
```

**Testar:**
```
http://localhost:8082/swagger-ui.html
http://localhost:8082/api/v1/blockchain/health
```

---

### 2. 🔐 **auth-service** (Requer PostgreSQL)

**Por que escolher?**
- ✅ Core do sistema (autenticação)
- ✅ Bem documentado
- ✅ Swagger UI completo

**Pré-requisito:**
```bash
# Iniciar PostgreSQL via Docker
docker run --name postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15

# Criar banco
docker exec -it postgres psql -U postgres -c "CREATE DATABASE shiftly_auth;"
```

**Como executar:**
```bash
cd auth-service
mvn spring-boot:run
```

**Testar:**
```
http://localhost:8081/swagger-ui.html
```

---

### 3. ⏱️ **timesheet-service** (Requer PostgreSQL)

**Por que escolher?**
- ✅ Core do negócio (registro de ponto)
- ✅ APIs bem definidas

**Como executar:**
```bash
# Criar banco
docker exec -it postgres psql -U postgres -c "CREATE DATABASE shiftly_timesheet;"

# Rodar serviço
cd timesheet-service
mvn spring-boot:run
```

**Testar:**
```
http://localhost:8083/swagger-ui.html
```

---

## 🚧 Serviços com Problemas

### ❌ api-service (NÃO USE!)

**Problemas:**
- ❌ JPA configurado mas sem banco de dados
- ❌ Não é um serviço real da arquitetura
- ❌ Foi criado apenas para testes
- ❌ Não tem documentação adequada

**Solução:** Use `blockchain-service`, `auth-service` ou `timesheet-service` ao invés

---

### ⚠️ facial-recognition-service

**Problemas:**
- ⚠️ 53 erros de compilação
- ⚠️ Classes DTOs não implementadas

**Status:** Em desenvolvimento

---

## 🎯 Recomendação para Demonstração

### Opção 1: Demonstração Rápida (SEM banco de dados)

```bash
# Apenas blockchain-service
cd blockchain-service
mvn spring-boot:run
```

**Acesse:** http://localhost:8082/swagger-ui.html

---

### Opção 2: Demonstração Completa (COM banco de dados)

```bash
# 1. Iniciar infraestrutura
docker run --name postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15
docker run --name redis -p 6379:6379 -d redis:7

# 2. Criar bancos
docker exec -it postgres psql -U postgres -c "CREATE DATABASE shiftly_auth;"
docker exec -it postgres psql -U postgres -c "CREATE DATABASE shiftly_timesheet;"

# 3. Executar serviços (em terminais separados)

# Terminal 1: Auth Service
cd auth-service
mvn spring-boot:run

# Terminal 2: Blockchain Service
cd blockchain-service
mvn spring-boot:run

# Terminal 3: Timesheet Service
cd timesheet-service
mvn spring-boot:run
```

---

## 📊 Tabela de Serviços

| Serviço | Precisa DB? | Status | Porta | Recomendado? |
|---------|-------------|--------|-------|--------------|
| blockchain-service | ❌ Não | ✅ 100% | 8082 | ✅ **SIM** (melhor!) |
| auth-service | ✅ Sim (PostgreSQL) | ✅ 100% | 8081 | ✅ SIM |
| timesheet-service | ✅ Sim (PostgreSQL) | ✅ 100% | 8083 | ✅ SIM |
| ai-service | ❌ Não | ✅ 90% | 8084 | ⚠️ Parcial |
| geolocation-service | ✅ Sim (PostgreSQL) | ✅ 100% | 8086 | ✅ SIM |
| notification-service | ✅ Sim (PostgreSQL) | ✅ 100% | 8087 | ✅ SIM |
| reports-service | ✅ Sim (PostgreSQL) | ✅ 100% | 8088 | ✅ SIM |
| api-service | ⚠️ Bugado | ❌ 0% | 8080 | ❌ **NÃO USE** |
| facial-recognition | ✅ Sim | ❌ Incompleto | 8085 | ❌ NÃO |
| gateway-service | ❌ Não | ⚠️ Básico | 8080 | ⚠️ Parcial |

---

## 🆘 Troubleshooting

### Problema: api-service não roda

**Solução:** Não use! Use blockchain-service ao invés:
```bash
cd blockchain-service
mvn spring-boot:run
```

### Problema: Erro "Failed to configure a DataSource"

**Causa:** Serviço precisa de PostgreSQL

**Solução Rápida:** Use blockchain-service (não precisa de DB)

**Solução Completa:** 
```bash
# Iniciar PostgreSQL
docker run --name postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15

# Criar banco (substituir NOME_DO_BANCO)
docker exec -it postgres psql -U postgres -c "CREATE DATABASE NOME_DO_BANCO;"
```

### Problema: Porta já em uso

```bash
# Windows
netstat -ano | findstr :8082
taskkill /PID [PID] /F

# Linux/Mac
lsof -ti:8082 | xargs kill -9
```

---

## 🎓 Conclusão

### ✅ Para começar HOJE:
```bash
cd blockchain-service
mvn spring-boot:run
```

**Acesse:** http://localhost:8082/swagger-ui.html

### ✅ Para demonstração COMPLETA:
Siga a **Opção 2** acima (com PostgreSQL)

### ❌ NÃO USE:
- `api-service` (bugado)
- `facial-recognition-service` (incompleto)

---

**🎉 Pronto! Use o blockchain-service e seja feliz!**







