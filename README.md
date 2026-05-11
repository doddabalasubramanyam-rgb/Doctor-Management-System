# Doctor Management System

A full-stack Doctor Management System built using Java Spring Boot and MySQL.  
This project helps manage doctors, patients, and appointments through REST APIs with a simple frontend interface.

---

## Features

- Add and manage doctors
- Add and manage patients
- Book appointments
- View all appointments with details
- Delete doctors, patients, and appointments
- REST API architecture
- MySQL database integration
- Docker support included

---

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- HTML/CSS/JavaScript
- Docker
- Lombok

---

## Project Structure

```bash
src/main/java/com/example/Hospital
│
├── controller       # REST Controllers
├── entity           # Entity Classes
├── repository       # JPA Repositories
├── services         # Business Logic
├── dto              # DTO Classes
├── config           # Configuration Files
│
└── HospitalApplication.java
```

---

## API Endpoints

### Doctor APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/doctors` | Add new doctor |
| GET | `/api/doctors` | Get all doctors |
| DELETE | `/api/doctors/{id}` | Delete doctor |

### Patient APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/patients` | Add new patient |
| GET | `/api/patients` | Get all patients |
| DELETE | `/api/patients/{id}` | Delete patient |

### Appointment APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/appointments` | Create appointment |
| GET | `/api/appointments` | Get all appointments |
| DELETE | `/api/appointments/{id}` | Delete appointment |

---

## Database Configuration

Update your `application.properties` file with your MySQL credentials.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

---

## Installation & Setup

### Clone the Repository

```bash
git clone https://github.com/your-username/Doctor-Management-System.git
cd Doctor-Management-System
```

### Run Using Maven

```bash
./mvnw spring-boot:run
```

Or on Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## Docker Setup

### Build Docker Image

```bash
docker build -t doctor-management-system .
```

### Run Docker Container

```bash
docker run -p 8080:8080 doctor-management-system
```

---

## Frontend

The frontend files are available inside:

```bash
src/main/resources/static
```

Open the application in your browser:

```bash
http://localhost:8080
```

---

## Future Improvements

- Authentication & Authorization
- Doctor availability scheduling
- Email notifications
- Dashboard analytics
- Appointment status tracking
- Admin panel

---

## Author

**Bala Subramanyam**

---

## License

This project is for educational and learning purposes.
