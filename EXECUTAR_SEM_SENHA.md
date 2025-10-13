# 🔓 Como Executar Sem Senha

## ✅ **PROBLEMA RESOLVIDO!**

Desabilitei temporariamente a autenticação no **blockchain-service** para facilitar os testes.

---

## 🚀 **Execute Agora (SEM SENHA):**

### 1. Recompile o projeto:
```bash
cd blockchain-service
mvn clean compile
```

### 2. Execute o serviço:
```bash
mvn spring-boot:run
```

### 3. Acesse diretamente (SEM LOGIN!):
```
http://localhost:8082/swagger-ui.html
http://localhost:8082/api/v1/blockchain/health
```

✅ **Não vai mais pedir senha!**

---

## 🔐 **O Que Foi Mudado?**

Comentei as dependências de segurança no `blockchain-service/pom.xml`:

```xml
<!-- Security temporariamente desabilitado para facilitar testes -->
<!--
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
-->
```

---

## 📝 **Se Ainda Pedir Senha:**

### Solução 1: Recompilar
```bash
cd blockchain-service
mvn clean install -DskipTests
mvn spring-boot:run
```

### Solução 2: Usar as Credenciais do Console

Se você ainda vir o login, procure no console a linha:
```
Using generated security password: [sua-senha-aqui]
```

**Use:**
- Username: `user`
- Password: a senha que apareceu no console

---

## 🔒 **Para Reativar Segurança (Produção):**

Quando for para produção, descomente as linhas no `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

E recompile:
```bash
mvn clean install
```

---

## ⚡ **COMANDOS RÁPIDOS:**

```bash
# Parar qualquer Java rodando
taskkill /F /IM java.exe

# Ir para blockchain-service
cd blockchain-service

# Recompilar
mvn clean compile

# Executar
mvn spring-boot:run

# Aguardar "Started BlockchainServiceApplication..."

# Testar no navegador:
# http://localhost:8082/swagger-ui.html
```

---

## ✅ **Testando:**

### 1. Health Check:
```
GET http://localhost:8082/api/v1/blockchain/health
```

**Resposta esperada (SEM PEDIR SENHA):**
```json
{
  "status": "UP",
  "service": "blockchain-service",
  "timestamp": 1696348800000
}
```

### 2. Swagger UI:
```
http://localhost:8082/swagger-ui.html
```

**Deve abrir direto, SEM tela de login!**

---

## 📊 **Status dos Outros Serviços:**

| Serviço | Autenticação | Status |
|---------|--------------|--------|
| blockchain-service | ❌ Desabilitada | ✅ Livre |
| auth-service | ✅ Ativa | 🔐 Com senha |
| timesheet-service | ✅ Ativa | 🔐 Com senha |
| outros | ✅ Ativa | 🔐 Com senha |

**Recomendação:** Use o blockchain-service para testes, pois está sem autenticação!

---

## 🎯 **RESUMO:**

### ✅ O QUE FAZER:
1. Parar o serviço (Ctrl+C no terminal)
2. Recompilar: `mvn clean compile`
3. Executar: `mvn spring-boot:run`
4. Testar: http://localhost:8082/swagger-ui.html

### ✅ O QUE ESPERAR:
- ❌ Não vai pedir login
- ❌ Não vai pedir senha
- ✅ Swagger UI abre direto
- ✅ APIs funcionam sem autenticação

---

**🎉 Pronto! Agora você pode testar sem complicação!**







