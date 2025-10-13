# 🎯 Setup Inicial - Shiftly Pro

Este guia vai te ajudar a configurar o projeto do zero para começar a trabalhar.

---

## ✅ Checklist de Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- [ ] **Java 17 ou superior**
  ```bash
  java -version  # Deve mostrar 17 ou superior
  ```

- [ ] **Maven 3.8+**
  ```bash
  mvn -version
  ```

- [ ] **Git**
  ```bash
  git --version
  ```

- [ ] **Docker** (opcional, mas recomendado)
  ```bash
  docker --version
  docker-compose --version
  ```

- [ ] **IDE** (IntelliJ IDEA, Eclipse ou VS Code com extensões Java)

---

## 📥 1. Clonar o Repositório

```bash
# Via HTTPS
git clone https://github.com/seu-usuario/SHIFTLY.git
cd SHIFTLY

# Ou via SSH
git clone git@github.com:seu-usuario/SHIFTLY.git
cd SHIFTLY
```

---

## 🔨 2. Compilar o Projeto

```bash
# Na raiz do projeto
mvn clean install -DskipTests
```

**Tempo estimado**: 5-10 minutos (primeira vez)

**O que esse comando faz?**
- Baixa todas as dependências Maven
- Compila todos os módulos
- Gera os arquivos `.jar`
- Pula os testes para ser mais rápido

---

## 🗄️ 3. Configurar Banco de Dados

### Opção A: Usar Docker (Recomendado)

```bash
# Iniciar PostgreSQL e Redis
docker-compose -f docker-compose.simple.yml up -d postgres redis

# Verificar se estão rodando
docker ps
```

### Opção B: Instalação Local

#### PostgreSQL
1. Baixe e instale PostgreSQL 15+
2. Crie os bancos de dados:

```sql
-- Conecte ao PostgreSQL e execute:
CREATE DATABASE shiftly_auth;
CREATE DATABASE shiftly_timesheet;
CREATE DATABASE shiftly_geolocation;
CREATE DATABASE shiftly_ai;
CREATE DATABASE shiftly_notifications;
CREATE DATABASE shiftly_reports;

-- Criar usuário (opcional)
CREATE USER shiftly WITH PASSWORD 'shiftly123';
GRANT ALL PRIVILEGES ON DATABASE shiftly_auth TO shiftly;
GRANT ALL PRIVILEGES ON DATABASE shiftly_timesheet TO shiftly;
GRANT ALL PRIVILEGES ON DATABASE shiftly_geolocation TO shiftly;
GRANT ALL PRIVILEGES ON DATABASE shiftly_ai TO shiftly;
GRANT ALL PRIVILEGES ON DATABASE shiftly_notifications TO shiftly;
GRANT ALL PRIVILEGES ON DATABASE shiftly_reports TO shiftly;
```

#### Redis
1. Baixe e instale Redis
2. Inicie o servidor:
```bash
# Linux/Mac
redis-server

# Windows (via Chocolatey)
choco install redis-64
redis-server
```

---

## 🚀 4. Executar Seu Primeiro Serviço

Vamos começar com o **Blockchain Service** porque é o mais simples e não depende de banco de dados:

```bash
# Terminal 1: Blockchain Service
cd blockchain-service
mvn spring-boot:run
```

**Aguarde até ver**: `Started BlockchainServiceApplication in X seconds`

### Testar se está funcionando

Abra outro terminal e execute:

```bash
# Windows PowerShell
Invoke-WebRequest -Uri "http://localhost:8082/api/v1/blockchain/health" -UseBasicParsing

# Linux/Mac
curl http://localhost:8082/api/v1/blockchain/health
```

**Resposta esperada**:
```json
{
  "status": "UP",
  "service": "blockchain-service",
  "timestamp": 1696348800000
}
```

✅ **Parabéns! Seu primeiro serviço está rodando!**

---

## 🎓 5. Próximos Passos

### Executar Outros Serviços

Abra novos terminais para cada serviço:

```bash
# Terminal 2: Auth Service
cd auth-service
mvn spring-boot:run

# Terminal 3: Timesheet Service
cd timesheet-service
mvn spring-boot:run

# Terminal 4: AI Service
cd ai-service
mvn spring-boot:run
```

### Acessar Documentação Interativa

Cada serviço tem sua própria documentação Swagger:

- **Blockchain**: http://localhost:8082/swagger-ui.html
- **Auth**: http://localhost:8081/swagger-ui.html
- **Timesheet**: http://localhost:8083/swagger-ui.html
- **AI**: http://localhost:8084/swagger-ui.html

### Testar APIs com Postman

1. Abra o Postman
2. Importe a coleção: `blockchain-service-postman-collection.json`
3. Execute as requisições de exemplo

