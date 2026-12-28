# TechCycle

**TechCycle** is a marketplace for new and second-hand laptops that connects buyers and sellers. It also provides an optional paid physical inspection service, allowing buyers to request a tester to examine a laptop before making a purchase.

TechCycle does not own or sell laptops directly. It acts as a platform connecting buyers, sellers and testers.

## Features

- Browse and search new and second-hand laptops.
- Register and log in securely using JWT authentication.
- Sellers can list laptops and manage their products.
- Buyers can send enquiries to sellers.
- Sellers can respond to buyer enquiries.
- Buyers can request paid physical laptop inspections.
- Admins can assign testers to inspection requests.
- Testers can inspect laptops and submit detailed reports.
- Buyers receive email notifications when inspection reports are submitted.
- Buyers can place orders and track their order status.
- Admins can manage users, products and platform activities.

## User Roles

| Role | Responsibilities |
|---|---|
| Buyer | Search laptops, send enquiries, request inspections, view reports and place orders. |
| Seller | List laptops, manage listings, reply to enquiries and update orders. |
| Admin | Manage users, assign testers and monitor platform activities. |
| Tester | Perform assigned laptop inspections and submit inspection reports. |

## Technology Stack

| Component | Technologies |
|---|---|
| Frontend | React, TypeScript, Tailwind CSS |
| Main Backend | Java, Spring Boot, Spring Security, Spring Data JPA |
| Main Database | MySQL |
| Notification Microservice | C#, ASP.NET Core Web API |
| Notification Database | Microsoft SQL Server |
| Authentication | Spring Security + JWT |
| API Communication | REST APIs |
| Payment Integration | Razorpay (Test Mode) |
| Version Control | Git and GitHub |

## Project Architecture

TechCycle follows a two-backend architecture.

### 1. Frontend – React

`frontend/`

- User registration and login.
- Buyer, Seller, Admin and Tester interfaces.
- Product browsing and management.
- Enquiries and order management.
- Inspection requests and report viewing.

### 2. Main Backend – Spring Boot

`backend-spring/`

Spring Boot handles the core business logic of TechCycle.

Responsibilities:

- User management and authentication using JWT.
- Product listing and management.
- Enquiries and seller replies.
- Order management.
- Inspection requests and tester assignment.
- Inspection report management.
- Inspection fee payment processing.

**Database:** MySQL

### 3. Notification Microservice – ASP.NET Core

`notification-service/`

The .NET microservice is responsible for handling email notifications.

Responsibilities:

- Receive notification requests from Spring Boot through REST APIs.
- Send email notifications to buyers when testers submit inspection reports.
- Maintain notification history.
- Track email delivery status.
- Handle failed notifications and retry attempts.

**Database:** Microsoft SQL Server

### Backend Communication

- Spring Boot acts as the main backend and issues JWT tokens during authentication.
- The ASP.NET Core service validates JWT tokens issued by Spring Boot.
- Both backends communicate through REST APIs.
- When a tester submits an inspection report, Spring Boot saves the report in MySQL.
- Spring Boot then sends a notification request to the .NET microservice.
- The .NET service stores the notification record in SQL Server and sends an email to the buyer.
- Both services maintain independent databases. No direct foreign-key relationships exist between them.

## Repository Structure

```text
TechCycle/
│
├── frontend/
│
├── backend-spring/
│
├── notification-service/
│
├── docs/
│   ├── PROJECT_SCOPE.md
│   ├── ARCHITECTURE.md
│   ├── ER_DIAGRAM.png
│   ├── DATABASE_SCHEMA.md
│   ├── API_CONTRACT.md
│   ├── WORK_SPLIT.md
│   ├── SETUP_GUIDE.md
│   ├── TEST_CASES.md
│   ├── DAILY_PROGRESS.md
│   └── DEMO_GUIDE.md
│
└── README.md
```

## Documentation

| Document | Description |
|---|---|
| `PROJECT_SCOPE.md` | MVP features and out-of-scope features |
| `ARCHITECTURE.md` | System architecture, services, databases, JWT and REST communication |
| `ER_DIAGRAM.png` | Final entity relationship diagram |
| `DATABASE_SCHEMA.md` | Database tables, columns, relationships and data types |
| `API_CONTRACT.md` | API endpoints for Spring Boot and ASP.NET Core |
| `WORK_SPLIT.md` | Team responsibilities and development plan |
| `SETUP_GUIDE.md` | Instructions to run the frontend and both backends |
| `TEST_CASES.md` | Application test cases and results |
| `DAILY_PROGRESS.md` | Daily development progress |
| `DEMO_GUIDE.md` | Project demonstration instructions |

## Team

**CDAC PGCP-AC Project**

- Ishan Khan
- Subrat Panda

## Project Objective

The objective of TechCycle is to provide a reliable platform for buying and selling new and second-hand laptops, with an optional physical inspection facility that helps buyers make more informed purchasing decisions.

The project also demonstrates the integration of two backend technologies, Java Spring Boot and ASP.NET Core, using REST APIs, JWT authentication and independent databases.
