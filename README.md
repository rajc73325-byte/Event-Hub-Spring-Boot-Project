# EventHub – Event Management System

EventHub is a web-based Event Management System developed using Java and Spring Boot. It allows users to register, log in, manage events, and book event tickets.

The project also includes an AI Assistant powered by Google Gemini to answer user questions.

## 🚀 Features

- User Registration and Login
- JWT-based Authentication
- Role-Based Authorization
- Admin Event Approval
- Organiser Event Management
- Customer Event Browsing
- Online Ticket Booking
- My Bookings Management
- Email Notifications
- AI Assistant powered by Google Gemini
- RESTful APIs

## 🛠️ Technologies Used

**Backend**
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- REST APIs
- JWT Authentication

**Database**
- MySQL

**Tools**
- Spring Tool Suite (STS)
- Postman
- Maven
- Git and GitHub

**AI Integration**
- Google Gemini API

## 👥 User Roles

- **Admin:** Approves and manages events.
- **Organiser:** Registers and manages events.
- **Customer:** Browses approved events and books tickets.

## ⚙️ Configuration

Before running the project, configure these environment variables:

- `DB_PASSWORD`
- `GMAIL_USERNAME`
- `GMAIL_APP_PASSWORD`
- `GOOGLE_API_KEY`

Update the database URL and username in `application.properties` according to your local MySQL configuration.

## ▶️ How to Run

1. Clone this repository.
2. Import the project into Spring Tool Suite or Eclipse.
3. Create the MySQL database.
4. Configure the required environment variables.
5. Update database configuration if required.
6. Run `EventhubSpringBootBackendApplication.java`.

The application runs on port `9181`.

## 👨‍💻 Developer

**Raj Chauhan**

Java Backend / Full Stack Developer

GitHub: [rajc73325-byte](https://github.com/rajc73325-byte)
