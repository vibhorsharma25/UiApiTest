# Scalable Java Automation Framework

A comprehensive, production-ready automation framework built with Java 17, designed to handle large-scale test execution with support for UI, API, and Database testing.

## 🏗️ Architecture Overview

This framework follows industry best practices and implements several key design patterns:

### Design Patterns Implemented

1. **Singleton Pattern**
   - `ConfigManager`: Ensures single instance of configuration management
   - `DatabaseManager`: Single instance for database connection pooling
   - `DriverManager`: Thread-safe WebDriver management

2. **Factory Pattern**
   - `DriverFactory`: Creates WebDriver instances based on browser type
   - Dynamic object creation based on runtime parameters

3. **Page Object Model (POM)**
   - `BasePage`: Common page functionality
   - Individual page classes for each application page
   - Encapsulates page elements and actions

4. **Repository Pattern**
   - `UserRepository`: Data access layer for user operations
   - Abstracts database operations from business logic

5. **Service Layer Pattern**
   - `UserService`: Business logic for API operations
   - Separates API calls from test logic

6. **Strategy Pattern**
   - Different configuration strategies per environment
   - Pluggable data providers for different sources

7. **Builder Pattern**
   - Used in API request building and test data creation

8. **Observer Pattern**
   - `TestListener`: Observes test execution lifecycle
   - `AllureTestListener`: Enhanced reporting observations

## 🚀 Technology Stack

- **Java 17**: Latest LTS version with modern language features
- **Selenium 4**: Latest WebDriver for UI automation
- **TestNG**: Flexible test runner with parallel execution support
- **RestAssured**: Fluent API for REST API testing
- **HikariCP**: High-performance JDBC connection pooling
- **SLF4J + Logback**: Comprehensive logging framework
- **Allure**: Beautiful test reporting with rich visualizations
- **Jackson**: JSON processing for API and data handling
- **Apache POI**: Excel file processing
- **OpenCSV**: CSV file handling
- **Maven**: Dependency management and build automation
- **GitHub Actions**: CI/CD pipeline automation

## 📁 Project Structure

```
src/
├── main/java/com/company/framework/
│   ├── config/
│   │   └── ConfigManager.java          # Singleton config management
│   ├── driver/
│   │   ├── DriverManager.java          # Thread-safe WebDriver manager
│   │   └── DriverFactory.java          # Factory for WebDriver creation
│   ├── pages/
│   │   ├── BasePage.java              # Base page object class
│   │   ├── LoginPage.java             # Login page object
│   │   ├── ProductsPage.java          # Products page object
│   │   └── [Other page objects...]
│   ├── api/
│   │   ├── ApiClient.java             # Repository pattern for API calls
│   │   ├── models/                    # API data models
│   │   └── services/                  # Service layer for business logic
│   ├── database/
│   │   ├── DatabaseManager.java       # Database connection management
│   │   └── UserRepository.java        # Repository pattern for data access
│   ├── utils/
│   │   └── TestDataProvider.java      # Multi-format data provider
│   └── listeners/
│       ├── TestListener.java          # Test execution observer
│       ├── AllureTestListener.java    # Allure reporting observer
│       └── ScreenshotUtil.java        # Screenshot utilities
├── test/java/com/company/tests/
│   ├── BaseTest.java                  # Base test class
│   ├── ui/                           # UI test classes
│   ├── api/                          # API test classes
│   └── database/                     # Database test classes
└── test/resources/
    ├── config-[env].properties        # Environment configurations
    ├── testdata/                      # Test data files (CSV, JSON, Excel)
    └── logback-test.xml              # Logging configuration
```

## 🔧 Setup Instructions

### Prerequisites

