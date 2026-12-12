@echo off
rem Lanzador Windows para Guardia Civil Contact Search (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0guardia-civil-search.ps1" %*
exit /b %ERRORLEVEL%
