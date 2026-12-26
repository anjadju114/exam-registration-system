# Exam Registration System

A web application for registering candidates for the mock entrance exam at the Faculty of Organizational Sciences (FON), University of Belgrade. Candidates choose exam terms and receive a payment slip, while administrators manage terms, prices and applications.

University project. The code and user interface are in Serbian.

## Features

**Candidates**
- Register and log in
- Browse available exam terms and current prices
- Apply for one or more terms, with the total price calculated automatically
- Receive a confirmation email with a PDF payment slip
- View their applications and cancel those still pending

**Administrators**
- Create, edit and delete exam terms
- Manage price lists with validity dates
- Search and filter applications, and view candidates by exam term
- Record payments, which confirms an application

## Tech stack

| Part | Technologies |
|---|---|
| Backend | Java 17, Spring Boot 3.2, Spring Security, JWT, Spring Data JPA, Bean Validation |
| Database | MySQL |
| PDF and email | OpenPDF, Spring Mail |
| Frontend | JSP, JavaScript (Fetch API), Bootstrap 5 |
| Build | Maven |

## Architecture

```
exam-registration-system/
├── backend/    REST API, business logic and persistence (port 8080)
└── frontend/   JSP pages that call the REST API (port 4200)
```

The backend is organized in layers: `controller` → `service` → `repository`. Converters map between JPA entities and DTOs, so the API does not expose the database model directly. Errors are handled centrally in `GlobalExceptionHandler`. Passwords are stored as BCrypt hashes, and the API is stateless, with a JWT sent in the `Authorization` header.

## Getting started

**Requirements:** JDK 17, Maven and MySQL running on `localhost:3306`. The database `prijava_prijemnog` and its tables are created on first start.

### 1. Set the environment variables

| Variable | Required | Description |
|---|---|---|
| `JWT_SECRET` | Yes | Random string of at least 32 characters |
| `DB_USERNAME` | No | MySQL user, default `root` |
| `DB_PASSWORD` | No | MySQL password, default empty |
| `MAIL_USERNAME` | No | Gmail address that sends confirmations |
| `MAIL_PASSWORD` | No | Gmail app password |

Without the mail variables the application still works, but confirmation emails are not sent.

### 2. Start the backend

Windows (PowerShell):

```powershell
cd backend
$env:JWT_SECRET = "replace-with-a-random-string-of-32-or-more-characters"
mvn spring-boot:run
```

Linux or macOS:

```bash
cd backend
export JWT_SECRET="replace-with-a-random-string-of-32-or-more-characters"
mvn spring-boot:run
```

### 3. Start the frontend

In a second terminal:

```bash
cd frontend
mvn spring-boot:run
```

Open http://localhost:4200.

### 4. Create an administrator

Register a user in the application, then change the role in MySQL:

```sql
UPDATE prijava_prijemnog.korisnik
SET tip_korisnika = 'ADMINISTRATOR'
WHERE korisnicko_ime = 'your_username';
```

Log in as an administrator, then add a price list and exam terms so that candidates can apply.

## Main API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/korisnici/registracija` | Register a candidate |
| POST | `/api/korisnici/prijava` | Log in and receive a JWT |
| GET | `/api/termini/raspolozivi` | List available exam terms |
| GET | `/api/katalozi/vazeci` | Get the current price list |
| POST | `/api/prijave` | Submit an application |
| PUT | `/api/prijave/{id}/otkazi` | Cancel an application |
| PUT | `/api/prijave/{id}/evidentiraj-uplatu` | Record a payment |
| GET | `/api/prijave/{id}/uplatnica` | Download the payment slip (PDF) |

## Possible improvements

- Automated unit and integration tests
- Stricter per-role and per-owner authorization on application endpoints
