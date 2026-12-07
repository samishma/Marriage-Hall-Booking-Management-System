# Marriage Hall Booking Management System

## 1. Project Overview

The Marriage Hall Booking Management System is a web-based application developed to simplify and manage marriage hall booking operations. It allows users to add, view, update, and delete booking records while maintaining accurate booking information.

The system helps prevent duplicate hall bookings, validates booking details, and provides an organized interface for managing marriage hall reservations.

## 2. Key Features

- Add new marriage hall bookings.
- View all available booking records.
- Search and retrieve booking details using Booking ID.
- Update existing booking information.
- Permanently delete booking records.
- Validate customer name and hall name.
- Prevent booking dates from being in the past.
- Ensure hall capacity is greater than 50.
- Validate that rent amount is greater than zero.
- Prevent duplicate bookings for the same hall and event date, except when an existing booking is cancelled.
- Manage booking status.
- View booking information through reports and filters.
- User-friendly frontend interface.

## 3. Technologies Used

| Component | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| UI Framework | Bootstrap 5 |
| Backend | Java 21 |
| Framework | Spring Boot |
| Database | TiDB Cloud (MySQL Compatible) |
| ORM | Spring Data JPA, Hibernate |
| API | RESTful APIs |
| IDE | Eclipse / Spring Tools |
| Version Control | Git and GitHub |
| Deployment | Render |

## 4. Project Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and REST API operations.
- **Service Layer:** Contains business logic and booking validation.
- **Repository Layer:** Communicates with the database using Spring Data JPA.
- **Entity Layer:** Represents the marriage hall booking database table.
- **DTO Layer:** Handles booking data transfer and validation.
- **Frontend Layer:** Provides the user interface using HTML, CSS, JavaScript, and Bootstrap.

## 5. How to Run the Project Locally

### Prerequisites

- Java Development Kit (JDK) 21
- Eclipse IDE or Spring Tools
- Maven
- TiDB Cloud database
- Git

### Steps

1. Clone the GitHub repository:

```bash
git clone https://github.com/samishma/Marriage-Hall-Booking-Management-System.git
```

2. Open Eclipse.
3. Select **File → Import → Existing Maven Projects**.
4. Browse and select the cloned project folder.
5. Configure the required database environment variables.
6. Update Maven dependencies.
7. Run `MarriageHallBookingSystemApplication.java` as a Spring Boot App.
8. Open the application in your browser using:

```text
http://localhost:8080
```

## 7. API Endpoints

Base URL:

```text
/api/bookings
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/bookings` | Add a new booking |
| GET | `/api/bookings` | Retrieve all bookings |
| GET | `/api/bookings/{id}` | Retrieve booking by ID |
| PUT | `/api/bookings/{id}` | Update an existing booking |
| DELETE | `/api/bookings/{id}` | Permanently delete a booking |

### Validation Rules

- Customer name cannot be empty.
- Hall name cannot be empty.
- Event date must be in the future.
- Hall capacity must be greater than 50.
- Rent amount must be greater than zero.
- Booking status cannot be empty.
- The same hall cannot be booked twice for the same event date unless the previous booking is cancelled.

## 8. Core System Modules

1. **Booking Management:** Create, view, update, and delete booking records.
2. **Validation Module:** Validates user inputs and prevents invalid booking information.
3. **Hall Availability Management:** Prevents conflicting bookings for the same hall and date.
4. **Database Management:** Stores and retrieves booking details using TiDB Cloud.
5. **Reports Module:** Displays booking information using available filters and reports.

## 9. Live Demo

**Deployed Application:** https://marriage-hall-booking-management-system.onrender.com/

## 10. Screenshots


### Home Page

<img width="1897" height="1095" alt="Screenshot 2026-12-03 232042" src="https://github.com/user-attachments/assets/d1998b5f-2f11-4062-81db-53b625c93cdf" />

### Add Booking

<img width="1897" height="1091" alt="Screenshot 2026-12-03 233938" src="https://github.com/user-attachments/assets/ae9c381e-f811-430e-8efc-a21c20890704" />


### Booking Records

<img width="1713" height="647" alt="Screenshot 2026-12-03 234229" src="https://github.com/user-attachments/assets/727d5285-ed4b-4c52-83e9-ebd7fb0f5a13" />


### Update Booking

<img width="1897" height="1091" alt="Screenshot 2026-12-03 234311" src="https://github.com/user-attachments/assets/6b7bf0b6-d4e0-4d96-b270-be3afa6d60ff" />


### Booking Reports
<img width="1897" height="1095" alt="Screenshot 2026-12-03 234430" src="https://github.com/user-attachments/assets/beb0eaec-38e5-44ed-b1f5-61f00e444503" />

### Delete Booking
 <img width="1897" height="1090" alt="Screenshot 2026-12-03 235312" src="https://github.com/user-attachments/assets/18cc3e71-f5ac-43c1-ad57-bce8d53c589f" />



11. Author Details


Name: SAMISHMA
USN : 4AL24CS174 





