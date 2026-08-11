@echo off
where mvn >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    mvn %*
    exit /b %ERRORLEVEL%
)

echo Maven nao encontrado no PATH.
echo Instale o Maven ou execute o projeto pela IDE.
exit /b 1
