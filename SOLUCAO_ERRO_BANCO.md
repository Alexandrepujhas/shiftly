# 🔧 SOLUÇÃO: Erro de Autenticação no PostgreSQL

## 🔴 Problema Atual

Você está vendo este erro:
```
FATAL: password authentication failed for user "shiftly"
```

**O que está acontecendo:**
- ✅ PostgreSQL está rodando (você vê ele no `docker ps`)
- ❌ Mas o usuário/senha está diferente do esperado
- ❌ Ou o banco de dados `shiftly_pro` não existe

---

## ⚡ SOLUÇÃO RÁPIDA (1 Comando)

Execute este script para resetar tudo:

```cmd
RESET_DATABASE.bat
```

Isso vai:
1. ✅ Parar o PostgreSQL
2. ✅ Apagar volumes antigos
3. ✅ Recriar com credenciais corretas
4. ✅ Aguardar inicialização
5. ✅ Testar conexão

---

## 🧪 OU: Diagnosticar o Problema Primeiro

```cmd
TEST_DATABASE_CONNECTION.bat
```

Este script vai:
- Verificar se PostgreSQL está rodando
- Testar conexão com usuário `shiftly`
- Verificar se banco `shiftly_pro` existe
- Criar o banco se necessário
- Mostrar tabelas existentes

---

## 🛠️ PASSO A PASSO MANUAL

### 1. Resetar o Banco de Dados

```powershell
# Parar containers
docker-compose -f docker-compose.simple.yml down -v

# Remover volumes
docker volume rm shiftly_postgres_data
docker volume rm shiftly_redis_data

# Subir novamente
docker-compose -f docker-compose.simple.yml up -d postgres redis

# Aguardar 30 segundos
Start-Sleep -Seconds 30
```

### 2. Verificar Conexão

```powershell
# Testar conexão
docker exec -it shiftly-postgres psql -U shiftly -d postgres -c "SELECT 1;"

# Listar bancos
docker exec -it shiftly-postgres psql -U shiftly -d postgres -c "\l"
```

### 3. Criar Banco (se necessário)

```powershell
docker exec -it shiftly-postgres psql -U shiftly -d postgres -c "CREATE DATABASE shiftly_pro;"
```

### 4. Verificar Tabelas

```powershell
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro -c "\dt"
```

---

## 🎯 APÓS RESETAR O BANCO

### 1. Rodar API Service (cria as tabelas)

Abra sua IDE e rode:
```
api-service/src/main/java/com/shiftly/api/ApiServiceApplication.java
```

Ou no terminal:
```powershell
cd api-service
mvn spring-boot:run
```

O Flyway vai criar as tabelas automaticamente!

### 2. Verificar se as tabelas foram criadas

```powershell
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro -c "\dt"
```

Você deve ver:
- `users`
- `timesheet_records`
- `flyway_schema_history`

### 3. Rodar os outros serviços

Agora pode rodar:
- `auth-service`
- `ai-service`
- `blockchain-service`

---

## 🔍 ENTENDENDO O ERRO

### Por que aconteceu?

O PostgreSQL pode ter sido criado antes com:
- Senha diferente
- Usuário diferente
- Sem o banco `shiftly_pro`

### Como o docker-compose.simple.yml funciona?

```yaml
postgres:
  environment:
    POSTGRES_DB: shiftly_pro       # Nome do banco
    POSTGRES_USER: shiftly         # Usuário
    POSTGRES_PASSWORD: shiftly123  # Senha
```

Mas se o **volume já existia** com dados antigos, ele **ignora** essas variáveis!

Por isso precisamos fazer `-v` (remover volumes) quando resetamos.

---

## ✅ CHECKLIST PÓS-RESET

```
□ PostgreSQL rodando (docker ps)
□ Conexão funciona (TEST_DATABASE_CONNECTION.bat)
□ Banco shiftly_pro existe
□ API Service roda sem erro
□ Tabelas foram criadas
□ Outros serviços conectam
```

---

## 🚀 COMANDOS ÚTEIS

```powershell
# Ver status dos containers
docker ps

# Ver logs do PostgreSQL
docker logs shiftly-postgres

# Conectar no PostgreSQL
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro

# Dentro do psql:
\dt          # Listar tabelas
\d users     # Descrever tabela users
SELECT * FROM users;  # Ver usuários
\q           # Sair
```

---

## 🎯 RESUMO

**Problema:** Credenciais do PostgreSQL estão erradas

**Solução:** Resetar com `RESET_DATABASE.bat`

**Depois:** Rodar `api-service` para criar as tabelas

**Testar:** Todos os serviços devem conectar sem erro

---

**Dica:** Se tiver dúvidas, execute primeiro `TEST_DATABASE_CONNECTION.bat` para diagnosticar!






