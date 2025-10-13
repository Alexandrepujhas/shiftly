@echo off
cls
echo ================================================================
echo         SHIFTLY PRO - SISTEMA COMPLETO
echo         Iniciando Banco de Dados e Servicos
echo ================================================================
echo.

REM Verificar se Docker esta rodando
docker ps >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo [ERRO] Docker nao esta rodando!
    echo.
    echo Por favor:
    echo 1. Abra o Docker Desktop
    echo 2. Aguarde ate o icone ficar verde
    echo 3. Execute este script novamente
    echo.
    pause
    exit /b 1
)

echo [OK] Docker esta rodando!
echo.

REM Subir PostgreSQL e Redis
echo ================================================================
echo PASSO 1: Subindo PostgreSQL e Redis...
echo ================================================================
echo.

docker-compose -f docker-compose.simple.yml up -d postgres redis

if %ERRORLEVEL% NEQ 0 (
    echo [ERRO] Falha ao subir banco de dados!
    pause
    exit /b 1
)

echo.
echo [OK] PostgreSQL e Redis iniciados!
echo.
echo Aguardando 10 segundos para o banco inicializar...
timeout /t 10 /nobreak >nul

REM Verificar status
echo.
echo ================================================================
echo VERIFICANDO STATUS DO BANCO DE DADOS
echo ================================================================
echo.
docker ps --filter "name=shiftly"
echo.

echo ================================================================
echo INFORMACOES DO SISTEMA
echo ================================================================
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
echo ================================================================
echo PROXIMO PASSO: Iniciar os servicos
echo ================================================================
echo.
echo Abra novos terminais e execute:
echo.
echo   1. Auth Service     : cd auth-service       ^&^& mvn spring-boot:run
echo   2. API Service      : cd api-service        ^&^& mvn spring-boot:run
echo   3. AI Service       : cd ai-service         ^&^& mvn spring-boot:run
echo   4. Blockchain       : cd blockchain-service ^&^& mvn spring-boot:run
echo   5. Timesheet        : cd timesheet-service  ^&^& mvn spring-boot:run
echo.
echo OU use sua IDE preferida para rodar cada servico!
echo.
echo ================================================================
echo DOCUMENTACAO:
echo ================================================================
echo.
echo - Guia Completo: GUIA_SISTEMA_COMPLETO.md
echo - Swagger APIs: http://localhost:808X/swagger-ui.html
echo.
echo ================================================================
pause






