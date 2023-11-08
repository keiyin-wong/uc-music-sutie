title music-suite-pricing-api
cd cfg

@ECHO OFF
:: Use java 8 or above

SET BIN_CMD= java -Xms128m -Xmx256m com.unified.music.pricing.App
SET CLASSPATH=../bin;.;
SET LIB_PATH=../lib
SET BIN_PATH=../bin
set PATH=%PATH%;%BIN_PATH%;.;

FOR %%i IN ("%LIB_PATH%/*.jar") DO CALL ../cpappend.bat %LIB_PATH%/%%i;
FOR %%i IN ("%BIN_PATH%/*.jar") DO CALL ../cpappend.bat %BIN_PATH%/%%i;
@echo CLASSPATH=%CLASSPATH%

@ECHO ON

%BIN_CMD%

pause
