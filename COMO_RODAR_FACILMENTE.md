# 🚀 COMO RODAR O SHIFTLY - 3 FORMAS FÁCEIS

## 📌 FORMA 1: CLIQUE DUPLO (MAIS FÁCIL) ⭐

### Backend:
1. Vá para: `C:\Users\pudiz\OneDrive\Área de Trabalho\SHIFTLY`
2. Dê **duplo clique** em `RODAR_BACKEND.bat`
3. Aguarde abrir o terminal e ver: `Started ApiServiceApplication`
4. ✅ Backend rodando em: http://localhost:8080

### Frontend:
1. Vá para: `C:\Users\pudiz\OneDrive\Área de Trabalho\shiftly-frontend`
2. Dê **duplo clique** em `RODAR_FRONTEND.bat`
3. O navegador vai abrir automaticamente
4. ✅ Frontend rodando em: http://localhost:3000

---

## 📌 FORMA 2: PELO CURSOR/VS CODE

### Backend:
1. Abra o arquivo: `api-service/src/main/java/com/shiftly/api/ApiServiceApplication.java`
2. Clique no ▶️ **botão verde "Run"** que aparece na linha da classe
3. OU aperte **F5** e escolha "ApiServiceApplication"
4. ✅ Backend rodando!

### Frontend:
1. Abra o terminal no Cursor (Ctrl + `)
2. Digite:
   ```bash
   cd shiftly-frontend
   npm start
   ```
3. ✅ Frontend rodando!

---

## 📌 FORMA 3: LINHA DE COMANDO

### Backend (PowerShell):
```powershell
cd "C:\Users\pudiz\OneDrive\Área de Trabalho\SHIFTLY\api-service"
mvn spring-boot:run
```

### Frontend (PowerShell):
```powershell
cd "C:\Users\pudiz\OneDrive\Área de Trabalho\shiftly-frontend"
npm start
```

---

## 🎯 ORDEM RECOMENDADA:

1. **Primeiro**: Rode o BACKEND (porta 8080)
2. **Segundo**: Rode o FRONTEND (porta 3000)
3. **Login**: `admin@shiftly.com` / `admin123`

---

## ⚠️ PROBLEMAS COMUNS:

### "Port 8080 already in use"
**Solução**: O backend já está rodando! Não precisa rodar de novo.

Para parar:
```powershell
# Encontre o processo
Get-Process -Name java | Where-Object {$_.Path -like "*api-service*"}

# Mate o processo (substitua XXXX pelo PID)
Stop-Process -Id XXXX -Force
```

### "Port 3000 already in use"
**Solução**: O frontend já está rodando! Abra: http://localhost:3000

Para parar:
```powershell
# Encontre o processo
netstat -ano | findstr :3000

# Mate o processo (substitua XXXX pelo PID)
taskkill /PID XXXX /F
```

---

## 📊 COMO VERIFICAR SE ESTÁ FUNCIONANDO:

### Backend (cole no navegador):
```
http://localhost:8080/health
```
Deve retornar:
```json
{
  "status": "UP",
  "services": {
    "database": "UP",
    "api": "UP",
    "redis": "UP"
  }
}
```

### Frontend (cole no navegador):
```
http://localhost:3000
```
Deve abrir a tela de login.

---

## 🎉 PRONTO!

Agora você tem **3 formas diferentes** de rodar o Shiftly!

**Recomendação**: Use a **FORMA 1** (duplo clique nos `.bat`) - é a mais simples e confiável!

---

## 📝 DICA IMPORTANTE:

**NÃO FECHE OS TERMINAIS** enquanto estiver usando o sistema!
- Terminal do backend precisa ficar aberto
- Terminal do frontend precisa ficar aberto

Para parar o sistema:
- Aperte **Ctrl+C** no terminal do backend
- Aperte **Ctrl+C** no terminal do frontend
- Ou simplesmente feche as janelas dos terminais






