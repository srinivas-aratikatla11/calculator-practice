# Demo Calculator — Spring Boot CI/CD App

A simple Spring Boot REST calculator with a web UI.
Built for practicing CI/CD with Maven, SonarQube, Nexus, and EC2.

## Tech Stack
- Java 21 (OpenJDK)
- Spring Boot 3.2.5
- Maven
- HTML/CSS/JS frontend (served by Spring Boot)

## Local Run

```bash
mvn spring-boot:run
# Open: http://localhost:8080
```

## Build JAR

```bash
mvn clean package -DskipTests
# JAR: target/calculator-app.jar
```

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/` | Web UI |
| GET | `/api/calculator/health` | Health check |
| POST | `/api/calculator/calculate` | Calculate (JSON body) |
| GET | `/api/calculator/add?num1=10&num2=5` | Quick add |
| GET | `/api/calculator/subtract?num1=10&num2=5` | Quick subtract |
| GET | `/api/calculator/multiply?num1=10&num2=5` | Quick multiply |
| GET | `/api/calculator/divide?num1=10&num2=5` | Quick divide |
| GET | `/api/calculator/power?num1=2&num2=10` | Quick power |

## POST Body Example

```json
{
  "num1": 10,
  "num2": 5,
  "operation": "add"
}
```

## Customization Guide

- **Change colors**: Edit `--primary-color` in `src/main/resources/static/css/style.css`
- **Add logo**: Put image in `src/main/resources/static/images/` and uncomment the `<img>` tag in `index.html`
- **Add new operations**: Add case in `CalculatorService.java` and a button in `index.html`
- **Change port**: Edit `server.port` in `application.properties`

## CI/CD Pipeline

See `DEPLOYMENT.md` for full guide.
