# petstore-api-test

Automated API tests for the [Swagger Petstore API](https://petstore.swagger.io/) using **Java**, **JUnit 5**, **RestAssured**, and **Allure**.

---

### Project Structure

```text
src
├── main
│   └── java
│       └── com.petstore.api
│           ├── client        # Base REST client & request configuration
│           ├── config        # API & test configuration
│           ├── constants     # Constants
│           ├── enums         # Enums
│           ├── model         # POJO models
│           └── service       # API service layer
└── test
    └── java
        └── com.petstore.api
            ├── factory       # Test data factories
            ├── steps         # Business-level API steps (test orchestration)
            └── tests
                ├── base      # Base test setup
                └── crud      # API tests
```

### Prerequisites

Before running the tests locally, make sure you have:

- **Java 21 (Temurin)** installed
- **Git** installed
- **Lombok** plugin installed in your IDE (e.g., IntelliJ IDEA) to properly process Lombok annotations
- **Allure CLI** installed locally (optional but recommended to view reports):

  **MacOS (via Homebrew):**
   ```bash
   brew install allure
   ```
  **Windows (via Scoop or Chocolatey):**
   ```bash
   scoop install allure
   ```
  or
   ```bash
   choco install allure
   ```
  **Verify installation:**
   ```bash
   allure --version
   ```

### Quick Start

1. Clone the repo:
```bash
git clone https://github.com/staserbin/petstore-api-test.git cd petstore-api-test
```
2. Make Gradle wrapper executable (Linux/macOS):
```bash
chmod +x gradlew
```
3. Run all tests:
```bash
./gradlew clean test
```
4. Generate Allure report:
```bash
./gradlew allureReport
./gradlew allureServe
```