# 🎨 Guia Visual - Shiftly Pro Frontend

## 📱 Telas do Sistema

### 1. Tela de Login
```
┌─────────────────────────────────────┐
│                                     │
│         🏢 SHIFTLY PRO              │
│      Sistema de Ponto Inteligente  │
│                                     │
│   ┌─────────────────────────────┐  │
│   │ 📧 Email                    │  │
│   │ admin@shiftly.com           │  │
│   └─────────────────────────────┘  │
│                                     │
│   ┌─────────────────────────────┐  │
│   │ 🔒 Senha                    │  │
│   │ ••••••••                    │  │
│   └─────────────────────────────┘  │
│                                     │
│   ┌─────────────────────────────┐  │
│   │       🚀 ENTRAR             │  │
│   └─────────────────────────────┘  │
│                                     │
│        Não tem conta? Cadastre-se   │
│                                     │
└─────────────────────────────────────┘
```

---

### 2. Dashboard Principal
```
┌──────────────────────────────────────────────────────────────┐
│ 🏢 Shiftly Pro    🏠 Dashboard  👥 Usuários  ⏰ Ponto  📊    │
│                                          [Admin] [Sair]       │
├──────────────────────────────────────────────────────────────┤
│                                                               │
│  📊 Dashboard Geral                      📅 06/10/2025       │
│                                                               │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │   150    │  │   120    │  │    15    │  │    15    │   │
│  │ Funcioná │  │  Ativos  │  │ Intervalo│  │ Ausentes │   │
│  │   rios   │  │   Hoje   │  │          │  │          │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
│                                                               │
│  ⏰ Registrar Ponto                                          │
│  ┌───────────┐ ┌───────────┐ ┌───────────┐ ┌───────────┐  │
│  │ 🟢 ENTRADA│ │ 🔴 SAÍDA  │ │☕ INÍCIO  │ │✅ FIM     │  │
│  │           │ │           │ │ INTERVALO │ │ INTERVALO │  │
│  └───────────┘ └───────────┘ └───────────┘ └───────────┘  │
│                                                               │
│  📋 Atividade Recente                                        │
│  ┌────────────────────────────────────────────────────────┐ │
│  │ • João Silva - Entrada - 08:00 - São Paulo             │ │
│  │ • Maria Santos - Saída - 17:30 - Rio de Janeiro        │ │
│  │ • Pedro Costa - Início Intervalo - 12:00 - Brasília    │ │
│  │ • Ana Oliveira - Fim Intervalo - 13:00 - Salvador      │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
│  📊 Departamentos                                            │
│  ┌────────────────────────────────────────────────────────┐ │
│  │ TI              28/30  ████████████████░░               │ │
│  │ RH              20/25  ████████████████░░░              │ │
│  │ Vendas          35/40  ███████████████░░░               │ │
│  │ Financeiro      15/20  ██████████████░░░░               │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
└──────────────────────────────────────────────────────────────┘
```

---

### 3. Tela de Usuários
```
┌──────────────────────────────────────────────────────────────┐
│ 🏢 Shiftly Pro    🏠 Dashboard  👥 Usuários  ⏰ Ponto  📊    │
│                                          [Admin] [Sair]       │
├──────────────────────────────────────────────────────────────┤
│                                                               │
│  👥 Gestão de Usuários                [+ Novo Usuário]       │
│                                                               │
│  🔍 [Buscar usuário...]                    Filtrar: [Todos▾]│
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │ ID │ Nome          │ Email              │ Cargo    │ ⚙️ │ │
│  ├────────────────────────────────────────────────────────│ │
│  │ 1  │ João Silva    │ joao@shiftly.com   │ ADMIN    │✏️🗑│ │
│  │ 2  │ Maria Santos  │ maria@shiftly.com  │ EMPLOYEE │✏️🗑│ │
│  │ 3  │ Pedro Costa   │ pedro@shiftly.com  │ MANAGER  │✏️🗑│ │
│  │ 4  │ Ana Oliveira  │ ana@shiftly.com    │ EMPLOYEE │✏️🗑│ │
│  │ 5  │ Carlos Souza  │ carlos@shiftly.com │ EMPLOYEE │✏️🗑│ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
│  ← 1 2 3 4 5 →                          Total: 150 usuários │
│                                                               │
└──────────────────────────────────────────────────────────────┘
```

