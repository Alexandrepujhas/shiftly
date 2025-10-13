# 📚 Documentação da API - Shiftly Pro

## 🚀 Base URL
```
http://localhost:8080
```

## 📋 Índice
- [Autenticação](#autenticação)
- [Usuários](#usuários)
- [Ponto Eletrônico](#ponto-eletrônico)
- [Dashboard](#dashboard)
- [Relatórios](#relatórios)

---

## 🔐 Autenticação

### Login
```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "admin@shiftly.com",
  "password": "admin123"
}
```

**Resposta de Sucesso:**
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

### Registrar Usuário
```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@shiftly.com",
  "password": "senha123",
  "role": "EMPLOYEE"
}
```

### Obter Usuário Atual
```http
GET /api/v1/auth/me
Authorization: Bearer {token}
```

---

## 👥 Usuários

### Listar Todos os Usuários
```http
GET /api/v1/users?page=1&size=10
```

**Resposta:**
```json
{
  "success": true,
  "data": [
    {
      "id": "1",
      "name": "João Silva",
      "email": "joao.silva@shiftly.com",
      "role": "ADMIN",
      "active": true,
      "department": "TI"
    }
  ],
  "total": 5,
  "page": 1,
  "size": 10
}
```

### Obter Usuário por ID
```http
GET /api/v1/users/{id}
```

### Criar Usuário
```http
POST /api/v1/users
Content-Type: application/json

{
  "name": "Maria Santos",
  "email": "maria@shiftly.com",
  "role": "EMPLOYEE",
  "department": "RH",
  "phone": "(11) 98765-4321"
}
```

### Atualizar Usuário
```http
PUT /api/v1/users/{id}
Content-Type: application/json

{
  "name": "Maria Santos Silva",
  "department": "TI"
}
```

### Deletar Usuário
```http
DELETE /api/v1/users/{id}
```

---

## ⏰ Ponto Eletrônico

### Registrar Ponto
```http
POST /api/v1/timesheet/punch
Content-Type: application/json

{
  "punchType": "ENTRY",
  "location": {
    "latitude": -23.5505,
    "longitude": -46.6333
  }
}
```

**Tipos de Ponto:**
- `ENTRY` - Entrada
- `EXIT` - Saída
- `BREAK_START` - Início do intervalo
- `BREAK_END` - Fim do intervalo

**Resposta:**
```json
{
  "success": true,
  "message": "Ponto registrado com sucesso!",
  "punchId": "PUNCH-1234567890",
  "punchType": "ENTRY",
  "timestamp": "2025-10-06T13:30:00",
  "location": {
    "latitude": -23.5505,
    "longitude": -46.6333
  },
  "status": "APPROVED"
}
```

### Histórico de Pontos
```http
GET /api/v1/timesheet/history?page=1&size=10
```

### Status Atual
```http
GET /api/v1/timesheet/status
```

**Resposta:**
```json
{
  "success": true,
  "isWorking": true,
  "currentStatus": "WORKING",
  "workStartTime": "2025-10-06T08:00:00",
  "totalWorkTime": "05:30:00"
}
```

---

## 📊 Dashboard

### Estatísticas Gerais
```http
GET /api/v1/dashboard/stats
```

**Resposta:**
```json
{
  "success": true,
  "data": {
    "totalEmployees": 150,
    "activeToday": 120,
    "onBreak": 15,
    "absent": 15,
    "totalHoursToday": "950:30:00",
    "averageHoursPerEmployee": "7:55:00",
    "punchesPerHour": [
      {"hour": "8:00", "punches": 45},
      {"hour": "9:00", "punches": 12}
    ],
    "departments": [
      {"name": "TI", "employees": 30, "present": 28}
    ]
  }
}
```

### Atividade Recente
```http
GET /api/v1/dashboard/recent-activity
```

### Alertas
```http
GET /api/v1/dashboard/alerts
```

---

## 📈 Relatórios

### Relatório Mensal
```http
GET /api/v1/reports/monthly?month=10&year=2025
```

### Relatório Diário
```http
GET /api/v1/reports/daily?date=2025-10-06
```

### Exportar Relatório
```http
POST /api/v1/reports/export
Content-Type: application/json

{
  "format": "PDF",
  "type": "MONTHLY",
  "startDate": "2025-10-01",
  "endDate": "2025-10-31"
}
```

**Formatos disponíveis:** PDF, EXCEL, CSV

---

## 🏥 Health Check

### Status da Aplicação
```http
GET /health
```

```http
GET /actuator/health
```

---

## ⚠️ Códigos de Status

- `200` - Sucesso
- `400` - Requisição inválida
- `401` - Não autenticado
- `403` - Não autorizado
- `404` - Recurso não encontrado
- `500` - Erro interno do servidor

---

## 🔧 Exemplos com JavaScript (Fetch)

### Login
```javascript
const login = async (email, password) => {
  const response = await fetch('http://localhost:8080/api/v1/auth/login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ email, password }),
  });
  
  const data = await response.json();
  
  if (data.success) {
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify(data.user));
  }
  
  return data;
};
```

### Registrar Ponto
```javascript
const registerPunch = async (punchType) => {
  const token = localStorage.getItem('token');
  
  // Obter localização do navegador
  navigator.geolocation.getCurrentPosition(async (position) => {
    const response = await fetch('http://localhost:8080/api/v1/timesheet/punch', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${token}`,
      },
      body: JSON.stringify({
        punchType: punchType,
        location: {
          latitude: position.coords.latitude,
          longitude: position.coords.longitude,
        },
      }),
    });
    
    const data = await response.json();
    console.log('Ponto registrado:', data);
  });
};
```

### Listar Usuários
```javascript
const getUsers = async (page = 1, size = 10) => {
  const token = localStorage.getItem('token');
  
  const response = await fetch(
    `http://localhost:8080/api/v1/users?page=${page}&size=${size}`,
    {
      headers: {
        'Authorization': `Bearer ${token}`,
      },
    }
  );
  
  const data = await response.json();
  return data;
};
```

---

## 🌐 CORS

A API está configurada para aceitar requisições de:
- `http://localhost:*` (qualquer porta)
- `http://127.0.0.1:*`
- `https://localhost:*`
- `https://127.0.0.1:*`

---

## 📝 Notas Importantes

1. **Autenticação**: Atualmente os tokens são simulados. Em produção, serão tokens JWT reais.
2. **Dados**: Os dados retornados são mockados/simulados para desenvolvimento rápido do frontend.
3. **Validação**: Adicione validação no frontend antes de enviar requisições.
4. **Error Handling**: Sempre verifique `success: true/false` nas respostas.

---

## 🚀 Próximos Passos

1. Desenvolva o frontend consumindo esses endpoints
2. Quando o frontend estiver pronto, integraremos o banco de dados real
3. Implementaremos autenticação JWT real
4. Adicionaremos validações e regras de negócio

---

## 💡 Dúvidas?

Teste os endpoints usando:
- **Postman**: Importe a collection em `blockchain-service-postman-collection.json`
- **Swagger**: Acesse http://localhost:8080/swagger-ui.html
- **cURL**: Veja exemplos acima

**API está rodando em:** http://localhost:8080 ✅






