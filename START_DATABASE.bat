@echo off
echo ========================================
echo   SHIFTLY PRO - INICIANDO BANCO DE DADOS
echo ========================================
echo.
echo Subindo PostgreSQL e Redis...
echo.

docker-compose -f docker-compose.simple.yml up -d postgres redis

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERRO ao iniciar os servicos!
    echo Verifique se o Docker Desktop esta rodando.
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Servicos Iniciados com Sucesso!
echo ========================================
echo.
echo PostgreSQL:
echo   - Host: localhost
echo   - Porta: 5432
echo   - Database: shiftly_pro
echo   - Usuario: shiftly
echo   - Senha: shiftly123
echo.
echo Redis:
echo   - Host: localhost
echo   - Porta: 6379
echo.
echo Para verificar status:
echo   docker ps
echo.
echo Para ver logs:
echo   docker logs shiftly-postgres
echo   docker logs shiftly-redis
echo.
echo Para parar:
echo   docker-compose -f docker-compose.simple.yml down
echo.
echo ========================================

timeout /t 5
docker ps