---

### 4. Tela de Ponto (Histórico)
```
┌──────────────────────────────────────────────────────────────┐
│ 🏢 Shiftly Pro    🏠 Dashboard  👥 Usuários  ⏰ Ponto  📊    │
│                                          [Admin] [Sair]       │
├──────────────────────────────────────────────────────────────┤
│                                                               │
│  ⏰ Meus Registros de Ponto                                  │
│                                                               │
│  📅 [Hoje ▾]  📍 [Todos os locais ▾]  📥 Exportar           │
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │ Data/Hora     │ Tipo      │ Local          │ Status    │ │
│  ├────────────────────────────────────────────────────────│ │
│  │ 06/10 08:00  │ 🟢 ENTRADA │ São Paulo - SP │ ✅ OK     │ │
│  │ 06/10 12:00  │ ☕ PAUSA   │ São Paulo - SP │ ✅ OK     │ │
│  │ 06/10 13:00  │ ✅ RETORNO │ São Paulo - SP │ ✅ OK     │ │
│  │ 06/10 17:30  │ 🔴 SAÍDA   │ São Paulo - SP │ ✅ OK     │ │
│  ├────────────────────────────────────────────────────────│ │
│  │ 05/10 08:15  │ 🟢 ENTRADA │ São Paulo - SP │ ⚠️ ATRASO│ │
│  │ 05/10 12:00  │ ☕ PAUSA   │ São Paulo - SP │ ✅ OK     │ │
│  │ 05/10 13:00  │ ✅ RETORNO │ São Paulo - SP │ ✅ OK     │ │
│  │ 05/10 18:00  │ 🔴 SAÍDA   │ São Paulo - SP │ ✅ OK     │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
│  📊 Total de horas: 16:30                                    │
│                                                               │
└──────────────────────────────────────────────────────────────┘
```

---

### 5. Tela de Relatórios
```
┌──────────────────────────────────────────────────────────────┐
│ 🏢 Shiftly Pro    🏠 Dashboard  👥 Usuários  ⏰ Ponto  📊    │
│                                          [Admin] [Sair]       │
├──────────────────────────────────────────────────────────────┤
│                                                               │
│  📊 Relatórios                                               │
│                                                               │
│  ┌─────────────────┐  ┌─────────────────┐                  │
│  │ Tipo Relatório  │  │ Período         │                  │
│  │ [Mensal    ▾]   │  │ [Outubro/2025▾] │                  │
│  └─────────────────┘  └─────────────────┘                  │
│                                                               │
│  ┌────────────────────────────────────────────────────────┐ │
│  │                                                         │ │
│  │  📈 Horas Trabalhadas - Outubro 2025                   │ │
│  │                                                         │ │
│  │  Total: 3.520 horas                                    │ │
│  │  Média por funcionário: 23,5 horas/semana             │ │
│  │  Horas extras: 245 horas                               │ │
│  │                                                         │ │
│  │  ┌─────────────────────────────────────────────────┐  │ │
│  │  │         Horas por Semana                        │  │ │
│  │  │  █                                              │  │ │
│  │  │  █     █                                        │  │ │
│  │  │  █     █     █                                  │  │ │
│  │  │  █     █     █     █                            │  │ │
│  │  │ S1    S2    S3    S4                           │  │ │
│  │  └─────────────────────────────────────────────────┘  │ │
│  │                                                         │ │
│  └────────────────────────────────────────────────────────┘ │
│                                                               │
│  [📥 Exportar PDF]  [📥 Exportar Excel]  [📥 Exportar CSV]  │
│                                                               │
└──────────────────────────────────────────────────────────────┘
```

---

## 🎨 Paleta de Cores

### Cores Principais
```css
/* Primárias */
--primary:    #4F46E5;  /* Índigo */
--secondary:  #06B6D4;  /* Ciano */

/* Status */
--success:    #10B981;  /* Verde */
--warning:    #F59E0B;  /* Amarelo */
--danger:     #EF4444;  /* Vermelho */
--info:       #3B82F6;  /* Azul */

/* Neutros */
--dark:       #1F2937;  /* Cinza escuro */
--gray:       #6B7280;  /* Cinza médio */
--light:      #F3F4F6;  /* Cinza claro */
--white:      #FFFFFF;  /* Branco */

/* Ponto */
--entry:      #10B981;  /* Verde - Entrada */
--exit:       #EF4444;  /* Vermelho - Saída */
--break:      #F59E0B;  /* Amarelo - Intervalo */
```

