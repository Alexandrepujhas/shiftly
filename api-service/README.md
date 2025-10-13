# 🚀 API Service - Shiftly Pro

API principal do sistema de ponto inteligente Shiftly Pro.

## 📋 Descrição

Este é o serviço agregador que fornece endpoints REST para:
- ✅ Autenticação de usuários
- ⏰ Registro de ponto
- 📊 Histórico de registros
- 💻 Status do sistema

## 🏃 Como Rodar

### Opção 1: Script Automatizado (Windows)
```cmd
RUN.bat
```

### Opção 2: Maven
```bash
# Compilar
mvn clean package -DskipTests

# Rodar
mvn spring-boot:run
```

### Opção 3: JAR Executável
```bash
# Compilar
mvn clean package -DskipTests

# Executar
java -jar target/api-service-1.0.0.jar
```

## 🌐 Endpoints Disponíveis

### Home
- **GET** `/` - Informações da API
- **GET** `/health` - Status de saúde

### Autenticação
- **POST** `/api/v1/auth/login` - Login de usuário
- **POST** `/api/v1/auth/register` - Registro de usuário
- **GET** `/api/v1/auth/me` - Informações do usuário logado

### Timesheet (Ponto)
- **POST** `/api/v1/timesheet/punch` - Registrar ponto
- **GET** `/api/v1/timesheet/history` - Histórico de registros
- **GET** `/api/v1/timesheet/status` - Status atual

## 📚 Documentação

Após iniciar o serviço, acesse:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 🧪 Testando a API

### Teste de Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@shiftly.com","password":"admin123"}'
```

### Teste de Registro de Ponto
```bash
curl -X POST http://localhost:8080/api/v1/timesheet/punch \
  -H "Content-Type: application/json" \
  -d '{
    "punchType": "ENTRY",
    "location": {
      "latitude": -23.5505,
      "longitude": -46.6333
    }
  }'
```

### Teste de Histórico
```bash
curl http://localhost:8080/api/v1/timesheet/history
```

## 🔧 Configuração

### Porta
O serviço roda na porta **8080** por padrão. Para alterar, edite `src/main/resources/application.yml`:

```yaml
server:
  port: 8080  # Altere aqui
```

### Banco de Dados
Atualmente o serviço está configurado para rodar **sem banco de dados** (modo standalone) para facilitar testes. 

Para habilitar o banco de dados PostgreSQL:
1. Descomente as dependências no `pom.xml`
2. Configure as propriedades de conexão no `application.yml`

## 📦 Dependências Principais

- **Spring Boot 3.2.0** - Framework web
- **Spring Web** - APIs REST
- **Spring Actuator** - Monitoramento
- **SpringDoc OpenAPI** - Documentação Swagger
- **Spring Validation** - Validação de dados

## ✅ Status

- ✅ Compilação funcionando
- ✅ Endpoints REST operacionais
- ✅ Documentação Swagger configurada
- ✅ Modo standalone (sem dependências externas)
- ✅ Pronto para desenvolvimento

## 🐛 Troubleshooting

### Porta já em uso
Se a porta 8080 já estiver em uso, altere no `application.yml` ou:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8090"
```

### Erro de compilação
```bash
mvn clean install -U
```

## 📞 Suporte

Para mais informações, consulte a [documentação principal](../README.md) do projeto.

---

**Shiftly Pro** - Sistema de Ponto Inteligente 🚀






