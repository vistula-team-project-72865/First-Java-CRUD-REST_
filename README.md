# First-Java-CRUD-REST

A simple Java Spring Boot application that manages **customers** through a REST API (CRUD = Create, Read, Update, Delete).

**Student ID:** 73586

## Technologies

- Java 17
- Spring Boot 3 (spring-boot-starter-web)
- Maven
- Data stored in memory (`ArrayList` in `CustomerService`)

## Project structure

```
src/main/java/com/example/crud/
├── CrudApplication.java              – starts the application
├── model/Customer.java               – the Customer class (id, firstName, lastName, email)
├── service/CustomerService.java      – stores customers and contains the CRUD logic
└── controller/
    ├── CustomerController.java       – REST endpoints /api/customers
    ├── InfoController.java           – endpoint /api/info
```

## How to run

Requirements: Java 17 or newer, Maven (or IntelliJ IDEA).

**Option 1 – IntelliJ IDEA:** open the project folder, wait for Maven to load, then run `CrudApplication.java`.

**Option 2 – terminal:**

```bash
mvn spring-boot:run
```

The application starts at **http://localhost:8080**.

## API endpoints

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 |
| GET | `/api/customers/{id}` | Return a customer by ID | 200, 404 |
| GET | `/api/customers?name=John` | Filter customers by first or last name | 200 |
| POST | `/api/customers` | Create a customer | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204, 404 |
| GET | `/api/info` | Application information | 200 |
| GET | `/api/customers/statistics` | Total number of customers | 200 |

A request returns **400 Bad Request** when first name, last name or email is missing, or the email has no `@`.

## Example requests (curl)

```bash
# Get all customers
curl http://localhost:8080/api/customers

# Get customer with ID 1
curl http://localhost:8080/api/customers/1

# Filter by name
curl "http://localhost:8080/api/customers?name=John"

# Create a customer
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Maria","lastName":"Nowak","email":"maria.nowak@mail.com"}'

# Update customer 1
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john.new@mail.com"}'

# Delete customer 2
curl -X DELETE http://localhost:8080/api/customers/2

# Application info
curl http://localhost:8080/api/info

# Statistics
curl http://localhost:8080/api/customers/statistics
```

Example response of `GET /api/customers/1`:

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@mail.com"
}
```

All requests are also in the file `requests.http` (can be run directly in IntelliJ IDEA).

## Testing

The API was tested with the IntelliJ IDEA HTTP Client / Postman. Screenshots are in the [`doc`](doc/) folder.

## Pull Requests

- Partner's Pull Request merged into my repository: LINK_TO_PR_IN_MY_REPO
- My Pull Request merged into my partner's repository: LINK_TO_PR_IN_PARTNER_REPO
