@echo off
chcp 65001 >nul
title Shiftly Frontend
color 0B

echo ╔══════════════════════════════════════════════════════════╗
echo ║         🎨 SHIFTLY PRO - FRONTEND REACT 🎨              ║
echo ╚══════════════════════════════════════════════════════════╝
echo.

cd /d "%~dp0"

echo [1/2] 📦 Verificando Node.js...
where node >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ ERRO: Node.js não encontrado!
    echo.
    echo 💡 SOLUÇÃO: Instale o Node.js em https://nodejs.org/
    pause
    exit /b 1
)
echo ✅ Node.js OK

echo.
echo [2/2] 🚀 Iniciando Frontend...
echo.
echo ╔══════════════════════════════════════════════════════════╗
echo ║  Frontend abrirá em: http://localhost:3000              ║
echo ║  Login: admin@shiftly.com / admin123                    ║
echo ║                                                           ║
echo ║  ⚠️  NÃO FECHE ESTA JANELA ENQUANTO USA O SISTEMA!      ║
echo ╚══════════════════════════════════════════════════════════╝
echo.

call npm start

pause






