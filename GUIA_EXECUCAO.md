# 🚀 Guia de Execução - Shiftly Pro

## 📋 Índice
1. [Pré-requisitos](#pré-requisitos)
2. [Arquitetura do Sistema](#arquitetura-do-sistema)
3. [Serviços Principais](#serviços-principais)
4. [Como Executar](#como-executar)
5. [Ordem de Inicialização](#ordem-de-inicialização)
6. [Portas dos Serviços](#portas-dos-serviços)
7. [Troubleshooting](#troubleshooting)

---

## 🔧 Pré-requisitos

### Software Necessário:
- **Java 17** ou superior
- **Maven 3.8+**
- **Docker** e **Docker Compose** (opcional, para infraestrutura)
- **PostgreSQL 15+** (ou usar Docker)
- **Redis 7+** (ou usar Docker)
- **Git**

### Verificar Instalações:
```bash
java -version        # Deve mostrar Java 17+
mvn -version         # Deve mostrar Maven 3.8+
docker --version     # Opcional
```

---

## 🏗️ Arquitetura do Sistema

```
┌─────────────────────────────────────────────────────────┐
│                    API Gateway (8080)                    │
├─────────────────────────────────────────────────────────┤
│                                                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │ Auth Service │  │  Timesheet   │  │   AI Service │ │
│  │   (8081)     │  │   Service    │  │    (8084)    │ │
│  │              │  │   (8083)     │  │              │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
│                                                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐ │
│  │  Blockchain  │  │  Facial Rec  │  │ Geolocation  │ │
│  │   Service    │  │   Service    │  │   Service    │ │
│  │   (8082)     │  │   (8085)     │  │   (8086)     │ │
│  └──────────────┘  └──────────────┘  └──────────────┘ │
│                                                          │
│  ┌──────────────┐  ┌──────────────┐                    │
│  │ Notification │  │   Reports    │                    │
│  │   Service    │  │   Service    │                    │
│  │   (8087)     │  │   (8088)     │                    │
│  └──────────────┘  └──────────────┘                    │
│                                                          │
└─────────────────────────────────────────────────────────┘
           │                     │
    ┌──────▼──────┐      ┌──────▼──────┐
    │  PostgreSQL │      │    Redis    │
    │   (5432)    │      │   (6379)    │
    └─────────────┘      └─────────────┘
```

---

## 🎯 Serviços Principais

### 1. **auth-service** (Porta 8081)
- **Função**: Autenticação e autorização
- **Tecnologias**: Spring Security, OAuth2, JWT
- **Banco de Dados**: PostgreSQL
- **Endpoints Principais**:
  - `/api/v1/auth/login` - Login
  - `/api/v1/auth/register` - Registro
  - `/api/v1/users/*` - Gerenciamento de usuários

### 2. **blockchain-service** (Porta 8082)
- **Função**: Registro imutável de dados
- **Tecnologias**: Hyperledger Fabric, Web3j
- **Endpoints Principais**:
  - `/api/v1/blockchain/record` - Registrar dados
  - `/api/v1/blockchain/verify/{id}` - Verificar integridade
  - `/api/v1/blockchain/health` - Status do serviço

### 3. **timesheet-service** (Porta 8083)
- **Função**: Registro de ponto eletrônico
- **Tecnologias**: Spring Data JPA, PostgreSQL
- **Banco de Dados**: PostgreSQL
- **Endpoints Principais**:
  - `/api/v1/timesheets/clock-in` - Registrar entrada
  - `/api/v1/timesheets/clock-out` - Registrar saída
  - `/api/v1/timesheets/history` - Histórico

### 4. **ai-service** (Porta 8084)
- **Função**: Análise preditiva e IA
- **Tecnologias**: Apache Spark ML, TensorFlow
- **Endpoints Principais**:
  - `/api/v1/ai/analyze` - Análise de comportamento
  - `/api/v1/ai/predict` - Predições

### 5. **facial-recognition-service** (Porta 8085)
- **Função**: Reconhecimento facial
- **Tecnologias**: OpenCV, TensorFlow
- **Endpoints Principais**:
  - `/api/v1/face/detect` - Detectar rosto
  - `/api/v1/face/verify` - Verificar identidade

### 6. **geolocation-service** (Porta 8086)
- **Função**: Geolocalização e geofencing
- **Tecnologias**: Hibernate Spatial, JTS
- **Banco de Dados**: PostgreSQL com PostGIS
- **Endpoints Principais**:
  - `/api/v1/location/verify` - Verificar localização
  - `/api/v1/location/history` - Histórico

### 7. **notification-service** (Porta 8087)
- **Função**: Envio de notificações
- **Tecnologias**: Spring Mail, Twilio, Firebase
- **Endpoints Principais**:
  - `/api/v1/notifications/send` - Enviar notificação
  - `/api/v1/notifications/email` - Enviar email

### 8. **reports-service** (Porta 8088)
- **Função**: Geração de relatórios
- **Tecnologias**: Apache POI, iText PDF
- **Endpoints Principais**:
  - `/api/v1/reports/generate` - Gerar relatório
  - `/api/v1/reports/export` - Exportar dados

### 9. **gateway-service** (Porta 8080)
- **Função**: API Gateway e roteamento
- **Tecnologias**: Spring Cloud Gateway
- **Endpoints**: Roteia para todos os serviços acima

### 10. **config-service** (Porta 8888)
- **Função**: Gerenciamento de configurações
- **Tecnologias**: Spring Cloud Config

---

## ▶️ Como Executar

### Opção 1: Executar Serviço Individual

#### 1. Compilar o Projeto
```bash
# Na raiz do projeto
mvn clean install -DskipTests
```

#### 2. Executar um Serviço Específico
```bash
# Exemplo: Executar o blockchain-service
cd blockchain-service
mvn spring-boot:run

# Ou executar o JAR compilado
java -jar target/blockchain-service-1.0.0.jar
```

#### 3. Executar Outros Serviços
```bash
# Auth Service
cd auth-service
mvn spring-boot:run

# Timesheet Service
cd timesheet-service
mvn spring-boot:run

# AI Service
cd ai-service
mvn spring-boot:run
```

### Opção 2: Usar Docker Compose

```bash
# Iniciar toda a infraestrutura
docker-compose up -d

# Parar todos os serviços
docker-compose down

# Ver logs
docker-compose logs -f [nome-do-servico]
```

### Opção 3: Executar via IDE (IntelliJ/Eclipse)

1. **Importar o projeto Maven**
2. **Abrir a classe principal** de cada serviço:
   - `AuthServiceApplication.java`
   - `BlockchainServiceApplication.java`
   - `TimesheetServiceApplication.java`
   - etc.
3. **Clicar com botão direito** → Run

---

## 📊 Ordem de Inicialização Recomendada

Para desenvolvimento local, inicie os serviços nesta ordem:

1. **Infraestrutura** (se usando Docker):
   ```bash
   docker-compose -f docker-compose.simple.yml up -d postgres redis
   ```

2. **Config Service** (8888) - primeiro
   ```bash
   cd config-service
   mvn spring-boot:run
   ```

3. **Auth Service** (8081) - segundo (gerencia autenticação)
   ```bash
   cd auth-service
   mvn spring-boot:run
   ```

4. **Serviços de Negócio** - em qualquer ordem:
   ```bash
   # Terminal 1
   cd blockchain-service && mvn spring-boot:run
   
   # Terminal 2
   cd timesheet-service && mvn spring-boot:run
   
   # Terminal 3
   cd ai-service && mvn spring-boot:run
   
   # Terminal 4
   cd geolocation-service && mvn spring-boot:run
   
   # Terminal 5
   cd notification-service && mvn spring-boot:run
   
   # Terminal 6
   cd reports-service && mvn spring-boot:run
   ```

5. **Gateway Service** (8080) - por último
   ```bash
   cd gateway-service
   mvn spring-boot:run
   ```

---

## 🔌 Portas dos Serviços

| Serviço              | Porta | URL                          | Swagger UI                               |
|---------------------|-------|------------------------------|------------------------------------------|
| Gateway             | 8080  | http://localhost:8080        | http://localhost:8080/swagger-ui.html    |
| Auth Service        | 8081  | http://localhost:8081        | http://localhost:8081/swagger-ui.html    |
| Blockchain Service  | 8082  | http://localhost:8082        | http://localhost:8082/swagger-ui.html    |
| Timesheet Service   | 8083  | http://localhost:8083        | http://localhost:8083/swagger-ui.html    |
| AI Service          | 8084  | http://localhost:8084        | http://localhost:8084/swagger-ui.html    |
| Facial Recognition  | 8085  | http://localhost:8085        | http://localhost:8085/swagger-ui.html    |
| Geolocation Service | 8086  | http://localhost:8086        | http://localhost:8086/swagger-ui.html    |
| Notification Service| 8087  | http://localhost:8087        | http://localhost:8087/swagger-ui.html    |
| Reports Service     | 8088  | http://localhost:8088        | http://localhost:8088/swagger-ui.html    |
| Config Service      | 8888  | http://localhost:8888        | -                                        |
| PostgreSQL          | 5432  | localhost:5432               | -                                        |
| Redis               | 6379  | localhost:6379               | -                                        |

---

## 🛠️ Troubleshooting

### Problema: Porta já em uso
```bash
# Windows
netstat -ano | findstr :8082
taskkill /PID [PID] /F

# Linux/Mac
lsof -ti:8082 | xargs kill -9
```

### Problema: Erro de compilação Maven
```bash
# Limpar e recompilar
mvn clean install -DskipTests -U

# Atualizar dependências
mvn dependency:purge-local-repository
```

### Problema: Banco de dados não conecta
1. Verificar se PostgreSQL está rodando
2. Verificar credenciais em `application.yml`
3. Criar banco manualmente:
```sql
CREATE DATABASE shiftly_auth;
CREATE DATABASE shiftly_timesheet;
CREATE DATABASE shiftly_geolocation;
```

### Problema: Erro de memória
```bash
# Aumentar memória da JVM
export MAVEN_OPTS="-Xmx2048m -XX:MaxPermSize=512m"
mvn spring-boot:run
```

### Problema: Dependências não baixam
```bash
# Limpar cache do Maven
rm -rf ~/.m2/repository
mvn clean install
```

---

## 📝 Configurações de Desenvolvimento

### application.yml Local

Cada serviço pode ter seu próprio `application-local.yml`:

```yaml
spring:
  profiles:
    active: local
  datasource:
    url: jdbc:postgresql://localhost:5432/shiftly_db
    username: postgres
    password: postgres
  redis:
    host: localhost
    port: 6379

server:
  port: 8081

logging:
  level:
    com.shiftly: DEBUG
```

Para usar: `mvn spring-boot:run -Dspring-boot.run.profiles=local`

---

## 🧪 Testando os Serviços

### Health Check
```bash
# Verificar se o serviço está rodando
curl http://localhost:8082/actuator/health

# Ver todas as métricas
curl http://localhost:8082/actuator
```

### Swagger UI
Acesse a documentação interativa:
```
http://localhost:8082/swagger-ui.html
```

### Teste com Postman
Importe as coleções criadas:
- `blockchain-service-postman-collection.json`

---

## 📚 Próximos Passos

1. ✅ Configure as variáveis de ambiente
2. ✅ Inicie o banco de dados (PostgreSQL + Redis)
3. ✅ Execute os serviços na ordem recomendada
4. ✅ Acesse o Swagger UI para testar
5. ✅ Verifique os logs em `logs/shiftly-pro.log`

---

**🎉 Sistema pronto para desenvolvimento!**







