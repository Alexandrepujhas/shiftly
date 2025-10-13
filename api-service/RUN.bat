@echo off
echo ========================================
echo   SHIFTLY PRO - API SERVICE
echo ========================================
echo.
echo Compilando o projeto...
call mvn clean package -DskipTests

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERRO na compilacao!
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Iniciando API Service...
echo   Porta: 8080
echo   Swagger: http://localhost:8080/swagger-ui.html
echo ========================================
echo.
call mvn spring-boot:run






