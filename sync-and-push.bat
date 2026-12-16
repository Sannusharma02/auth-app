@echo off
setlocal

set "FRONT_SRC=C:\Users\sannu\WebstormProjects\React\auth-app-react"
set "BACK_SRC=C:\Users\sannu\IdeaProjects\auth-app-java"
set "REPO=C:\Users\sannu\auth-app"

echo.
echo [1/5] Copying projects into the repo folder...
robocopy "%FRONT_SRC%" "%REPO%\frontend" /MIR /XD node_modules dist .idea .git /XF .gitignore /NFL /NDL /NJH /NJS /NP
if errorlevel 8 goto :copyfail
robocopy "%BACK_SRC%" "%REPO%\backend" /MIR /XD target .idea .git Client_Secret /XF .gitignore /NFL /NDL /NJH /NJS /NP
if errorlevel 8 goto :copyfail

cd /d "%REPO%"
if errorlevel 1 goto :nofolder

echo [2/5] Checking config files for real secrets...
findstr /I "secret:" "%REPO%\backend\src\main\resources\*.yml" "%REPO%\backend\src\main\resources\*.yaml" 2>nul | findstr /V /C:"${" >nul
if not errorlevel 1 goto :secretfail

echo [3/5] Checking for changes...
git add -A
git diff --cached --quiet
if not errorlevel 1 goto :nochange

echo [4/5] Committing...
git commit -m "Update %date% %time%"
if errorlevel 1 goto :gitfail

echo [5/5] Pulling and pushing...
git pull --rebase origin main
if errorlevel 1 goto :conflict
git push -u origin main
if errorlevel 1 goto :gitfail

echo.
echo DONE: pushed to GitHub.
goto :end

:nochange
echo.
echo Nothing changed since the last push. Nothing to do.
goto :end

:copyfail
echo.
echo STOPPED: copying files failed. Close programs that lock the files and run again.
goto :end

:nofolder
echo.
echo STOPPED: cannot open %REPO%
goto :end

:secretfail
echo.
echo STOPPED: a .yml file in backend\src\main\resources has a line with "secret:" that is not an ${ENV_VAR}.
echo Replace the real secret with a variable like ${JWT_SECRET} in your project, then run this again.
echo Nothing was pushed.
goto :end

:conflict
echo.
echo STOPPED: GitHub has changes that conflict with yours.
echo Open the repo folder in a terminal and run: git status
echo Fix the files listed as conflicted, then run: git add -A ^&^& git rebase --continue ^&^& git push
echo Or to cancel the merge attempt: git rebase --abort
goto :end

:gitfail
echo.
echo STOPPED: a git command failed. Read the message above.
goto :end

:end
echo.
pause
endlocal
