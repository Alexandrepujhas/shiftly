# ⚡ QUICK START - Comece em 2 Minutos!

## 🎯 Teste a API em 3 Comandos

### 1️⃣ Vá para o diretório do blockchain-service
```bash
cd blockchain-service
```

### 2️⃣ Execute o serviço
```bash
mvn spring-boot:run
```

### 3️⃣ Abra o Swagger no navegador
```
http://localhost:8082/swagger-ui.html
```

**✅ Pronto! Agora você pode testar todos os endpoints!**

**🔓 NOTA:** O serviço está configurado SEM autenticação para facilitar testes. Acesse diretamente sem senha!

---

## 🧪 Testando no Swagger

1. **Clique em qualquer endpoint** (ex: `GET /api/v1/blockchain/health`)
2. **Clique em "Try it out"**
3. **Clique em "Execute"**
4. **Veja a resposta!** ✅

---

## 📊 Exemplos de Endpoints para Testar

### ✅ Health Check
```
GET /api/v1/blockchain/health
```
**Resposta:**
```json
{
  "status": "UP",
  "service": "blockchain-service",
  "timestamp": 1696348800000
}
```

### ✅ Registrar Dados
```
POST /api/v1/blockchain/record
```
**Parâmetros:**
- `recordType`: TIMESHEET
- `data`: {"employee":"João","hours":8}
- `userId`: 123

**Resposta:**
```json
{
  "recordId": "a1b2c3d4-...",
  "transactionId": "xyz789-...",
  "status": "CONFIRMED"
}
```

### ✅ Verificar Integridade
```
GET /api/v1/blockchain/verify/{recordId}
```

### ✅ Histórico
```
GET /api/v1/blockchain/history/{recordId}
```

---

## 🎯 Próximos Passos

Quer testar mais serviços?

### 📚 Leia os Guias:
- **[COMO_TESTAR_API.md](COMO_TESTAR_API.md)** - Todas as formas de testar
- **[SERVICOS_RECOMENDADOS.md](SERVICOS_RECOMENDADOS.md)** - Quais serviços usar
- **[GUIA_EXECUCAO.md](GUIA_EXECUCAO.md)** - Guia completo

---

## ❓ Problemas?

### Erro: "Port 8082 already in use"
```bash
# Windows
netstat -ano | findstr :8082
taskkill /PID [numero] /F

# Tente novamente
mvn spring-boot:run
```

### Erro: "Maven não encontrado"
```bash
# Verifique a instalação
mvn -version

# Se não estiver instalado, baixe em:
# https://maven.apache.org/download.cgi
```

---

## 🎉 É isso!

**Em 2 minutos você:**
- ✅ Executou um microserviço
- ✅ Testou a API via Swagger
- ✅ Viu como funciona!

**Agora explore os outros endpoints e serviços!**

---

**Dica:** Use `Ctrl+C` no terminal para parar o serviço quando terminar.

