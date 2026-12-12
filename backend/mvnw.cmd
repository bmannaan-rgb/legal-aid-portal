@echo off
setlocal
if not defined JAVA_HOME (
  if exist "C:\Program Files\Apache NetBeans\jdk\bin\java.exe" (
    set "JAVA_HOME=C:\Program Files\Apache NetBeans\jdk"
    set "PATH=C:\Program Files\Apache NetBeans\jdk\bin;%PATH%"
  )
)
where mvn >nul 2>nul
if errorlevel 1 (
  if exist "C:\Program Files\Apache NetBeans\java\maven\bin\mvn.cmd" (
    set "PATH=C:\Program Files\Apache NetBeans\java\maven\bin;%PATH%"
  )
)
cd /d "%~dp0"
if "%~1"=="" (
  mvn spring-boot:run
) else (
  mvn %*
)
