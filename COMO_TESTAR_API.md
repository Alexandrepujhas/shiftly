# 🧪 Como Testar a API Completa do Shiftly

## 🎯 Opções para Testar

Você tem **3 formas principais** de testar toda a API:

---

## 📱 **Opção 1: Swagger UI (Mais Fácil e Recomendada!)**

### Por que usar Swagger?
- ✅ Interface visual e interativa
- ✅ Documentação automática de todos os endpoints
- ✅ Testar direto no navegador
- ✅ Ver exemplos de request/response
- ✅ Não precisa instalar nada!

### Como usar:

#### 1. Execute um serviço:
```bash
cd blockchain-service
mvn spring-boot:run
```

#### 2. Aguarde iniciar (veja "Started..." no console)

#### 3. Abra o Swagger no navegador:
```
http://localhost:8082/swagger-ui.html
```

### 📊 Swagger UI de Todos os Serviços:

| Serviço | Swagger UI | Porta |
|---------|-----------|-------|
| Blockchain | http://localhost:8082/swagger-ui.html | 8082 |
| Auth | http://localhost:8081/swagger-ui.html | 8081 |
| Timesheet | http://localhost:8083/swagger-ui.html | 8083 |
| AI | http://localhost:8084/swagger-ui.html | 8084 |
| Geolocation | http://localhost:8086/swagger-ui.html | 8086 |
| Notification | http://localhost:8087/swagger-ui.html | 8087 |
| Reports | http://localhost:8088/swagger-ui.html | 8088 |

### Como testar no Swagger:

1. **Escolha um endpoint** (ex: GET /api/v1/blockchain/health)
2. **Clique em "Try it out"**
3. **Preencha os parâmetros** (se necessário)
4. **Clique em "Execute"**
5. **Veja a resposta** logo abaixo!

---

## 📮 **Opção 2: Postman (Para testes mais complexos)**

### Passo a Passo:

#### 1. Baixe e instale o Postman:
```
https://www.postman.com/downloads/
```

#### 2. Importe a coleção pronta:
- Abra o Postman
- Clique em **Import** (canto superior esquerdo)
- Arraste o arquivo: **`blockchain-service-postman-collection.json`**
- Pronto! Todos os endpoints estarão prontos

#### 3. Execute os testes:
- Selecione um request na coleção
- Clique em **Send**
- Veja a resposta

### 🔥 Criar Coleções para Outros Serviços:

Vou criar coleções para os principais serviços agora!

---

## 🖥️ **Opção 3: cURL ou PowerShell (Linha de comando)**

### Exemplos práticos:

#### Windows PowerShell:
```powershell
# Health Check do Blockchain Service
Invoke-RestMethod -Uri "http://localhost:8082/api/v1/blockchain/health" -Method GET

# Registrar dados no Blockchain
$body = @{
    recordType = "TIMESHEET"
    data = '{"employee":"João","hours":8}'
    userId = "123"
}
Invoke-RestMethod -Uri "http://localhost:8082/api/v1/blockchain/record" -Method POST -Body $body
```

#### Linux/Mac (cURL):
```bash
# Health Check
curl http://localhost:8082/api/v1/blockchain/health

# Registrar dados
curl -X POST http://localhost:8082/api/v1/blockchain/record \
  -d "recordType=TIMESHEET" \
  -d "data={\"employee\":\"João\",\"hours\":8}" \
  -d "userId=123"
```

---

## 🚀 **Testando a API COMPLETA (Todos os Serviços)**

### Cenário 1: Teste Rápido (1 serviço - 5 minutos)

**Blockchain Service** (não precisa de banco)

```bash
# Terminal 1: Executar
cd blockchain-service
mvn spring-boot:run

# Navegador: Testar
http://localhost:8082/swagger-ui.html
```

---

### Cenário 2: Teste Intermediário (3 serviços - 15 minutos)

**Blockchain + Auth + Timesheet**

#### 1. Preparar Banco de Dados:
```bash
# Iniciar PostgreSQL
docker run --name postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15

# Criar bancos
docker exec -it postgres psql -U postgres -c "CREATE DATABASE shiftly_auth;"
docker exec -it postgres psql -U postgres -c "CREATE DATABASE shiftly_timesheet;"
```

#### 2. Executar Serviços (em terminais separados):

**Terminal 1 - Auth Service:**
```bash
cd auth-service
mvn spring-boot:run
```
**Swagger:** http://localhost:8081/swagger-ui.html

