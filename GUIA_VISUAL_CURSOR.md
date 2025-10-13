# 🎯 GUIA VISUAL: COMO RODAR NO CURSOR

## 🟢 OPÇÃO 1: CLIQUE NO BOTÃO RUN (MAIS FÁCIL)

### Passo a passo:

1. **Abra o arquivo no Cursor:**
   ```
   api-service/src/main/java/com/shiftly/api/ApiServiceApplication.java
   ```

2. **Procure por estas linhas:**
   ```java
   @SpringBootApplication
   public class ApiServiceApplication {
       
       public static void main(String[] args) {  // 👈 AQUI!
           SpringApplication.run(ApiServiceApplication.class, args);
       }
   }
   ```

3. **Você verá um botão verde ▶️ "Run"** ao lado do `public static void main`

4. **Clique no botão ▶️**

5. **Aguarde aparecer no console:**
   ```
   Started ApiServiceApplication in X.XXX seconds ✅
   ```

---

## 🔵 OPÇÃO 2: USAR F5 (DEBUG MODE)

### Passo a passo:

1. **Abra o arquivo:**
   ```
   api-service/src/main/java/com/shiftly/api/ApiServiceApplication.java
   ```

2. **Aperte F5** (ou vá em Run > Start Debugging)

3. **Escolha na lista:**
   ```
   ApiServiceApplication
   ```

4. **Aguarde iniciar!**

---

## 🟡 OPÇÃO 3: TERMINAL INTEGRADO

### Passo a passo:

1. **Abra o terminal no Cursor:**
   - Aperte `Ctrl + '` (Ctrl + aspas simples)
   - Ou vá em View > Terminal

2. **Digite:**
   ```powershell
   cd api-service
   mvn spring-boot:run
   ```

3. **Aguarde iniciar!**

---

## ❓ NÃO APARECE O BOTÃO ▶️ RUN?

### Possíveis causas:

#### 1. Extensão Java não instalada
**Solução:**
1. Vá em Extensions (Ctrl+Shift+X)
2. Procure por "Extension Pack for Java"
3. Instale

#### 2. Projeto não foi detectado
**Solução:**
1. Feche o Cursor
2. Abra novamente a pasta: `C:\Users\pudiz\OneDrive\Área de Trabalho\SHIFTLY`
3. Aguarde o Cursor indexar o projeto (barra inferior)

#### 3. Maven não configurado
**Solução:**
1. Abra Settings (Ctrl+,)
2. Procure por "java.configuration.maven.userSettings"
3. Verifique se o Maven está instalado: abra terminal e digite `mvn -v`

---

## 🎨 RODANDO O FRONTEND NO CURSOR

### Passo a passo:

1. **Abra um novo terminal:**
   - Aperte `Ctrl + Shift + '` (novo terminal)
   - Ou clique no `+` no painel de terminal

2. **Digite:**
   ```powershell
   cd ../shiftly-frontend
   npm start
   ```

3. **O navegador abrirá automaticamente!**

---

## 📊 VISÃO GERAL DO WORKSPACE

```
📁 SHIFTLY/
│
├── 📁 api-service/          ← Backend principal
│   ├── 📄 RUN.bat           ← Clique duplo aqui (Opção 1)
│   └── src/main/java/com/shiftly/api/
│       └── ApiServiceApplication.java  ← Botão Run aqui (Opção 2)
│
├── 📁 shiftly-frontend/     ← Frontend React
│   └── 📄 RODAR_FRONTEND.bat  ← Clique duplo aqui
│
├── 📄 RODAR_BACKEND.bat     ← Clique duplo (Backend)
└── 📄 ▶️ RODAR SHIFTLY COMPLETO.bat  ← Clique duplo (TUDO)
```

---

## 🔥 DICA PRO:

### Configurar Tasks no Cursor:

1. Crie `.vscode/tasks.json`:

```json
{
    "version": "2.0.0",
    "tasks": [
        {
            "label": "▶️ Run Backend",
            "type": "shell",
            "command": "mvn spring-boot:run",
            "options": {
                "cwd": "${workspaceFolder}/api-service"
            },
            "group": {
                "kind": "build",
                "isDefault": true
            },
            "presentation": {
                "reveal": "always",
                "panel": "new"
            }
        },
        {
            "label": "▶️ Run Frontend",
            "type": "shell",
            "command": "npm start",
            "options": {
                "cwd": "${workspaceFolder}/../shiftly-frontend"
            },
            "presentation": {
                "reveal": "always",
                "panel": "new"
            }
        }
    ]
}
```

2. **Depois:**
   - Aperte `Ctrl+Shift+P`
   - Digite "Tasks: Run Task"
   - Escolha "▶️ Run Backend" ou "▶️ Run Frontend"

---

## 🆘 PRECISA DE AJUDA?

### Verifique se está funcionando:

```powershell
# Backend
curl http://localhost:8080/health

# Frontend
curl http://localhost:3000
```

Se retornar dados = ✅ FUNCIONANDO!

---

## 🎉 PRONTO!

Agora você sabe rodar o Shiftly de **todas as formas possíveis** no Cursor!

**Recomendação:** Use o botão ▶️ "Run" verde no arquivo `.java` - é o mais visual e fácil!






