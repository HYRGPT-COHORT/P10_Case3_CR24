# Flight Reservation System

A Spring MVC web application for searching flights, booking tickets, and managing reservations, with role-based access for users and admins.

## Tech Stack

- Java 21
- Spring MVC 5.3.x
- Spring JDBC
- Spring Security 5.8.x
- JSP + JSTL
- MySQL Connector/J
- Maven (WAR packaging)
- Apache Tomcat 9

## Project Structure

```text
src/
	main/
		java/com/deloitte/spring/
			config/
			controller/
			dao/
			dto/
			exception/
			model/
			security/
			service/
			session/
			web/form
		resources/
			db.properties
			sql.properties
		webapp/
			WEB-INF/views/
			resources/css/
	test/
		java/com/deloitte/spring/
```

## Features

- User authentication and authorization
- Flight browsing and booking flow
- Passenger details capture
- Booking confirmation
- User dashboard (bookings/tickets)
- Admin dashboard for flight management
- Centralized exception handling with custom error pages

## Prerequisites

- JDK 21 installed (`JAVA_HOME` configured)
- Maven 3.8+ installed
- MySQL 8+ installed
- Apache Tomcat 9 configured in IDE or locally

## Configuration

Update database configuration before running:

### `src/main/resources/db.properties`

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:PORT/db_name?useSSL=false&serverTimezone=UTC
db.username=YOUR_DB_USER
db.password=YOUR_DB_PASSWORD
```

### `src/main/resources/sql.properties`

Ensure SQL query keys/values are present and aligned with DAO usage.

## Database Setup

1. Create database:
	 ```sql
	 CREATE DATABASE flight_reservation_system;
	 ```
2. Create required tables (user, flight, booking, ticket).
3. Insert seed/admin data as needed.

> Tip: Keep all schema/data scripts in a `/sql` folder for easier onboarding.

## Build

```bash
mvn clean package
```

Generated artifact:
- `target/FlightReservationSystem.war`

## Run (Tomcat)

### Option 1: From IDE (recommended)
- Import project as Maven project.
- Add to Tomcat 9 server.
- Start server.

### Option 2: Deploy WAR manually
1. Copy `target/FlightReservationSystem.war` to Tomcat `webapps/`.
2. Start Tomcat.
3. Open:
	 - `http://localhost:8080/FlightReservationSystem/`

## Default Endpoints (Typical)

- `/` - Home page
- `/login` - Login
- `/signup` - Registration
- `/user/dashboard` - User dashboard
- `/admin/dashboard` - Admin dashboard

> Actual mappings depend on controller request mappings.

## Testing

Run unit tests:

```bash
mvn test
```

## Logging

Uses SLF4J + Logback.  
Add/update `logback.xml` in `src/main/resources` if custom log configuration is required.

## Security Notes

- Do not commit real DB credentials.
- Prefer environment-specific property files for local/dev/prod.
- Use strong passwords for admin accounts.
- Validate all user input on server side.


