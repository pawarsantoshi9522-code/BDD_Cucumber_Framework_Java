# 🚀 E-Commerce Automation Testing Framework

A comprehensive end-to-end testing framework for e-commerce applications built with modern technologies and best practices.

## 🛠️ Technology Stack

- **Java 11** - Programming Language
- **Cucumber 7.14.0** - BDD Framework for natural language test scenarios
- **TestNG 7.8.0** - Test execution framework with parallel execution support
- **Playwright 1.40.0** - Modern browser automation
- **Maven** - Build and dependency management
- **SLF4J + Logback** - Comprehensive logging
- **Jackson** - JSON data handling
- **AssertJ** - Fluent assertions for readable tests

## 🎯 Framework Features

- ✅ **BDD with Cucumber** - Write tests in natural, human-readable language
- ✅ **Page Object Model** - Maintainable and reusable page objects
- ✅ **Cross-browser Testing** - Chrome, Firefox, Safari support via Playwright
- ✅ **Parallel Execution** - Faster test runs with TestNG parallel execution
- ✅ **Screenshot Capture** - Automatic screenshots on test failures
- ✅ **Video Recording** - Test execution recording for debugging
- ✅ **Multiple Report Formats** - HTML, JSON, XML reports
- ✅ **Data-Driven Testing** - JSON and CSV test data support
- ✅ **Configurable Environments** - Easy environment switching
- ✅ **Thread-Safe Execution** - Robust multi-threaded test execution

## 📁 Project Structure

```
DemoBlaze-AI-Automation-Framework/
├── src/test/
│   ├── java/com/automation/
│   │   ├── hooks/                    # Test lifecycle hooks (Before/After)
│   │   │   └── Hooks.java
│   │   ├── pages/                    # Page Object Model classes
│   │   │   ├── BasePage.java         # Base page with common functionality
│   │   │   ├── HomePage.java         # Home page interactions
│   │   │   ├── ProductDetailsPage.java # Product details page
│   │   │   ├── CartPage.java         # Shopping cart page
│   │   │   ├── CheckoutPage.java     # Checkout process page
│   │   │   └── ContactPage.java      # Contact form page
│   │   ├── runners/                  # TestNG test runners
│   │   │   └── TestRunner.java
│   │   ├── stepdefinitions/          # Cucumber step definitions
│   │   │   ├── HomePageSteps.java    # Home page step definitions
│   │   │   ├── SingleProductPurchaseSteps.java # Purchase workflow steps
│   │   │   └── ContactFormSteps.java # Contact form steps
│   │   └── utils/                    # Utility and helper classes
│   └── resources/
│       ├── config/                   # Configuration files
│       │   ├── config.properties     # Main configuration
│       │   ├── executionConfig.json  # Execution settings
│       │   └── SpurQualityConfig.json # Test management integration
│       ├── features/                 # Cucumber feature files (BDD scenarios)
│       │   ├── add_to_cart.feature   # Add to cart functionality
│       │   ├── single_product_purchase.feature # End-to-end purchase
│       │   └── contact_form.feature   # Contact form submission
│       ├── locators/                 # Page element locators (JSON format)
│       │   ├── HomePage.json         # Home page locators
│       │   ├── ProductDetailsPage.json # Product details locators
│       │   ├── CartPage.json         # Cart page locators
│       │   ├── CheckoutPage.json     # Checkout page locators
│       │   └── ContactPage.json      # Contact page locators
│       ├── testdata/                 # Test data files
│       │   ├── add_to_cart.json      # Add to cart test data
│       │   ├── single_product_purchase.json # Purchase test data
│       │   ├── contact_form.json     # Contact form test data
│       │   └── testdata.json         # General test data
│       ├── extent-config.xml         # Extent reporting configuration
│       ├── extent.properties         # Extent report properties
│       ├── logback-test.xml          # Logging configuration
│       └── testng.xml                # TestNG suite configuration
├── target/                           # Build outputs and reports
│   ├── cucumber-reports/             # Cucumber HTML/JSON/XML reports
│   ├── screenshots/                  # Test failure screenshots
│   ├── videos/                       # Test execution videos
│   └── surefire-reports/             # TestNG execution reports
├── Documentation/                    # Framework documentation
└── requirements/                     # Test requirements and specs
```