**Terminal 2 - Blockchain Service:**
```bash
cd blockchain-service
mvn spring-boot:run
```
**Swagger:** http://localhost:8082/swagger-ui.html

**Terminal 3 - Timesheet Service:**
```bash
cd timesheet-service
mvn spring-boot:run
```
**Swagger:** http://localhost:8083/swagger-ui.html

---

### Cenário 3: Teste Completo (Todos os serviços - 30+ minutos)

**Todos os 8 serviços funcionais**

#### 1. Preparar Infraestrutura:
```bash
# PostgreSQL e Redis
docker run --name postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15
docker run --name redis -p 6379:6379 -d redis:7

# Criar todos os bancos
docker exec -it postgres psql -U postgres << EOF
CREATE DATABASE shiftly_auth;
CREATE DATABASE shiftly_timesheet;
CREATE DATABASE shiftly_geolocation;
CREATE DATABASE shiftly_ai;
CREATE DATABASE shiftly_notifications;
CREATE DATABASE shiftly_reports;
EOF
```

#### 2. Executar Todos os Serviços:

```bash
# Abra 8 terminais diferentes e execute:

# Terminal 1
cd auth-service && mvn spring-boot:run

# Terminal 2
cd blockchain-service && mvn spring-boot:run

# Terminal 3
cd timesheet-service && mvn spring-boot:run

# Terminal 4
cd ai-service && mvn spring-boot:run

# Terminal 5
cd geolocation-service && mvn spring-boot:run

# Terminal 6
cd notification-service && mvn spring-boot:run

# Terminal 7
cd reports-service && mvn spring-boot:run

# Terminal 8 (opcional)
cd gateway-service && mvn spring-boot:run
```

#### 3. Testar Todos os Swagger UI:

Abra no navegador:
- http://localhost:8081/swagger-ui.html (Auth)
- http://localhost:8082/swagger-ui.html (Blockchain)
- http://localhost:8083/swagger-ui.html (Timesheet)
- http://localhost:8084/swagger-ui.html (AI)
- http://localhost:8086/swagger-ui.html (Geolocation)
- http://localhost:8087/swagger-ui.html (Notification)
- http://localhost:8088/swagger-ui.html (Reports)

---

## 🎯 **Fluxo de Teste Recomendado**

### 1. Health Checks (Verificar se todos estão rodando)

```bash
# Testar cada serviço
curl http://localhost:8081/actuator/health  # Auth
curl http://localhost:8082/actuator/health  # Blockchain
curl http://localhost:8083/actuator/health  # Timesheet
curl http://localhost:8084/actuator/health  # AI
curl http://localhost:8086/actuator/health  # Geolocation
curl http://localhost:8087/actuator/health  # Notification
curl http://localhost:8088/actuator/health  # Reports
```

### 2. Testar Fluxo Completo:

#### A. Criar Usuário (Auth Service)
```
POST http://localhost:8081/api/v1/users
```

#### B. Fazer Login (Auth Service)
```
POST http://localhost:8081/api/v1/auth/login
```

#### C. Registrar Ponto (Timesheet Service)
```
POST http://localhost:8083/api/v1/timesheets/clock-in
```

#### D. Registrar no Blockchain (Blockchain Service)
```
POST http://localhost:8082/api/v1/blockchain/record
```

#### E. Enviar Notificação (Notification Service)
```
POST http://localhost:8087/api/v1/notifications/send
```

#### F. Gerar Relatório (Reports Service)
```
POST http://localhost:8088/api/v1/reports/generate
```

---

## 📊 **Checklist de Testes**

### ✅ Para cada serviço, teste:

- [ ] **Health Check** - `/actuator/health`
- [ ] **Info** - `/actuator/info`
- [ ] **Swagger UI** - `/swagger-ui.html`
- [ ] **Endpoints principais** - No Swagger

### ✅ Blockchain Service:
- [ ] GET `/api/v1/blockchain/health`
- [ ] POST `/api/v1/blockchain/record`
- [ ] GET `/api/v1/blockchain/verify/{id}`
- [ ] GET `/api/v1/blockchain/history/{id}`

### ✅ Auth Service:
- [ ] POST `/api/v1/auth/register`
- [ ] POST `/api/v1/auth/login`
- [ ] GET `/api/v1/users/{id}`
- [ ] PUT `/api/v1/users/{id}`

