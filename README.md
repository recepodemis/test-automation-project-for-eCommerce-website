# Test Automation Project for E-Commerce Website

## Project Overview
This project contains a comprehensive test automation suite for an e-commerce platform. It is designed to ensure the quality and reliability of both the backend API and the frontend UI.

The project is divided into two main modules:
*   **`api-test`**: Backend API testing using Java and RestAssured.
*   **`ui-test`**: Frontend UI testing using TypeScript and Playwright.

## Architecture
The project follows a modular architecture, separating API and UI tests into distinct directories with their own dependency management and test runners.

```mermaid
graph TD
    Root[Project Root]
    Root --> API[api-test]
    Root --> UI[ui-test]
    
    API --> Java[Java 23]
    API --> Maven[Maven]
    API --> RA[RestAssured]
    API --> JUnit[JUnit 5]
    
    UI --> TS[TypeScript]
    UI --> Node[Node.js]
    UI --> PW[Playwright]
```

## Technologies & Tools

### API Automation (`api-test`)
*   **Language**: Java 23
*   **Build Tool**: Maven
*   **Test Runner**: JUnit 5
*   **API Library**: RestAssured (v5.5.6)
*   **Reporting**: Allure Report
*   **Utilities**:
    *   Lombok (Boilerplate reduction)
    *   Jackson Databind (JSON processing)
    *   Log4j2 / SLF4J (Logging)
    *   Hamcrest (Assertions)

### UI Automation (`ui-test`)
*   **Language**: TypeScript
*   **Runtime**: Node.js
*   **Framework**: Playwright
*   **Reporting**: Playwright HTML Report

## Prerequisites
Before running the tests, ensure you have the following installed:
*   **Java Development Kit (JDK) 23**: [Download JDK](https://www.oracle.com/java/technologies/downloads/)
*   **Maven**: [Download Maven](https://maven.apache.org/download.cgi)
*   **Node.js** (LTS version recommended): [Download Node.js](https://nodejs.org/)

## Installation

### 1. API Tests Setup
Navigate to the `api-test` directory and install dependencies:
```bash
cd api-test
mvn clean install -DskipTests
```

### 2. UI Tests Setup
Navigate to the `ui-test` directory and install dependencies:
```bash
cd ui-test
npm install
```

## Running Tests

### API Tests
To run all API tests:
```bash
cd api-test
mvn test
```

### UI Tests
To run all UI tests (headless mode by default):
```bash
cd ui-test
npx playwright test
```

To run UI tests in UI mode (interactive):
```bash
cd ui-test
npx playwright test --ui
```

## Reporting

### API Test Reports (Allure)
After running the API tests, you can generate and view the Allure report:

1.  **Generate Report**:
    ```bash
    mvn allure:report
    ```
2.  **Serve Report** (opens in browser):
    ```bash
    mvn allure:serve
    ```

### UI Test Reports (Playwright)
Playwright automatically generates an HTML report after the test run. To view it:

```bash
npx playwright show-report
```