---

## 🐛 6. Troubleshooting Comum

### Problema: "Port already in use"

**Solução Windows**:
```powershell
# Descobrir o processo
netstat -ano | findstr :8082

# Matar o processo
taskkill /PID [número_do_PID] /F
```

**Solução Linux/Mac**:
```bash
# Descobrir e matar o processo
lsof -ti:8082 | xargs kill -9
```

### Problema: Erro ao compilar Maven

```bash
# Limpar cache do Maven e recompilar
mvn clean install -DskipTests -U

# Se ainda falhar, limpar repositório local
rm -rf ~/.m2/repository
mvn clean install
```

### Problema: Banco de dados não conecta

1. Verifique se PostgreSQL está rodando:
```bash
# Docker
docker ps | grep postgres

# Local
# Windows: verifique nos Serviços
# Linux/Mac: 
ps aux | grep postgres
```

2. Verifique as credenciais em `src/main/resources/application.yml`

3. Teste a conexão:
```bash
# Linux/Mac
psql -h localhost -U postgres -d shiftly_auth

# Windows (via pgAdmin ou linha de comando)
```

### Problema: Lombok não funciona na IDE

**IntelliJ IDEA**:
1. File → Settings → Plugins
2. Instale "Lombok"
3. File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors
4. Marque "Enable annotation processing"
5. Rebuild o projeto

**Eclipse**:
1. Baixe `lombok.jar`
2. Execute: `java -jar lombok.jar`
3. Selecione o Eclipse e instale

**VS Code**:
1. Instale a extensão "Lombok Annotations Support"

### Problema: Memória insuficiente

```bash
# Aumentar memória da JVM
export MAVEN_OPTS="-Xmx2048m -XX:MaxPermSize=512m"
mvn spring-boot:run
```

---

## 📚 7. Estrutura do Projeto

```
SHIFTLY/
├── shared/                          # Código compartilhado
├── auth-service/                    # Autenticação
├── blockchain-service/              # Blockchain ⭐ Comece aqui
├── timesheet-service/               # Registro de ponto
├── ai-service/                      # Inteligência Artificial
├── geolocation-service/             # Geolocalização
├── facial-recognition-service/      # Reconhecimento facial
├── notification-service/            # Notificações
├── reports-service/                 # Relatórios
├── gateway-service/                 # API Gateway
├── config-service/                  # Configurações
├── docker-compose.yml               # Docker Compose principal
├── docker-compose.simple.yml        # Docker simplificado
├── pom.xml                          # Maven raiz
├── README.md                        # Documentação principal
├── GUIA_EXECUCAO.md                # Guia detalhado de execução
├── SETUP_INICIAL.md                # Este arquivo
└── .gitignore                       # Arquivos ignorados pelo Git
```

---

## 🎯 8. Workflow de Desenvolvimento

### Para adicionar uma nova feature:

```bash
# 1. Criar uma branch
git checkout -b feature/minha-nova-feature

# 2. Fazer alterações no código
# ... editar arquivos ...

# 3. Testar localmente
mvn test

# 4. Commit
git add .
git commit -m "feat: adiciona nova feature X"

# 5. Push
git push origin feature/minha-nova-feature

# 6. Abrir Pull Request no GitHub
```

### Padrão de commits:
- `feat:` nova funcionalidade
- `fix:` correção de bug
- `docs:` documentação
- `refactor:` refatoração
- `test:` testes
- `chore:` tarefas gerais

---

## 📖 9. Documentação Adicional

- **[README.md](README.md)** - Visão geral do projeto
- **[GUIA_EXECUCAO.md](GUIA_EXECUCAO.md)** - Guia completo de execução
- **[TESTE_API_BLOCKCHAIN.md](TESTE_API_BLOCKCHAIN.md)** - Como testar a API

---

## 🆘 10. Precisa de Ajuda?

- **Issues no GitHub**: Abra uma issue para reportar problemas
- **Documentação**: Leia os arquivos `.md` na raiz do projeto
- **Swagger**: Use a documentação interativa em cada serviço
- **Logs**: Verifique `logs/shiftly-pro.log`

---

## ✅ 11. Checklist Final

Antes de fazer commit, verifique:

- [ ] O código compila sem erros
- [ ] Os testes passam (`mvn test`)
- [ ] A documentação foi atualizada
- [ ] O serviço inicia corretamente
- [ ] Os endpoints respondem no Swagger
- [ ] Não há credenciais hardcoded no código
- [ ] O `.gitignore` está correto

---

**🎉 Pronto! Você está preparado para começar a trabalhar no Shiftly Pro!**

Se tiver qualquer dúvida, consulte os outros guias ou abra uma issue no GitHub.







