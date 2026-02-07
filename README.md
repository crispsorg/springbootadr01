# springbootadr01



## Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+

### Build

```bash
./mvnw clean package
```

### Run

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

### Test

```bash
./mvnw test
```

## API Endpoints

- `GET /api/items` - List all items
- `GET /api/items/{id}` - Get item by ID
- `POST /api/items` - Create item
- `DELETE /api/items/{id}` - Delete item
- `GET /api/items/health` - Health check

## Project Structure

```
springbootadr01/
├── src/
│   ├── main/
│   │   ├── java/com/example/springbootadr01/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── service/
│   │   │   └── Application.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## License

MIT
