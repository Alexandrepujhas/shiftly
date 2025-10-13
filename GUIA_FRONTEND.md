# 🎨 Guia Completo para o Frontend - Shiftly Pro

## 🚀 Início Rápido

O backend está pronto e rodando em `http://localhost:8080`! Agora você pode começar o frontend.

---

## 📚 Stack Recomendada

### Opção 1: React (Recomendado)
```bash
npx create-react-app shiftly-frontend
cd shiftly-frontend
npm install axios react-router-dom
npm start
```

### Opção 2: Next.js
```bash
npx create-next-app@latest shiftly-frontend
cd shiftly-frontend
npm install axios
npm run dev
```

### Opção 3: Vue.js
```bash
npm create vue@latest shiftly-frontend
cd shiftly-frontend
npm install axios vue-router
npm run dev
```

---

## 🏗️ Estrutura do Projeto (React)

```
shiftly-frontend/
├── public/
├── src/
│   ├── components/
│   │   ├── Auth/
│   │   │   ├── Login.jsx
│   │   │   └── Register.jsx
│   │   ├── Dashboard/
│   │   │   ├── Dashboard.jsx
│   │   │   ├── Stats.jsx
│   │   │   └── RecentActivity.jsx
│   │   ├── Timesheet/
│   │   │   ├── PunchClock.jsx
│   │   │   ├── History.jsx
│   │   │   └── Status.jsx
│   │   ├── Users/
│   │   │   ├── UserList.jsx
│   │   │   ├── UserForm.jsx
│   │   │   └── UserDetail.jsx
│   │   └── Layout/
│   │       ├── Header.jsx
│   │       ├── Sidebar.jsx
│   │       └── Footer.jsx
│   ├── services/
│   │   ├── api.js
│   │   ├── authService.js
│   │   ├── userService.js
│   │   └── timesheetService.js
│   ├── contexts/
│   │   └── AuthContext.jsx
│   ├── pages/
│   │   ├── LoginPage.jsx
│   │   ├── DashboardPage.jsx
│   │   ├── UsersPage.jsx
│   │   ├── TimesheetPage.jsx
│   │   └── ReportsPage.jsx
│   ├── utils/
│   │   ├── constants.js
│   │   └── helpers.js
│   ├── App.jsx
│   └── index.js
└── package.json
```

---

## 🔧 Configuração Inicial

### 1. Criar serviço de API (`src/services/api.js`)

```javascript
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Interceptor para adicionar token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Interceptor para tratar erros
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

export default api;
```

---

### 2. Serviço de Autenticação (`src/services/authService.js`)

```javascript
import api from './api';

export const authService = {
  login: async (email, password) => {
    const response = await api.post('/api/v1/auth/login', { email, password });
    
    if (response.data.success) {
      localStorage.setItem('token', response.data.token);
      localStorage.setItem('user', JSON.stringify(response.data.user));
    }
    
    return response.data;
  },

  register: async (userData) => {
    const response = await api.post('/api/v1/auth/register', userData);
    return response.data;
  },

  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  },

  getCurrentUser: () => {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user) : null;
  },

  isAuthenticated: () => {
    return !!localStorage.getItem('token');
  },
};
```

---

### 3. Serviço de Usuários (`src/services/userService.js`)

```javascript
import api from './api';

export const userService = {
  getAll: async (page = 1, size = 10) => {
    const response = await api.get(`/api/v1/users?page=${page}&size=${size}`);
    return response.data;
  },

  getById: async (id) => {
    const response = await api.get(`/api/v1/users/${id}`);
    return response.data;
  },

  create: async (userData) => {
    const response = await api.post('/api/v1/users', userData);
    return response.data;
  },

  update: async (id, userData) => {
    const response = await api.put(`/api/v1/users/${id}`, userData);
    return response.data;
  },

  delete: async (id) => {
    const response = await api.delete(`/api/v1/users/${id}`);
    return response.data;
  },
};
```

---

### 4. Serviço de Ponto (`src/services/timesheetService.js`)

