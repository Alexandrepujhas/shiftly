# 🚀 Como Rodar o API Service - Guia Rápido

## ✅ Correções Aplicadas

O `api-service` agora está **100% funcional**! Foram corrigidos os seguintes problemas:

### 🔧 O que foi feito:

1. ✅ **Removidas dependências de banco de dados** do `pom.xml`
2. ✅ **Simplificado o `application.yml`**
3. ✅ **Melhorada configuração do Maven**
4. ✅ **Adicionada documentação Swagger/OpenAPI**
5. ✅ **Criados scripts e documentação**

---

## 🏃‍♂️ COMO RODAR (3 Opções)

### 🎯 Opção 1: Script Automático (MAIS FÁCIL)

```cmd
cd api-service
RUN.bat
```

### 🎯 Opção 2: Maven (Desenvolvimento)

```bash
cd api-service
mvn spring-boot:run
```

### 🎯 Opção 3: JAR Executável (Produção)

```bash
cd api-service
mvn clean package -DskipTests
java -jar target/api-service-1.0.0.jar
```

---

## 🌐 Acessando a API

Após iniciar o serviço, você terá acesso a:

| Endpoint | URL | Descrição |
|----------|-----|-----------|
| 🏠 Home | http://localhost:8080/ | Informações da API |
| 💚 Health | http://localhost:8080/health | Status do serviço |
| 📚 Swagger | http://localhost:8080/swagger-ui.html | Documentação interativa |
| 📄 OpenAPI | http://localhost:8080/v3/api-docs | Especificação OpenAPI |

---

## 🧪 Testando os Endpoints

### 1. Teste de Login

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/v1/auth/login" -Method POST -ContentType "application/json" -Body '{"email":"admin@shiftly.com","password":"admin123"}'
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"admin@shiftly.com\",\"password\":\"admin123\"}"
```

**Resposta esperada:**
```json
{
  "success": true,
  "message": "Login realizado com sucesso!",
  "token": "jwt-token-simulado-12345",
  "user": {
    "id": "1",
    "name": "Administrador",
    "email": "admin@shiftly.com",
    "role": "ADMIN"
  }
}
```

### 2. Registro de Ponto

**PowerShell:**
```powershell
$body = @{
    punchType = "ENTRY"
    location = @{
        latitude = -23.5505
        longitude = -46.6333
    }
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/v1/timesheet/punch" -Method POST -ContentType "application/json" -Body $body
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/timesheet/punch \
  -H "Content-Type: application/json" \
  -d "{\"punchType\":\"ENTRY\",\"location\":{\"latitude\":-23.5505,\"longitude\":-46.6333}}"
```

### 3. Histórico de Registros

**PowerShell:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/v1/timesheet/history"
```

**cURL:**
```bash
curl http://localhost:8080/api/v1/timesheet/history
```

---

## 📋 Endpoints Disponíveis

### 🏠 Home e Health
- `GET /` - Informações da API
- `GET /health` - Status de saúde do serviço

### 🔐 Autenticação
- `POST /api/v1/auth/login` - Login de usuário
- `POST /api/v1/auth/register` - Registro de usuário
- `GET /api/v1/auth/me` - Informações do usuário logado

### ⏰ Timesheet (Registro de Ponto)
- `POST /api/v1/timesheet/punch` - Registrar entrada/saída
- `GET /api/v1/timesheet/history` - Histórico de registros
- `GET /api/v1/timesheet/status` - Status atual do usuário

---

## 📊 Diferenças: API Service vs Blockchain Service

| Aspecto | blockchain-service | api-service |
|---------|-------------------|-------------|
| **Porta** | 8082 | 8080 |
| **Funcionalidade** | Blockchain e registros imutáveis | API REST agregadora |
| **Controllers** | BlockchainController | HomeController, AuthController, TimesheetController |
| **Banco de dados** | ❌ Desabilitado | ❌ Desabilitado (standalone) |
| **Pode rodar sozinho?** | ✅ Sim | ✅ Sim (após correção) |

---

## 🎓 Entendendo a Arquitetura do Shiftly

O Shiftly usa **microserviços**. Cada pasta com `src` é um serviço independente:

```
📁 SHIFTLY/
├── 🔐 auth-service/          Porta 8081 - Autenticação JWT
├── 🔗 blockchain-service/    Porta 8082 - Blockchain Hyperledger
├── ⏰ timesheet-service/     Porta 8083 - Registro de ponto
├── 🧠 ai-service/            Porta 8084 - Inteligência Artificial
├── 📸 facial-recognition/    Porta 8085 - Reconhecimento facial
├── 📍 geolocation-service/   Porta 8086 - GPS e geofencing
├── 🔔 notification-service/  Porta 8087 - Notificações
├── 📊 reports-service/       Porta 8088 - Relatórios
├── 🌐 gateway-service/       Porta 8080 - API Gateway
└── 💻 api-service/           Porta 8080 - API agregadora ⭐ (ESTE)
```

### Por que alguns rodavam e outros não?

**Depende das dependências!**

✅ **Rodavam:** Serviços sem dependências externas ou com elas comentadas  
❌ **Não rodavam:** Serviços com PostgreSQL/Redis configurados mas sem os serviços rodando

---

## 🔮 Próximos Passos

### Para Desenvolvimento:
1. ✅ Rode o `api-service` (porta 8080)
2. ✅ Rode o `blockchain-service` (porta 8082)
3. ✅ Teste os endpoints no Swagger
4. ✅ Desenvolva novas funcionalidades

### Para Produção:
1. Habilite o banco de dados PostgreSQL
2. Configure Redis para cache
3. Integre com outros microserviços
4. Configure autenticação JWT real

---

## 🐛 Troubleshooting

### Porta 8080 já em uso?

**Descubra o que está usando:**
```powershell
netstat -ano | findstr :8080
```

**Mate o processo:**
```powershell
taskkill /PID <número_do_processo> /F
```

**Ou rode em outra porta:**
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8090"
```

### Erro de compilação?

```bash
cd api-service
mvn clean install -U
```

### Maven não encontrado?

Verifique se o Maven está instalado:
```bash
mvn -v
```

---

## 📚 Documentação

- **Detalhes das correções**: [api-service/CORRECOES.md](api-service/CORRECOES.md)
- **README do serviço**: [api-service/README.md](api-service/README.md)
- **README principal**: [README.md](README.md)

---

## ✨ Resumo Final

🎉 **TUDO FUNCIONANDO!**

```
✅ api-service compila sem erros
✅ api-service roda independentemente
✅ Swagger/OpenAPI configurado
✅ 3 controllers operacionais (Home, Auth, Timesheet)
✅ Scripts de execução criados
✅ Documentação completa
```

---

**Pronto para começar!** 🚀

Rode o serviço com:
```cmd
cd api-service
RUN.bat
```

Ou:
```bash
cd api-service
mvn spring-boot:run
```

Depois acesse: http://localhost:8080/swagger-ui.html

---

**Shiftly Pro** - Sistema de Ponto Inteligente 💪






