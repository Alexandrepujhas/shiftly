@echo off
cls
echo ================================================================
echo   SHIFTLY PRO - TESTAR CONEXAO COM BANCO
echo ================================================================
echo.

echo [1] Verificando se PostgreSQL esta rodando...
docker ps | findstr "shiftly-postgres"
if %ERRORLEVEL% NEQ 0 (
    echo [ERRO] PostgreSQL nao esta rodando!
    echo Execute: START_DATABASE.bat
    pause
    exit /b 1
)
echo [OK] PostgreSQL esta rodando!
echo.

echo [2] Testando conexao com banco...
docker exec -it shiftly-postgres psql -U shiftly -d postgres -c "SELECT 1;" >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo [ERRO] Nao consegue conectar com usuario shiftly
    echo Vamos resetar o banco...
    pause
    call RESET_DATABASE.bat
    exit /b 1
)
echo [OK] Usuario shiftly funciona!
echo.

echo [3] Verificando se banco shiftly_pro existe...
docker exec -it shiftly-postgres psql -U shiftly -d postgres -c "\l" | findstr "shiftly_pro"
if %ERRORLEVEL% NEQ 0 (
    echo [AVISO] Banco shiftly_pro nao existe!
    echo Criando banco...
    docker exec -it shiftly-postgres psql -U shiftly -d postgres -c "CREATE DATABASE shiftly_pro;"
    echo [OK] Banco criado!
) else (
    echo [OK] Banco shiftly_pro existe!
)
echo.

echo [4] Verificando tabelas...
docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro -c "\dt"
echo.

echo ================================================================
echo INFORMACOES DO BANCO:
echo ================================================================
echo   Host: localhost
echo   Porta: 5432
echo   Database: shiftly_pro
echo   Usuario: shiftly
echo   Senha: shiftly123
echo ================================================================
echo.
pause