```javascript
import api from './api';

export const timesheetService = {
  punch: async (punchType) => {
    return new Promise((resolve, reject) => {
      navigator.geolocation.getCurrentPosition(
        async (position) => {
          try {
            const response = await api.post('/api/v1/timesheet/punch', {
              punchType,
              location: {
                latitude: position.coords.latitude,
                longitude: position.coords.longitude,
              },
            });
            resolve(response.data);
          } catch (error) {
            reject(error);
          }
        },
        (error) => {
          reject(new Error('Não foi possível obter a localização'));
        }
      );
    });
  },

  getHistory: async (page = 1, size = 10) => {
    const response = await api.get(`/api/v1/timesheet/history?page=${page}&size=${size}`);
    return response.data;
  },

  getStatus: async () => {
    const response = await api.get('/api/v1/timesheet/status');
    return response.data;
  },
};
```

---

### 5. Context de Autenticação (`src/contexts/AuthContext.jsx`)

```javascript
import React, { createContext, useState, useContext, useEffect } from 'react';
import { authService } from '../services/authService';

const AuthContext = createContext();

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
};

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const currentUser = authService.getCurrentUser();
    setUser(currentUser);
    setLoading(false);
  }, []);

  const login = async (email, password) => {
    const result = await authService.login(email, password);
    if (result.success) {
      setUser(result.user);
    }
    return result;
  };

  const logout = () => {
    authService.logout();
    setUser(null);
  };

  const value = {
    user,
    login,
    logout,
    isAuthenticated: authService.isAuthenticated(),
  };

  return (
    <AuthContext.Provider value={value}>
      {!loading && children}
    </AuthContext.Provider>
  );
};
```

---

## 📄 Componentes Principais

### Login (`src/components/Auth/Login.jsx`)

```javascript
import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../contexts/AuthContext';

const Login = () => {
  const [email, setEmail] = useState('admin@shiftly.com');
  const [password, setPassword] = useState('admin123');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      const result = await login(email, password);
      if (result.success) {
        navigate('/dashboard');
      } else {
        setError(result.message);
      }
    } catch (err) {
      setError('Erro ao fazer login. Tente novamente.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="login-container">
      <h2>Shiftly Pro - Login</h2>
      <form onSubmit={handleSubmit}>
        <div>
          <label>Email:</label>
          <input
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </div>
        <div>
          <label>Senha:</label>
          <input
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
        </div>
        {error && <div className="error">{error}</div>}
        <button type="submit" disabled={loading}>
          {loading ? 'Entrando...' : 'Entrar'}
        </button>
      </form>
    </div>
  );
};

export default Login;
```

---

### Dashboard (`src/components/Dashboard/Dashboard.jsx`)

```javascript
import React, { useState, useEffect } from 'react';
import api from '../../services/api';

const Dashboard = () => {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchStats();
  }, []);

  const fetchStats = async () => {
    try {
      const response = await api.get('/api/v1/dashboard/stats');
      if (response.data.success) {
        setStats(response.data.data);
      }
    } catch (error) {
      console.error('Erro ao carregar estatísticas:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <div>Carregando...</div>;

  return (
    <div className="dashboard">
      <h1>Dashboard</h1>
      
      <div className="stats-grid">
        <div className="stat-card">
          <h3>Total de Funcionários</h3>
          <p>{stats?.totalEmployees || 0}</p>
        </div>
        
        <div className="stat-card">
          <h3>Ativos Hoje</h3>
          <p>{stats?.activeToday || 0}</p>
        </div>
        
        <div className="stat-card">
          <h3>Em Intervalo</h3>
          <p>{stats?.onBreak || 0}</p>
        </div>
        
        <div className="stat-card">
          <h3>Ausentes</h3>
          <p>{stats?.absent || 0}</p>
        </div>
      </div>

      <div className="departments">
        <h2>Departamentos</h2>
        {stats?.departments?.map((dept, index) => (
          <div key={index} className="department-item">
            <span>{dept.name}</span>
            <span>{dept.present}/{dept.employees}</span>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Dashboard;
```

---

### Registrar Ponto (`src/components/Timesheet/PunchClock.jsx`)