## 🚀 Quick Start

### Prerequisites
- **Java 11** or higher
- **Maven 3.8+**
- **Git**

### Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone <your-repo-url>
   cd DemoBlaze-AI-Automation-Framework
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Install Playwright browsers:**
   ```bash
   mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
   ```

## 🏃‍♂️ Running Tests
### 🎯 Run All Tests
```bash
mvn test
```

### 🚀 Run Specific Feature
```bash
mvn test -Dcucumber.features=src/test/resources/features/add_to_cart.feature
```

### 🏷️ Run Tagged Tests
```bash
# Run smoke tests
mvn test -Dcucumber.filter.tags="@smoke"

# Run regression tests  
mvn test -Dcucumber.filter.tags="@regression"

# Run e-commerce specific tests
mvn test -Dcucumber.filter.tags="@ecommerce"

# Run login functionality tests
mvn test -Dcucumber.filter.tags="@login"
```

### 🌐 Run with Different Browsers
```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Safari
mvn test -Dbrowser=safari
```

### 🔧 Run with Different Modes
```bash
# Headless mode
mvn test -Dheadless=true

# Debug mode with slower execution
mvn test -Dslowmo=2000

# Custom viewport
mvn test -Dviewport.width=1366 -Dviewport.height=768
```

## ⚙️ Configuration

### Browser & Test Configuration
Edit `src/test/resources/config/config.properties`:

```properties
# Browser Settings
browser=chrome                    # chrome, firefox, safari
headless=false                   # true for headless execution
slowmo=1000                      # Slow down operations (ms)

# Viewport Settings  
viewport.width=1920              # Browser window width
viewport.height=1080             # Browser window height

# Application Settings
baseUrl=https://www.demoblaze.com # Target application URL
timeout=30                       # Default timeout in seconds

# Test Environment
environment=qa                   # qa, staging, production
test.data.path=src/test/resources/testdata
locators.data.path=src/test/resources/locators

# Reporting & Debugging
screenshots.on.failure=true     # Capture screenshots on failures
video.recording=true             # Record test execution videos
```

### Test Data Management
- **Test Data**: `src/test/resources/testdata/` - JSON files containing test input data
  - `add_to_cart.json` - Cart functionality test data
  - `single_product_purchase.json` - Purchase workflow test data
  - `contact_form.json` - Contact form test data
  - `testdata.json` - General test data
- **Locators**: `src/test/resources/locators/` - Page-specific element locators
  - `HomePage.json` - Home page element locators
  - `ProductDetailsPage.json` - Product details page locators
  - `CartPage.json` - Shopping cart page locators
  - `CheckoutPage.json` - Checkout page locators
  - `ContactPage.json` - Contact form page locators

## 📊 Test Reporting

### Cucumber Reports
```bash
# HTML Report Location
target/cucumber-reports/cucumber.html

# JSON Report (for integration)
target/cucumber-reports/cucumber.json

# XML Report (for CI/CD)
target/cucumber-reports/cucumber.xml
```

### TestNG Reports
```bash
# TestNG HTML Reports
target/surefire-reports/index.html

# Emailable Report
target/surefire-reports/emailable-report.html
```

### Screenshots & Videos
```bash
# Failure Screenshots
target/screenshots/

# Test Execution Videos  
target/videos/
```

## 🧪 Current Test Coverage

### E-Commerce Features
- **Add to Cart**: Complete product selection and cart management workflow
- **Product Navigation**: Browse and view product details
- **Cart Management**: Verify cart contents and calculations

### Test Scenarios
- ✅ Add single phone product to cart
- ✅ Product details verification
- ✅ Cart content validation
- ✅ Price verification
- ✅ Alert handling

## 📝 Writing New Tests

### 1. Create Feature File
Create `.feature` files in `src/test/resources/features/`:

