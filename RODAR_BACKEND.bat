@echo off
chcp 65001 >nul
title Shiftly Backend - API Service
color 0A

echo ╔══════════════════════════════════════════════════════════╗
echo ║         🚀 SHIFTLY PRO - BACKEND API SERVICE 🚀         ║
echo ╚══════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0api-service"

echo [1/3] 📦 Verificando Maven...
where mvn >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ ERRO: Maven não encontrado!
    echo.
    echo 💡 SOLUÇÃO: Instale o Maven em https://maven.apache.org/
    pause
    exit /b 1
)
echo ✅ Maven OK

echo.
echo [2/3] 🔨 Compilando projeto...
call mvn clean compile -q
if %errorlevel% neq 0 (
    echo ❌ ERRO na compilação!
    pause
    exit /b 1
)
echo ✅ Compilação OK

echo.
echo [3/3] 🚀 Iniciando Backend...
echo.
echo ╔══════════════════════════════════════════════════════════╗
echo ║  Backend rodará em: http://localhost:8080               ║
echo ║  Swagger UI: http://localhost:8080/swagger-ui.html      ║
echo ║  Health Check: http://localhost:8080/health             ║
echo ║                                                           ║
echo ║  ⚠️  NÃO FECHE ESTA JANELA ENQUANTO USA O SISTEMA!      ║
echo ╚══════════════════════════════════════════════════════════╝
echo.

call mvn spring-boot:run

pause