1. **Java 17** - Download from [OpenJDK](https://openjdk.java.net/projects/jdk/17/)
2. **Maven 3.8+** - Download from [Apache Maven](https://maven.apache.org/)
3. **Chrome Browser** - Latest version for UI testing
4. **Git** - For version control

### Installation

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd automation-framework
   ```

2. **Install dependencies:**
   ```bash
   mvn clean compile
   ```

3. **Verify setup:**
   ```bash
   mvn test -Dtest=com.company.tests.ui.LoginTest#testValidLogin
   ```

## 🏃‍♂️ Running Tests

### Basic Execution

```bash
# Run all tests with default (dev) environment
mvn clean test

# Run with specific environment
mvn clean test -Denv=qa

# Run with specific suite
mvn clean test -Dsurefire.suiteXmlFiles=testng-shard-1.xml

# Run specific test class
mvn clean test -Dtest=LoginTest

# Run specific test method
mvn clean test -Dtest=LoginTest#testValidLogin
```

### Parallel Execution

```bash
# Run with custom thread count
mvn clean test -Dparallel.threads=10

# Run with headless browsers (for CI/CD)
mvn clean test -Denv=qa -Dheadless=true
```

### Data-Driven Testing

```bash
# Tests automatically use data providers configured in each test class
# Data sources: CSV, Excel, JSON files in src/test/resources/testdata/
```

## 🔍 Test Categories

### UI Tests (`src/test/java/com/company/tests/ui/`)

- **LoginTest**: Authentication functionality
- **ProductTest**: E-commerce operations (cart, checkout, etc.)
- Uses Page Object Model with thread-safe WebDriver management
- Automatic screenshot capture on test failures

### API Tests (`src/test/java/com/company/tests/api/`)

- **UserApiTest**: CRUD operations for user management
- **ProductApiTest**: Product-related API operations
- RESTful API testing with validation and error handling
- JSON schema validation and response verification

### Database Tests (`src/test/java/com/company/tests/database/`)

- **UserDatabaseTest**: Database integrity and query validation
- Connection pooling with HikariCP for performance
- Support for multiple database types (H2, MySQL, PostgreSQL)

## 📊 Reporting

### Allure Reports

```bash
# Generate Allure report
mvn allure:report

# Serve Allure report locally
mvn allure:serve
```

### Key Reporting Features

- **Rich Visualizations**: Test execution trends, duration charts
- **Failed Test Analysis**: Screenshots, stack traces, logs
- **Test Categories**: Organized by Epic, Feature, Story
- **Environment Information**: Browser, OS, test environment details
- **Historical Trends**: Test execution history and stability metrics

## 🌍 Multi-Environment Support

The framework supports multiple environments through configuration files:

- `config.properties` - Default/Development environment
- `config-qa.properties` - QA environment
- `config-prod.properties` - Production environment

### Environment-Specific Features

- **URL Management**: Different base URLs per environment
- **Database Connections**: Environment-specific database configurations
- **Browser Settings**: Headless mode for CI/CD environments
- **Timeout Configurations**: Adjusted timeouts per environment stability
- **Logging Levels**: Different log verbosity per environment

## ⚡ Scalability Features

### Large-Scale Test Execution (15k+ tests)

1. **Test Sharding**: Tests distributed across multiple runners
   ```bash
   # Each shard runs independently
   mvn test -Dsurefire.suiteXmlFiles=testng-shard-1.xml
   mvn test -Dsurefire.suiteXmlFiles=testng-shard-2.xml
   # ... up to shard-5.xml
   ```

2. **Parallel Execution**: Thread-safe implementation
   - TestNG parallel execution at method/class/suite level
   - Thread-local WebDriver instances
   - Isolated test data per thread

3. **Resource Management**: Efficient resource utilization
   - Database connection pooling
   - WebDriver session management
   - Memory-efficient test data handling

### CI/CD Integration

The framework includes a comprehensive GitHub Actions workflow (`.github/workflows/ci.yml`) that supports:

- **Matrix Strategy**: Tests run across multiple environments and shards
- **Result Aggregation**: Allure results merged from all shards
- **Automatic Deployment**: Reports published to GitHub Pages
- **Performance Testing**: Dedicated performance test execution
- **Security Scanning**: OWASP dependency vulnerability checks

## 📈 Performance Optimizations

1. **Database Connection Pooling**: HikariCP for efficient database operations
2. **Smart WebDriver Management**: Lazy initialization and automatic cleanup
3. **Parallel Test Execution**: Configurable thread pools per test type
4. **Memory Management**: Efficient test data handling and garbage collection
5. **Selective Test Execution**: Tag-based test selection for targeted runs

## 🔒 Best Practices Implemented

### Code Quality
- SOLID principles adherence
- Comprehensive error handling and logging
- Thread-safe implementations
- Resource cleanup and memory management

### Test Design
- Independent and atomic tests
- Data-driven test approaches
- Clear test documentation with Allure annotations
- Proper test lifecycle management

### Maintenance
- Centralized configuration management
- Modular and reusable components
- Comprehensive logging for debugging
- Version-controlled test data and configurations

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver Issues**:
   ```bash
   # Update browser drivers
   mvn clean compile
   
   # Run in headless mode
   mvn test -Dheadless=true
   ```

2. **Database Connection Issues**:
   ```bash
   # Check database configuration in config-{env}.properties
   # Verify connection pool settings
   ```

3. **Test Data Issues**:
   ```bash
   # Verify test data files in src/test/resources/testdata/
   # Check file formats and data integrity
   ```

### Debug Mode

```bash
# Enable debug logging
mvn test -Dlog.level=DEBUG

# Run single test with detailed output
mvn test -Dtest=LoginTest#testValidLogin -X
```

## 🚀 Advanced Usage

### Custom Test Data Sources

The framework supports pluggable data providers:

```java
@DataProvider(name = "loginData")
public Object[][] getLoginData() {
    return TestDataProvider.getDataFromCsv("login-data.csv");
}

@DataProvider(name = "userApiData") 
public Object[][] getUserApiData() {
    return TestDataProvider.getDataFromJson("user-data.json");
}

@DataProvider(name = "excelData")
public Object[][] getExcelData() {
    return TestDataProvider.getDataFromExcel("test-data.xlsx", "UserData");
}
```

### Custom Listeners

Add custom listeners for specialized reporting or integrations:

```java
public class CustomTestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        // Custom failure handling
        // Integration with external systems
    }
}
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📞 Support

For questions and support:
- Create an issue in the GitHub repository
- Check the troubleshooting section above
- Review the comprehensive logging outputs

---

**Built with ❤️ for scalable test automation**