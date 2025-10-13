# 🎯 Como Usar o Cursor para Rodar o Shiftly

## ✅ CONFIGURADO! 

Acabei de configurar o Cursor para você! Agora é super fácil rodar os serviços.

---

## 🚀 COMO RODAR UM SERVIÇO:

### Método 1: Pelo Menu de Debug (RECOMENDADO)

1. **Pressione `F5`** ou clique no ícone de **Debug** (▶️ com inseto) na barra lateral esquerda

2. **No topo**, você vai ver um dropdown com estas opções:
   ```
   ▶ ApiServiceApplication
   ▶ AiServiceApplication  
   ▶ AuthServiceApplication
   ▶ BlockchainServiceApplication
   ▶ ... e outros
   ```

3. **Selecione** o serviço que quer rodar (ex: `ApiServiceApplication`)

4. **Clique no botão verde ▶️** ou pressione `F5`

5. **PRONTO!** O serviço vai iniciar! 🎉

---

### Método 2: Pelo Arquivo Java

1. **Abra** o arquivo `ApiServiceApplication.java` (ou qualquer outro)

2. **Pressione `F5`** 

3. **Ou clique com botão direito** no arquivo → **Run Java**

---

## 📊 MONITORANDO OS SERVIÇOS:

### Ver Logs:

- Os logs aparecem no **Terminal** (parte de baixo do Cursor)
- Você vai ver:
  ```
  :: Spring Boot ::                (v3.2.0)
  
  Starting ApiServiceApplication...
  Tomcat started on port 8080
  ```

### Parar um Serviço:

- Clique no botão **vermelho ⬛** no painel de Debug
- Ou pressione `Shift + F5`

---

## 🎯 ORDEM RECOMENDADA PARA RODAR:

Como agora está **SEM BANCO DE DADOS**, você pode rodar qualquer um separadamente:

1. **ApiServiceApplication** (porta 8080) ⭐ Comece por este!
2. **BlockchainServiceApplication** (porta 8082)
3. **AuthServiceApplication** (porta 8081)
4. **AiServiceApplication** (porta 8084)

---

## 🧪 TESTANDO:

Depois que o serviço iniciar, abra no navegador:

- **API Service**: http://localhost:8080/swagger-ui.html
- **Blockchain**: http://localhost:8082/swagger-ui.html
- **AI Service**: http://localhost:8084/swagger-ui.html

---

## ⚡ ATALHOS DO CURSOR:

| Atalho | Ação |
|--------|------|
| `F5` | Rodar/Debug |
| `Shift + F5` | Parar |
| `Ctrl + Shift + F5` | Reiniciar |
| `Ctrl + `` ` `` | Abrir terminal |
| `Ctrl + Shift + P` | Command Palette |

---

## 🔧 COMPILAR MANUALMENTE (SE PRECISAR):

Se algo não funcionar, abra o terminal (`Ctrl + `` ` ``) e rode:

```powershell
# Compilar api-service
cd api-service
mvn clean install

# Compilar todos
cd ..
mvn clean install -DskipTests
```

---

## ❌ PROBLEMAS COMUNS:

### "Cannot find symbol" ou erros de compilação:

**Solução:**
```
Ctrl + Shift + P → Java: Clean Java Language Server Workspace
```

### Serviço não aparece no dropdown de Debug:

**Solução:**
```
Ctrl + Shift + P → Java: Clean Workspace → Reload Window
```

### Maven não encontrado:

**Solução:** Certifique-se que Maven está no PATH:
```powershell
mvn -v
```

---

## 🎓 DICAS PRO:

### 1. Rodar Múltiplos Serviços:

- Clique em **Run and Debug** (lado esquerdo)
- No topo, adicione múltiplas configurações
- Cada serviço roda em um terminal separado

### 2. Debug com Breakpoints:

- Clique na **margem esquerda** do código (aparece um ponto vermelho)
- Rode com `F5`
- O código vai parar no breakpoint!

### 3. Hot Reload (recarregar sem reiniciar):

- Modifique o código
- O Spring Boot recarrega automaticamente (graças ao DevTools)

---

## 📋 CHECKLIST RÁPIDO:

Antes de rodar qualquer serviço:

- [ ] Java 17 instalado
- [ ] Maven instalado
- [ ] Extensão Java do VS Code/Cursor instalada
- [ ] Projeto aberto na pasta raiz (SHIFTLY)
- [ ] `mvn clean install` executado pelo menos uma vez

---

## 🎉 TUDO PRONTO!

Agora é só:

1. Pressionar `F5`
2. Escolher `ApiServiceApplication`
3. Ver o servidor iniciar
4. Acessar http://localhost:8080/

---

**Qualquer dúvida, consulte este guia!** 📖