### Aplicação
```css
/* Botão Entrada */
.btn-entry {
  background: var(--entry);
  color: white;
}

/* Botão Saída */
.btn-exit {
  background: var(--exit);
  color: white;
}

/* Botão Intervalo */
.btn-break {
  background: var(--break);
  color: white;
}

/* Card */
.card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
  padding: 20px;
}
```

---

## 📱 Responsividade

### Desktop (> 1024px)
```
┌────────────────────────────────────┐
│  Header                            │
├─────────┬──────────────────────────┤
│ Sidebar │                          │
│         │      Content             │
│  Menu   │                          │
│         │                          │
└─────────┴──────────────────────────┘
```

### Tablet (768px - 1024px)
```
┌────────────────────────────────────┐
│  Header         [☰]                │
├────────────────────────────────────┤
│                                    │
│          Content                   │
│                                    │
└────────────────────────────────────┘
```

### Mobile (< 768px)
```
┌──────────────┐
│ Header  [☰]  │
├──────────────┤
│              │
│   Content    │
│              │
│              │
├──────────────┤
│ Bottom Nav   │
└──────────────┘
```

---

## 🎯 Componentes Visuais

### Cards de Estatística
```
┌────────────────┐
│   150          │  <- Número grande
│   Total        │  <- Label
│   Funcionários │  <- Descrição
└────────────────┘
```

### Botão de Ação
```
┌────────────────────┐
│  🟢  ENTRADA       │  <- Ícone + Texto
└────────────────────┘
```

### Tabela
```
┌──────┬─────────┬────────┐
│ Nome │ Cargo   │ Ações  │  <- Header
├──────┼─────────┼────────┤
│ João │ Admin   │ ✏️ 🗑  │  <- Row
└──────┴─────────┴────────┘
```

### Status Badge
```
[✅ OK]      <- Verde
[⚠️ ATRASO]  <- Amarelo
[❌ FALTA]   <- Vermelho
```

---

## 🚀 Animações Simples

### Hover nos Botões
```css
button {
  transition: all 0.3s ease;
}

button:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 8px rgba(0,0,0,0.2);
}
```

### Loading Spinner
```css
@keyframes spin {
  to { transform: rotate(360deg); }
}

.spinner {
  animation: spin 1s linear infinite;
}
```

### Fade In
```css
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}

.fade-in {
  animation: fadeIn 0.5s ease-in;
}
```

---

## 📊 Ícones Recomendados

### Emojis (Simples)
- 🏠 Home
- 👥 Usuários
- ⏰ Ponto
- 📊 Dashboard
- 📈 Relatórios
- ⚙️ Configurações
- 🔔 Notificações
- 🚪 Sair

### Libraries
- **React Icons**: `npm install react-icons`
- **Font Awesome**: `npm install @fortawesome/fontawesome-free`
- **Material Icons**: Já vem com Material-UI

---

## ✅ Checklist Visual

- [ ] Logo do sistema
- [ ] Paleta de cores definida
- [ ] Tipografia consistente
- [ ] Botões padronizados
- [ ] Cards com sombra sutil
- [ ] Feedback visual (hover, active)
- [ ] Estados de loading
- [ ] Mensagens de erro/sucesso
- [ ] Ícones consistentes
- [ ] Espaçamentos uniformes

---

## 💡 Dicas de UI/UX

1. **Contraste**: Texto escuro em fundo claro
2. **Espaçamento**: Use múltiplos de 4px ou 8px
3. **Hierarquia**: Tamanhos de fonte variados
4. **Feedback**: Sempre mostre loading/sucesso/erro
5. **Acessibilidade**: Teste com teclado
6. **Responsivo**: Mobile-first
7. **Consistência**: Mesmos componentes em todo lugar
8. **Performance**: Lazy loading de imagens

---

**Use este guia como referência visual ao desenvolver o frontend! 🎨**






