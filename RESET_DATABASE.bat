@echo off
cls
echo ================================================================
echo   SHIFTLY PRO - RESETAR BANCO DE DADOS
echo ================================================================
echo.
echo ATENCAO: Isso vai apagar TODOS os dados!
echo.
pause

echo.
echo [1/4] Parando containers...
docker-compose -f docker-compose.simple.yml down -v

echo.
echo [2/4] Removendo volumes antigos...
docker volume rm shiftly_postgres_data 2>nul
docker volume rm shiftly_redis_data 2>nul

echo.
echo [3/4] Subindo PostgreSQL e Redis...
docker-compose -f docker-compose.simple.yml up -d postgres redis

echo.
echo [4/4] Aguardando PostgreSQL inicializar (30 segundos)...
timeout /t 30 /nobreak

echo.
echo ================================================================
echo VERIFICANDO BANCO DE DADOS
echo ================================================================
echo.

docker exec -it shiftly-postgres psql -U shiftly -d shiftly_pro -c "SELECT version();"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo [OK] PostgreSQL esta funcionando!
    echo.
    echo Credenciais:
    echo   - Host: localhost
    echo   - Porta: 5432
    echo   - Database: shiftly_pro
    echo   - Usuario: shiftly
    echo   - Senha: shiftly123
    echo.
    echo Agora rode os servicos!
) else (
    echo.
    echo [ERRO] Problema ao conectar no banco!
)

echo.
pause






