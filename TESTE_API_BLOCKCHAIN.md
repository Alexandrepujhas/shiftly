# 🧪 Guia de Testes - Blockchain Service API

## 🚀 URLs Base

- **Serviço**: `http://localhost:8082`
- **API Base**: `http://localhost:8082/api/v1/blockchain`
- **Swagger UI**: `http://localhost:8082/swagger-ui.html`
- **Actuator**: `http://localhost:8082/actuator`

---

## 📋 Opção 1: Testar no Swagger

### Passo a Passo:

1. **Abra o navegador** e acesse:
   ```
   http://localhost:8082/swagger-ui.html
   ```
   ou
   ```
   http://localhost:8082/swagger-ui/index.html
   ```

2. **Você verá a documentação interativa** com todos os endpoints

3. **Clique em "Try it out"** em qualquer endpoint para testar

4. **Preencha os parâmetros** e clique em "Execute"

---

## 📮 Opção 2: Testar no Postman

### Importar a Coleção:

1. **Abra o Postman**

2. **Clique em "Import"** (canto superior esquerdo)

3. **Arraste o arquivo** `blockchain-service-postman-collection.json` ou clique em "Upload Files"

4. **Pronto!** A coleção "Shiftly - Blockchain Service" aparecerá no menu lateral

---

## 🔥 Endpoints Disponíveis

### 1️⃣ Health Check
```
GET http://localhost:8082/api/v1/blockchain/health
```
**Resposta esperada:**
```json
{
  "status": "UP",
  "service": "blockchain-service",
  "timestamp": 1696348800000
}
```

---

### 2️⃣ Registrar Dados no Blockchain
```
POST http://localhost:8082/api/v1/blockchain/record
```

**Parâmetros (form-urlencoded):**
- `recordType`: TIMESHEET
- `data`: {"employee":"João Silva","hours":8,"date":"2025-10-03"}
- `userId`: 123

**Resposta esperada:**
```json
{
  "recordId": "a1b2c3d4-e5f6-7890-1234-567890abcdef",
  "transactionId": "xyz789-abc123-def456",
  "blockNumber": 1696348800000,
  "hash": "9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08",
  "status": "CONFIRMED",
  "timestamp": "2025-10-03T15:00:00.123456"
}
```

**⚠️ IMPORTANTE:** Copie o `recordId` da resposta para usar nos próximos testes!

---

### 3️⃣ Verificar Dados
```
GET http://localhost:8082/api/v1/blockchain/verify/{recordId}
```

**Exemplo:**
```
GET http://localhost:8082/api/v1/blockchain/verify/a1b2c3d4-e5f6-7890-1234-567890abcdef
```

**Resposta esperada:**
```json
{
  "recordId": "a1b2c3d4-e5f6-7890-1234-567890abcdef",
  "valid": true,
  "verificationResult": "VALID",
  "timestamp": "2025-10-03T15:05:00.123456"
}
```

---

### 4️⃣ Histórico de Transações
```
GET http://localhost:8082/api/v1/blockchain/history/{recordId}
```

**Exemplo:**
```
GET http://localhost:8082/api/v1/blockchain/history/a1b2c3d4-e5f6-7890-1234-567890abcdef
```

**Resposta esperada:**
```
Histórico de transações para: a1b2c3d4-e5f6-7890-1234-567890abcdef
```

---

## 🔐 Autenticação (Se Necessário)

Se os endpoints estiverem protegidos, use **Basic Auth**:

### No Postman:
1. Vá em **Authorization**
2. Selecione **Basic Auth**
3. Username: `user`
4. Password: `password` (ou verifique nos logs do console)

### No Swagger:
1. Clique no botão **"Authorize"** no topo
2. Digite as credenciais
3. Clique em "Authorize"

---

## 📊 Exemplos de Testes

### Cenário 1: Registrar Ponto de Funcionário
```
POST /api/v1/blockchain/record

recordType: ATTENDANCE
data: {"employeeId":456,"name":"Maria Santos","checkIn":"08:00","location":"Matriz"}
userId: 456
```

### Cenário 2: Registrar Pagamento
```
POST /api/v1/blockchain/record

recordType: PAYMENT
data: {"employeeId":789,"amount":5000.00,"month":"October","year":2025}
userId: 789
```

### Cenário 3: Registrar Timesheet
```
POST /api/v1/blockchain/record

recordType: TIMESHEET
data: {"employeeId":123,"hours":8.5,"project":"Project Alpha","date":"2025-10-03"}
userId: 123
```

---

## 🛠️ Troubleshooting

### Erro 401 (Não Autorizado)
- Adicione autenticação Basic Auth (user/password)
- Verifique a senha nos logs do serviço

### Erro 404 (Não Encontrado)
- Verifique se a URL está correta
- Confirme que o serviço está rodando na porta 8082

### Erro 500 (Erro Interno)
- Verifique os logs do console
- Confirme que todos os parâmetros estão corretos

---

## ✅ Checklist de Testes

- [ ] Health check está retornando "UP"
- [ ] Consegui registrar dados no blockchain
- [ ] Recebi um recordId válido
- [ ] Consegui verificar a integridade dos dados
- [ ] Consegui consultar o histórico de transações
- [ ] Todos os endpoints retornam respostas válidas

---

## 📚 Recursos Adicionais

- **Swagger UI**: Interface visual interativa
- **Actuator Endpoints**: `/actuator/health`, `/actuator/info`
- **Logs**: Acompanhe no console do IntelliJ

---

**🎉 Pronto para testar!**

