Smart Logistics Exception & Operations Management System

A full-stack logistics management application built using Java, Spring Boot, MySQL, and JavaScript to manage shipments, track delivery statuses, handle shipment issues, and identify delayed shipments.

Features

- Shipment Management: Create, view, update, and delete shipments.
- Shipment Tracking: Search shipments using tracking numbers.
- Issue Management: Create, view, and resolve shipment-related issues.
- Delayed Shipment Detection: Automatically identify shipments whose expected delivery date has passed, excluding delivered shipments.
- Dashboard: View shipment statistics, unresolved issues, and delayed shipments.
- Input Validation: Validate required shipment details.
- Exception Handling: Handle invalid requests and application errors.

Technology Stack

Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Maven

Database

- MySQL 8.4

Frontend

- HTML
- CSS
- JavaScript
- Bootstrap

Tools

- VS Code
- Postman
- Git and GitHub

Screenshots

Dashboard

"Dashboard" (screenshots/Dashboard.png)

Shipment Management

"Shipment Management" (screenshots/Shipments_Record.png)

Issue Management

"Issue Management" (screenshots/Issue.png)


Database Configuration

1. Create a MySQL database:

CREATE DATABASE logistics_db;

2. Configure the database username and password using environment variables.

In PowerShell:

$env:DB_PASSWORD='your_mysql_password'

The application uses the "DB_PASSWORD" environment variable for database authentication.

Run Locally

1. Clone the repository:

git clone https://github.com/DipankarAhead/smart-logistics-management-system.git

2. Navigate to the project directory:

cd smart-logistics-management

3. Set the database password environment variable in your terminal.

4. Start the application:

mvn spring-boot:run

5. Open the application:

http://localhost:8080/

Main API Endpoints

Method| Endpoint| Description
POST| "/api/shipments"| Create shipment
GET| "/api/shipments"| Get all shipments
GET| "/api/shipments/{id}"| Get shipment by ID
GET| "/api/shipments/tracking/{trackingNumber}"| Track shipment
PUT| "/api/shipments/{id}/status"| Update shipment status
DELETE| "/api/shipments/{id}"| Delete shipment
GET| "/api/shipments/delayed"| Get delayed shipments
POST| "/api/issues/shipment/{shipmentId}"| Create shipment issue
GET| "/api/issues"| Get all issues
GET| "/api/issues/unresolved"| Get unresolved issues
PUT| "/api/issues/{issueId}/resolve"| Resolve an issue

What I Learned

- Building REST APIs using Spring Boot.
- Connecting Java applications with MySQL using Spring Data JPA.
- Implementing CRUD operations and entity relationships.
- Handling validation and exceptions.
- Integrating frontend JavaScript with backend REST APIs.
- Using Git and GitHub for version control.

---

Project Status: Completed MVP

Developed as a hands-on project to strengthen practical backend and full-stack development skills.