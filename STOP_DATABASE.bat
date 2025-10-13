@echo off
echo ========================================
echo   SHIFTLY PRO - PARANDO BANCO DE DADOS
echo ========================================
echo.

docker-compose -f docker-compose.simple.yml down

echo.
echo Banco de dados parado!
echo.
pause






