# 🚀 COMECE AQUI - Shiftly Pro

## ⚡ INÍCIO SUPER RÁPIDO (1 minuto)

### 1️⃣ Abra o Docker Desktop
Certifique-se de que o Docker está rodando (ícone verde)

### 2️⃣ Execute o script mágico
```cmd
START_ALL.bat
```

### 3️⃣ Rode os serviços na sua IDE
Abra e execute (▶️):
- `api-service` → `ApiServiceApplication.java`
- `auth-service` → `AuthServiceApplication.java`
- `ai-service` → `AiServiceApplication.java`

### 4️⃣ Teste no navegador
http://localhost:8080/swagger-ui.html

---

## 🎯 O QUE VOCÊ TEM AGORA

```
✅ PostgreSQL rodando (porta 5432)
✅ Redis rodando (porta 6379)
✅ API Service configurado (porta 8080)
✅ Auth Service configurado (porta 8081)
✅ AI Service configurado (porta 8084)
✅ Blockchain Service funcionando (porta 8082)
✅ Migrations do banco criadas
✅ Swagger UI em todos os serviços
✅ Scripts prontos para usar
```

---

## 📚 DOCUMENTAÇÃO

Precisa de mais detalhes? Leia:

| Arquivo | O que tem |
|---------|-----------|
| **CONFIGURACAO_COMPLETA.md** | ⭐ Resumo completo do que foi feito |
| **GUIA_SISTEMA_COMPLETO.md** | 📖 Guia detalhado com tudo |
| **api-service/README.md** | 📘 Sobre o API Service |

---

## 🔧 SCRIPTS DISPONÍVEIS

```cmd
START_ALL.bat          # ⭐ Inicia TUDO
START_DATABASE.bat     # Só o banco de dados
STOP_DATABASE.bat      # Para o banco
CHECK_DATABASE.bat     # Verifica status
```

---

## 🧪 TESTE RÁPIDO

**PowerShell:**
```powershell
# Teste a API
Invoke-RestMethod http://localhost:8080/

# Teste o Login
$body = '{"email":"admin@shiftly.com","password":"admin123"}' 
Invoke-RestMethod -Uri http://localhost:8080/api/v1/auth/login -Method POST -ContentType "application/json" -Body $body
```

---

## ❓ PROBLEMAS?

### ⚠️ Erro: "password authentication failed for user 'shiftly'"

**SOLUÇÃO RÁPIDA:**
```cmd
RESET_DATABASE.bat
```

**Ou diagnosticar:**
```cmd
TEST_DATABASE_CONNECTION.bat
```

**Leia:** `SOLUCAO_ERRO_BANCO.md` para detalhes completos

---

### Porta em uso?
```powershell
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Docker não funciona?
1. Abra o Docker Desktop
2. Aguarde ficar verde
3. Tente novamente

---

## 🎓 ENTENDENDO O PROJETO

O Shiftly é um **sistema de microserviços**:

```
📁 auth-service        → Autenticação (8081)
📁 api-service         → API Principal (8080)
📁 ai-service          → Inteligência Artificial (8084)
📁 blockchain-service  → Blockchain (8082)
📁 timesheet-service   → Registro de Ponto (8083)
... e mais!
```

Cada serviço:
- ✅ Roda independentemente
- ✅ Tem sua própria porta
- ✅ Conecta no mesmo PostgreSQL
- ✅ Tem documentação Swagger

---

## 🎉 PRONTO!

**Comece desenvolvendo:**

1. Abra `api-service` na sua IDE
2. Edite os controllers em `src/main/java/com/shiftly/api/controller/`
3. As mudanças aparecem automaticamente
4. Use o Swagger para testar: http://localhost:8080/swagger-ui.html

---

**Boa codificação! 🚀**

