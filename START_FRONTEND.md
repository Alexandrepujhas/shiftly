# 🚀 START FRONTEND - Comandos Rápidos

## ✅ Pré-requisitos
- Backend rodando em http://localhost:8080
- Node.js instalado

---

## 🔥 INÍCIO RÁPIDO - COPIE E COLE

### 1. Criar Projeto React
```bash
npx create-react-app shiftly-frontend
cd shiftly-frontend
npm install axios react-router-dom
```

### 2. Estrutura de Pastas
```bash
mkdir -p src/services src/contexts src/pages src/components/Auth src/components/Dashboard src/components/Timesheet src/components/Users
```

### 3. Criar Arquivos Base

#### src/services/api.js
```bash
# Copiar de GUIA_FRONTEND.md seção "Configuração Inicial > 1. Criar serviço de API"
```

#### src/services/authService.js
```bash
# Copiar de GUIA_FRONTEND.md seção "2. Serviço de Autenticação"
```

#### src/contexts/AuthContext.jsx
```bash
# Copiar de GUIA_FRONTEND.md seção "5. Context de Autenticação"
```

### 4. Rodar
```bash
npm start
```

---

## 📋 Fluxo de Desenvolvimento

### Fase 1: Login (1-2 dias)
1. Criar `src/pages/LoginPage.jsx`
2. Copiar código da seção "Login" do GUIA_FRONTEND.md
3. Testar login com: `admin@shiftly.com` / `admin123`

### Fase 2: Dashboard (2-3 dias)
1. Criar `src/pages/DashboardPage.jsx`
2. Copiar código da seção "Dashboard"
3. Adicionar cards de estatísticas
4. Testar endpoint `/api/v1/dashboard/stats`

### Fase 3: Ponto Eletrônico (2 dias)
1. Criar `src/components/Timesheet/PunchClock.jsx`
2. Implementar botões: Entrada, Saída, Intervalo
3. Testar geolocalização
4. Criar histórico de pontos

### Fase 4: Usuários (2 dias)
1. Criar `src/pages/UsersPage.jsx`
2. Listar usuários
3. Criar/Editar formulários
4. CRUD completo

### Fase 5: Polimento (2-3 dias)
1. Melhorar UI/UX
2. Responsividade
3. Loading states
4. Tratamento de erros

---

## 🎯 Arquivos Prioritários

### Essenciais (FAZER PRIMEIRO)
1. `src/services/api.js` - Cliente HTTP
2. `src/services/authService.js` - Autenticação
3. `src/contexts/AuthContext.jsx` - Context
4. `src/pages/LoginPage.jsx` - Tela de login
5. `src/App.jsx` - Rotas

### Importantes (FAZER DEPOIS)
6. `src/pages/DashboardPage.jsx` - Dashboard
7. `src/components/Timesheet/PunchClock.jsx` - Registrar ponto
8. `src/services/timesheetService.js` - Serviço de ponto
9. `src/pages/UsersPage.jsx` - Gestão de usuários
10. `src/services/userService.js` - Serviço de usuários

### Opcionais (SE DER TEMPO)
11. Relatórios
12. Gráficos
13. Notificações
14. Perfil de usuário

---

## 💻 Código Mínimo Funcional

### App.jsx
```javascript
import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './contexts/AuthContext';
import LoginPage from './pages/LoginPage';
import DashboardPage from './pages/DashboardPage';

function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <Routes>
          <Route path="/login" element={<LoginPage />} />
          <Route path="/dashboard" element={<DashboardPage />} />
          <Route path="/" element={<LoginPage />} />
        </Routes>
      </BrowserRouter>
    </AuthProvider>
  );
}

export default App;
```

---

## 🧪 Testar Integração

### 1. Verificar Backend
```bash
curl http://localhost:8080/health
```

### 2. Testar Login
```javascript
// No console do navegador (F12)
fetch('http://localhost:8080/api/v1/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    email: 'admin@shiftly.com',
    password: 'admin123'
  })
})
.then(r => r.json())
.then(console.log)
```

### 3. Testar Dashboard
```javascript
fetch('http://localhost:8080/api/v1/dashboard/stats')
  .then(r => r.json())
  .then(console.log)
```

---

## 🎨 UI Frameworks (Escolha Um)

### Tailwind CSS (Recomendado)
```bash
npm install -D tailwindcss postcss autoprefixer
npx tailwindcss init -p
```

### Material-UI
```bash
npm install @mui/material @emotion/react @emotion/styled
```

### Ant Design
```bash
npm install antd
```

---

## 📱 Responsividade Básica

```css
/* src/App.css */
@media (max-width: 768px) {
  .dashboard-grid {
    grid-template-columns: 1fr;
  }
  
  .sidebar {
    display: none;
  }
}
```

---

## ⚠️ Problemas Comuns

### CORS Error
✅ **Já está resolvido** no backend

### Port 3000 já em uso
```bash
# Windows
npx kill-port 3000

# Ou mude a porta
PORT=3001 npm start
```

### API não responde
```bash
# Verificar se backend está rodando
curl http://localhost:8080/health
```

---

## 📚 Documentação Completa

- **API_DOCUMENTATION.md** - Todos os endpoints
- **GUIA_FRONTEND.md** - Guia completo com códigos
- **COMECE_AQUI_FRONTEND.md** - Overview geral

---

## ✅ Checklist Rápido

- [ ] Node.js instalado
- [ ] Backend rodando (porta 8080)
- [ ] Criar projeto React
- [ ] Instalar axios e react-router-dom
- [ ] Copiar serviços do GUIA_FRONTEND.md
- [ ] Criar tela de login
- [ ] Testar autenticação
- [ ] Criar dashboard
- [ ] Implementar ponto eletrônico

---

## 🚀 COMANDO ÚNICO (Windows PowerShell)

```powershell
npx create-react-app shiftly-frontend; cd shiftly-frontend; npm install axios react-router-dom; code .; npm start
```

---

## 🎯 Objetivo: 10 Dias

| Dia | Tarefa | Status |
|-----|--------|--------|
| 1-2 | Setup + Login | ⏳ |
| 3-4 | Dashboard + Ponto | ⏳ |
| 5-6 | Usuários + CRUD | ⏳ |
| 7-8 | UI/UX + Responsividade | ⏳ |
| 9-10 | Testes + Deploy | ⏳ |

---

## 💪 VOCÊ CONSEGUE!

**Backend: ✅ PRONTO**  
**Frontend: ⏳ COMECE AGORA!**

```bash
npx create-react-app shiftly-frontend
```

**GO! GO! GO! 🚀🚀🚀**






