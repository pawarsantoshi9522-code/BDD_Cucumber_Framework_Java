
### 1. Initial Project Setup
```
Create Cucumber+TestNG+Java+Playwright+Maven Project Structure In the current Automation Directory
```

### 2. Locator Extraction
```
Extract exact locator required for Page and replace it by Navigating Demoblaze site
```

### 3. Feature File Generation
```
Generate feature file by using following instruction 
and convert the attached manual test cases into BDD (Cucumber) format.

Requirements:

Create one scenario for each test case.
Steps should use only the keywords “When” and “Then” (❌ no “Given” or “And”).
Maintain clear, concise, and meaningful step definitions.
Use Gherkin syntax properly.
Ensure the scenarios are written in a test-automation-friendly format so that they can be directly used in a Cucumber feature file.
Keep the style consistent and readable

Exmple:
Scenario: Verify successful login with valid credentials
  When user enters valid username "test_user" and password "test@123"
  Then user should be redirected to the dashboard page

```

### 4. Report Generation Issue
```
I want cucumber report of my execution I see it in report directory but it is not .html
```

### 5. Test Execution Creation
create automation execution using cucumber.json and refer mcp.json for required values.


## Key Configuration Files Referenced

### Testmanagment.json:
```json
{
    "projectName": "manual only",
    "organization":"Pilot",
   "testType": "Manual"
}
```