```gherkin
@regression @ecommerce
Feature: Product Search Functionality
  As a customer
  I want to search for products
  So that I can find items I want to purchase

  @search
  Scenario: Search for mobile phones
    When user navigates to Demoblaze website "https://www.demoblaze.com"
    Then homepage should load with product catalog visible
    When user searches for "phone" in the search functionality
    Then search results should display relevant mobile phones
```

### 2. Implement Step Definitions
Create corresponding step definitions in `src\test\java\com\automation\stepdefinitions`:

```java
@When("user searches for {string} in the search functionality")
public void userSearchesFor(String searchTerm) {
    homePage.searchForProduct(searchTerm);
}

@Then("search results should display relevant mobile phones")
public void searchResultsShouldDisplay() {
    assertThat(homePage.getSearchResults())
        .as("Search results should contain mobile phones")
        .isNotEmpty();
}
```

### 3. Create/Update Page Objects
Implement page objects in `src/test/java/com/automation/pages/` and corresponding locators in `src/test/resources/locators/`:

```java
public class HomePage extends BasePage {
    
    public void searchForProduct(String product) {
        page.fill("#search-input", product);
        page.click("#search-button");
    }
    
    public List<String> getSearchResults() {
        return page.locator(".product-item").allTextContents();
    }
}
```

## 🏆 Best Practices

### Test Writing Guidelines
1. **Use clear, descriptive scenario names**
2. **Follow Given-When-Then structure appropriately**
3. **Keep step definitions atomic and reusable**
4. **Use meaningful assertions with AssertJ**
5. **Implement proper wait strategies**
6. **Tag scenarios appropriately for test organization**

### Framework Guidelines
1. **Follow Page Object Model pattern**
2. **Use configuration files for environment settings**
3. **Implement proper exception handling**
4. **Add logging for debugging support**
5. **Use dependency injection with PicoContainer**
6. **Keep test data separate from test logic**

## 🔍 Debugging & Troubleshooting

### Common Issues & Solutions

#### 1. Browser Not Found
```bash
# Solution: Install Playwright browsers
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

#### 2. Configuration Not Loaded
- ✅ Verify `config.properties` exists in `src/test/resources/config/`
- ✅ Check property names match exactly
- ✅ Ensure no trailing spaces in property values

#### 3. Parallel Execution Issues
- ✅ Ensure thread-safe page object implementations
- ✅ Use proper dependency injection
- ✅ Avoid static variables in test code

#### 4. Step Definition Not Found
- ✅ Verify glue packages in TestRunner
- ✅ Check step definition method signatures
- ✅ Ensure proper imports

### Debug Mode
```bash
# Maven debug output
mvn test -X

# Verbose Cucumber output  
mvn test -Dcucumber.plugin="pretty"

# Enable detailed logging
mvn test -Dlogback.configurationFile=src/test/resources/logback-test.xml
```

## 🤝 Contributing

### Development Workflow
1. **Follow the existing project structure**
2. **Add appropriate tests for new features**
3. **Update documentation for changes**
4. **Follow Java coding standards**
5. **Ensure all tests pass before committing**

### Code Quality
- Use meaningful variable and method names
- Add JavaDoc comments for public methods
- Follow consistent formatting
- Implement proper error handling

## 📱 Test Execution Examples

### E-Commerce Test Suite
```bash
# Run the complete add-to-cart workflow
mvn test -Dcucumber.filter.tags="@ecommerce and @regression"

# Run only login-specific tests
mvn test -Dcucumber.filter.tags="@login"

# Run tests with video recording
mvn test -Dvideo.recording=true

# Run tests in specific environment
mvn test -Denvironment=staging -DbaseUrl=https://staging.demoblaze.com
```

---

## 📚 Additional Resources

- **Documentation**: `/Documentation/` folder contains detailed framework docs
- **Test Cases**: `Add_to_Cart_Test_Cases.csv` contains structured test case data
- **Requirements**: `/requirements/` folder contains test specifications

**Framework Version**: 1.0-SNAPSHOT  
**Last Updated**: February 2026  
**Maintained By**: Automation Team