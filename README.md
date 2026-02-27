# Spring Boot Java project

> ## WARNING: this project's API does not have any authorization

## Requirements
- Java 17
- Maven (or use included Maven Wrapper)

## How to Run
> **Note:** Before running the application, set your SMTP credentials in
> `src/main/resources/application.properties`:
> ```properties
> spring.mail.username=YOUR_EMAIL
> spring.mail.password=YOUR_APP_PASSWORD
> ```
### Windows
```bash
mvnw.cmd spring-boot:run
```

### Linux/Mac
```bash
./mvnw spring-boot:run
```

## Access
- API: `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:practicedb`
  - Username: `sa`
  - Password: *(leave empty)*
> **Note:** If you want to change any of these, you can do that in
> `src/main/resources/application.properties`
## API Documentation

### Users

#### Get all users
```
GET /api/v1/user?page=0&pageSize=10
```
Returns paginated list(with page metadata) of users sorted by creation date descending.

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| page | int | 0 | Page number |
| pageSize | int | 10 | Page size (1-100) |

Response `200 OK`:
```json
{
  "content": [
    {
      "id": 1,
      "username": "john",
      "email": "john@mail.com",
      "createdOn": "2024-01-01T10:00:00"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "number": 0,
  "size": 10
}
```

#### Search user
```
GET /api/v1/user/search?username=john
GET /api/v1/user/search?email=john@mail.com
```
Returns a single user matching username or email.

Response `200 OK`:
```json
{
  "id": 1,
  "username": "john",
  "email": "john@mail.com",
  "createdOn": "2024-01-01T10:00:00"
}
```

#### Create user
```
POST /api/v1/user
```
Request body:
```json
{
  "username": "john",
  "email": "john@mail.com"
}
```
Response `201 Created` — returns created user object.

#### Update user
```
PUT /api/v1/user/{id}
```
Request body:
```json
{
  "username": "newname",
  "email": "newemail@mail.com"
}
```
Response `200 OK` — returns updated user object.

#### Delete user
```
DELETE /api/v1/user/{id}
```
Response `204 No Content`

---

### Email

#### Send email to user
```
POST /api/v1/email/send/{userId}
```
Sends an email to the specified user and logs it as REST type.

Response `200 OK`

---

### Cron Jobs

#### Get all cron jobs
```
GET /api/v1/cron?page=0&pageSize=10
```
Returns paginated list(with page metadata) of cron jobs sorted by creation date descending.

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| page | int | 0 | Page number |
| pageSize | int | 10 | Page size (1-100) |

Response `200 OK`:
```json
{
  "content": [
    {
      "id": 1,
      "expression": "0 0/5 * * * *",
      "createdOn": "2024-01-01T10:00:00"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "number": 0,
  "size": 10
}
```

#### Create cron job
```
POST /api/v1/cron
```
Creates and immediately schedules a new cron job that sends emails to all users.

Request body:
```json
{
  "expression": "0 0/5 * * * *"
}
```
Response `201 Created` — returns created cron job object.

Cron expression format (6 fields):
```
second minute hour day month weekday
0 0/5 * * * *   → every 5 minutes
0 0 8 * * MON   → every Monday at 8:00 AM
0 0 6 * * *     → every day at 6:00 AM
```

#### Update cron job
```
PUT /api/v1/cron/{id}
```
Updates and immediately reschedules the cron job with the new expression.

Request body:
```json
{
  "expression": "0 0 8 * * *"
}
```
Response `200 OK` — returns updated cron job object.

#### Delete cron job
```
DELETE /api/v1/cron/{id}
```
Deletes and immediately cancels the cron job.

Response `204 No Content`

---

### Statistics

#### Get email statistics
```
GET /api/v1/stats?page=0&pageSize=10
```
Returns paginated email statistics per user(without page metadata), sorted by total email count descending.

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| page | int | 0 | Page number |
| pageSize | int | 10 | Page size (1-100) |

Response `200 OK`:
```json
[
  {
    "username": "john",
    "email": "john@mail.com",
    "count": {
      "rest": 15,
      "cron": 20
    },
    "first": "2024-01-01 10:00:00",
    "last": "2024-01-02 10:00:00"
  }
]
```

---
