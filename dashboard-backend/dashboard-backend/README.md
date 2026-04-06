# Personal Finance Dashboard - Zorvyn Assignment

### Project Overview
A Spring Boot-based financial management system that allows users to track income and expenses with Role-Based Access Control (RBAC).

### Key Features
- **RBAC (Role-Based Access Control):** - **ADMIN:** Full access (Add, View, Delete records).
    - **ANALYST:** View access to records and financial insights.
    - **VIEWER:** Restricted read-only access.
- **Dynamic Dashboard:** Real-time Net Balance calculation.
- **Clean Architecture:** Separation of concerns using Controller, Service, and Repository layers.

### Tech Stack
- **Backend:** Java (Spring Boot), Spring Data JPA
- **Database:** MySQL
- **Frontend:** HTML5, CSS3 (Bootstrap 5), JavaScript (Fetch API)

### Setup Instructions
1. Clone the project and open in IntelliJ/Eclipse.
2. Configure your database in `src/main/resources/application.properties`:
    - `spring.datasource.url=jdbc:mysql://localhost:3306/finance_db`
    - `spring.datasource.username=YOUR_USERNAME`
    - `spring.datasource.password=YOUR_PASSWORD`
3. Run the application.
4. Access the dashboard at: `http://localhost:8081/`

### Assumptions
- Role is passed as a request parameter (`?role=ADMIN`) for demonstration purposes in this prototype.