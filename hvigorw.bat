@echo off
setlocal
set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%
set WRAPPER_MODULE_PATH=%APP_HOME%\hvigor\hvigor-wrapper.js
set NODE_EXE=node.exe
if not exist "%WRAPPER_MODULE_PATH%" (
    echo Error: Could not find hvigor-wrapper.js.
    exit /b 1
)
"%NODE_EXE%" "%WRAPPER_MODULE_PATH%" %*
