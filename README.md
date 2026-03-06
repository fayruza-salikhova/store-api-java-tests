# STORE API JAVA TESTS

Automation project for testing FakeStore API (https://fakestoreapi.com) using Java, Maven, JUnit5, RestAssured, AssertJ, and Allure.

## Project Structure

- `src\test\java\com\store\qa\api` - API test classes
- `src\test\java\com\store\qa\models` - JSON models
- `src\test\java\com\store\qa\utils` - Utility classes
- `pom.xml` - Maven configuration

## Tech Stack

- Java 25
- Maven
- JUnit 5
- RestAssured
- AssertJ
- Jackson
- Allure

## How to Run Tests

```bash
# Run all tests
mvn clean test
# Generate and serve Allure report
allure serve target/allure-results
```