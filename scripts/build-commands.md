# Build scripts and commands

## Windows Commands

### Clean and Install
```batch
@echo off
echo Cleaning and installing dependencies...
mvn clean install
if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b %errorlevel%
)
echo Build successful!
pause
```

### Install Playwright Browsers
```batch
@echo off
echo Installing Playwright browsers...
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
echo Playwright browsers installed!
pause
```

### Run Tests
```batch
@echo off
echo Running all tests...
mvn test
pause
```

### Run Smoke Tests
```batch
@echo off
echo Running smoke tests...
mvn test -Dcucumber.filter.tags="@smoke"
pause
```

### Generate Allure Report
```batch
@echo off
echo Generating Allure report...
mvn allure:report
echo Opening Allure report...
mvn allure:serve
```

## Linux/Mac Commands

### Setup Script
```bash
#!/bin/bash
echo "Setting up project..."
mvn clean install
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
echo "Setup complete!"
```

### Run Tests
```bash
#!/bin/bash
echo "Running tests..."
mvn test
```

### CI/CD Pipeline Commands
```bash
# For GitHub Actions / Jenkins
mvn clean test -Dcucumber.filter.tags="@smoke" -Dbrowser=chrome -Dheadless=true
```