```javascript
import React, { useState } from 'react';
import { timesheetService } from '../../services/timesheetService';

const PunchClock = () => {
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState('');

  const handlePunch = async (punchType) => {
    setLoading(true);
    setMessage('');

    try {
      const result = await timesheetService.punch(punchType);
      if (result.success) {
        setMessage(`✅ ${result.message}`);
      }
    } catch (error) {
      setMessage('❌ Erro ao registrar ponto');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="punch-clock">
      <h2>Registrar Ponto</h2>
      
      <div className="punch-buttons">
        <button 
          onClick={() => handlePunch('ENTRY')}
          disabled={loading}
          className="btn-entry"
        >
          🟢 Entrada
        </button>
        
        <button 
          onClick={() => handlePunch('EXIT')}
          disabled={loading}
          className="btn-exit"
        >
          🔴 Saída
        </button>
        
        <button 
          onClick={() => handlePunch('BREAK_START')}
          disabled={loading}
          className="btn-break"
        >
          ☕ Início Intervalo
        </button>
        
        <button 
          onClick={() => handlePunch('BREAK_END')}
          disabled={loading}
          className="btn-break-end"
        >
          ✅ Fim Intervalo
        </button>
      </div>

      {message && <div className="message">{message}</div>}
    </div>
  );
};

export default PunchClock;
```

---

## 🎨 Bibliotecas UI Recomendadas

### Material-UI
```bash
npm install @mui/material @emotion/react @emotion/styled
```

### Ant Design
```bash
npm install antd
```

### Tailwind CSS
```bash
npm install -D tailwindcss postcss autoprefixer
npx tailwindcss init -p
```

---

## 📱 Responsividade

Use CSS Grid e Flexbox:

```css
.dashboard {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  padding: 20px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

@media (max-width: 768px) {
  .dashboard {
    grid-template-columns: 1fr;
  }
}
```

---

## 🔒 Rotas Protegidas

```javascript
import { Navigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';

const PrivateRoute = ({ children }) => {
  const { isAuthenticated } = useAuth();
  return isAuthenticated ? children : <Navigate to="/login" />;
};

export default PrivateRoute;
```

**Uso no App.jsx:**
```javascript
<Route 
  path="/dashboard" 
  element={
    <PrivateRoute>
      <DashboardPage />
    </PrivateRoute>
  } 
/>
```

---

## 📊 Gráficos (Opcional)

### Chart.js
```bash
npm install chart.js react-chartjs-2
```

### Recharts
```bash
npm install recharts
```

---

## ✅ Checklist de Desenvolvimento

- [ ] Criar projeto React/Vue/Next
- [ ] Instalar dependências (axios, router)
- [ ] Configurar serviços de API
- [ ] Criar Context de autenticação
- [ ] Implementar tela de Login
- [ ] Implementar Dashboard
- [ ] Implementar registro de ponto
- [ ] Implementar lista de usuários
- [ ] Implementar relatórios
- [ ] Adicionar responsividade
- [ ] Testar integração com API
- [ ] Melhorar UI/UX

---

## 🚀 Comandos Rápidos

### Iniciar Backend
```bash
cd api-service
mvn spring-boot:run
```

### Iniciar Frontend (React)
```bash
cd shiftly-frontend
npm start
```

---

## 💡 Dicas

1. **Use variáveis de ambiente** para a URL da API
2. **Implemente loading states** em todas as requisições
3. **Adicione tratamento de erros** em todos os formulários
4. **Teste a geolocalização** do navegador
5. **Use localStorage** para persistir o login
6. **Implemente lazy loading** para melhor performance

---

## 📞 Endpoints Disponíveis

Consulte `API_DOCUMENTATION.md` para lista completa de endpoints.

**Base URL:** http://localhost:8080

**Principais rotas:**
- `POST /api/v1/auth/login`
- `GET /api/v1/users`
- `POST /api/v1/timesheet/punch`
- `GET /api/v1/dashboard/stats`

---

## 🎯 Próximo Passo

**COMECE AGORA:**
```bash
npx create-react-app shiftly-frontend
cd shiftly-frontend
npm install axios react-router-dom
code .
```

Copie os códigos acima e comece a desenvolver! 🚀