### ✅ Timesheet Service:
- [ ] POST `/api/v1/timesheets/clock-in`
- [ ] POST `/api/v1/timesheets/clock-out`
- [ ] GET `/api/v1/timesheets/history`
- [ ] GET `/api/v1/timesheets/report`

---

## 🔧 **Ferramentas de Teste Profissionais**

### 1. Newman (Postman CLI)
```bash
# Instalar
npm install -g newman

# Executar coleção
newman run blockchain-service-postman-collection.json
```

### 2. JMeter (Testes de Carga)
- Baixe: https://jmeter.apache.org/
- Crie planos de teste
- Execute testes de performance

### 3. Selenium (Testes E2E)
- Para testar via interface web
- Automação completa do fluxo

---

## 📝 **Script de Teste Automatizado**

Vou criar um script PowerShell para testar tudo de uma vez:

```powershell
# Salve como: testar-apis.ps1

Write-Host "🧪 Testando APIs do Shiftly..." -ForegroundColor Green

$services = @(
    @{Name="Auth"; Port=8081},
    @{Name="Blockchain"; Port=8082},
    @{Name="Timesheet"; Port=8083},
    @{Name="AI"; Port=8084},
    @{Name="Geolocation"; Port=8086},
    @{Name="Notification"; Port=8087},
    @{Name="Reports"; Port=8088}
)

foreach ($service in $services) {
    Write-Host "`nTestando $($service.Name) Service..." -ForegroundColor Yellow
    try {
        $response = Invoke-RestMethod -Uri "http://localhost:$($service.Port)/actuator/health" -TimeoutSec 2
        if ($response.status -eq "UP") {
            Write-Host "✅ $($service.Name) está UP!" -ForegroundColor Green
        }
    }
    catch {
        Write-Host "❌ $($service.Name) não está rodando" -ForegroundColor Red
    }
}

Write-Host "`n🎉 Teste concluído!" -ForegroundColor Green
```

**Execute:**
```powershell
.\testar-apis.ps1
```

---

## 🎓 **Resumo: Melhor Forma de Testar**

### 🏆 **RECOMENDAÇÃO #1: Swagger UI**

**Por quê?**
- ✅ Mais fácil
- ✅ Visual
- ✅ Não precisa instalar nada
- ✅ Documentação incluída

**Como:**
1. Execute: `cd blockchain-service && mvn spring-boot:run`
2. Abra: http://localhost:8082/swagger-ui.html
3. Clique, teste, veja resultados!

---

### 🥈 **RECOMENDAÇÃO #2: Postman**

**Por quê?**
- ✅ Salvar coleções
- ✅ Compartilhar testes
- ✅ Automatizar testes
- ✅ Testar autenticação complexa

**Como:**
1. Instale o Postman
2. Importe: `blockchain-service-postman-collection.json`
3. Clique em Send!

---

## ❓ **Perguntas Frequentes**

### P: Quantos serviços preciso rodar?
**R:** Comece com 1 (blockchain-service). Depois adicione mais conforme necessário.

### P: Qual o melhor serviço para testar primeiro?
**R:** blockchain-service - não precisa de banco e está 100% funcional.

### P: Preciso rodar todos ao mesmo tempo?
**R:** Não! Cada serviço é independente. Teste um por vez.

### P: Como sei se o serviço está rodando?
**R:** Veja "Started [NomeDoServico]Application" no console ou acesse `/actuator/health`

### P: Posso usar Thunder Client no VS Code?
**R:** Sim! É uma alternativa ao Postman que funciona dentro do VS Code.

---

## 🎉 **Comece Agora!**

### Teste em 3 passos:

```bash
# 1. Execute o serviço
cd blockchain-service
mvn spring-boot:run

# 2. Aguarde iniciar (veja "Started..." no console)

# 3. Abra o Swagger
```
**Navegador:** http://localhost:8082/swagger-ui.html

**Clique em qualquer endpoint → Try it out → Execute → Veja o resultado!**

---

**📚 Documentação Relacionada:**
- [GUIA_EXECUCAO.md](GUIA_EXECUCAO.md) - Como executar serviços
- [TESTE_API_BLOCKCHAIN.md](TESTE_API_BLOCKCHAIN.md) - Detalhes do Blockchain
- [SERVICOS_RECOMENDADOS.md](SERVICOS_RECOMENDADOS.md) - Qual serviço usar

---

**🚀 Boa sorte testando!**







