# BNHS Web Portal — React, Spring Boot & MySQL

A full-stack school information and management portal for **Bulusan National High School (BNHS)**. The project combines a React and Vite frontend with a Java Spring Boot backend and MySQL database.

The system is designed to provide a public-facing school website alongside dedicated workspaces for students, teachers, and school administrators. It aims to centralize school announcements, admissions, enrollment, academic records, learning resources, and administrative operations.

> **Project status:** Development build. The React frontend has been initialized, while the existing Spring Boot application continues to provide the current backend and server-rendered functionality. React integration and migration are in progress.

> **Disclaimer:** This is an independent academic development project. It is not an officially approved, deployed, or endorsed system of Bulusan National High School or the Department of Education. Official school information, branding, and media should be verified and authorized before public deployment.

---

## 1. Project Objectives

- Provide a centralized online information platform for BNHS.
- Publish school announcements, news, events, and achievements.
- Allow prospective students to submit admission applications.
- Provide separate portal access for students, teachers, and administrators.
- Support student enrollment and school-year management.
- Organize grade levels, sections, subjects, and class assignments.
- Provide teachers with tools for managing academic records.
- Allow students to access released grades and learning materials.
- Maintain administrative records and audit logs.
- Provide a responsive interface accessible across desktop and mobile devices.

## 2. Technology Stack

### Frontend

| Technology | Purpose |
|---|---|
| React | Component-based user interface |
| Vite | Frontend development server and build tool |
| JavaScript | Frontend application logic |
| React Router DOM | Client-side routing |
| Axios | HTTP requests and backend communication |
| Lucide React | Interface icons |
| ESLint | JavaScript code linting |

### Backend

| Technology | Purpose |
|---|---|
| Java 17+ | Backend programming language |
| Spring Boot 3.4.1 | Backend application framework |
| Maven | Dependency and build management |
| Spring MVC | Web and request handling |
| Spring Security | Authentication and authorization |
| BCrypt | Password hashing |
| Spring Data JPA | Database operations |
| Hibernate | ORM implementation |
| Thymeleaf | Existing server-rendered frontend |

### Database

| Technology | Purpose |
|---|---|
| MySQL 8+ | Relational database |
| XAMPP MySQL | Local database environment |
| SQLyog (optional) | Database management |

### Development Tools

- Visual Studio Code
- Git and GitHub
- Node.js and npm
- Java Development Kit (JDK)
- Apache Maven
- XAMPP

---

## 3. System Architecture

The project is gradually transitioning toward a React frontend and Spring Boot backend architecture.

```text
BNHS Web Portal
│
├── Frontend
│   ├── React
│   ├── Vite
│   ├── React Router
│   ├── Axios
│   └── Lucide React
│
├── Backend
│   ├── Java
│   ├── Spring Boot
│   ├── Spring MVC
│   ├── Spring Security
│   ├── Spring Data JPA
│   └── Hibernate
│
└── Database
    └── MySQL
```

### Development Ports

| Application | Local Address |
|---|---|
| React + Vite frontend | `http://localhost:5173` |
| Spring Boot backend | `http://localhost:8080` |

The Vite development server is configured to proxy `/api` requests to the Spring Boot application. REST API integration is being implemented incrementally. Existing Thymeleaf pages remain part of the current backend application during the transition.

---

## 4. User Roles and Access Control

The system is designed around role-based access control.

| Role | Responsibilities |
|---|---|
| ADMIN | Full system administration and user management |
| REGISTRAR | Admissions, enrollment, grade levels, sections, and student records |
| CONTENT_EDITOR | School announcements, news, events, and published content |
| TEACHER | Class assignments, student academic records, and learning materials |
| STUDENT | Personal academic information, grades, and learning resources |

Access to restricted pages and operations is controlled through Spring Security.

### Public Visitors

Public visitors can access school information without signing in. Public features include:

- Home page
- About the school
- News and announcements
- School events
- Admission information
- Admission application form
- Application tracking

### Student Portal

The student workspace is intended to provide:

- Student dashboard
- Personal profile
- Enrollment information
- Grade and section information
- Released grades
- Learning materials
- School announcements
- Notifications

### Teacher Portal

The teacher workspace is intended to provide:

- Teacher dashboard
- Assigned classes and sections
- Subject information
- Student lists
- Grade submission
- Learning material management
- Relevant school announcements

### Administrator Portal

The administrator workspace is intended to provide:

- Dashboard and system overview
- User management
- Admission application management
- Student enrollment management
- Grade level and section management
- School-year management
- Subject and class assignment management
- School profile management
- Schedule management
- Announcement and content management
- Audit logs

---

## 5. Core System Modules

### 5.1 Public School Website

The public website serves as the main information platform for the school.

It includes:

- School introduction and profile
- School announcements
- News and achievements
- School events
- Admission information
- Campus information and location
- Publicly available school content

School-specific details and official media should be reviewed and approved before publication.

### 5.2 Admission Application

Prospective students can submit an admission application through the public website.

The application process is designed to support:

1. Applicant opens the admission page.
2. Applicant completes the registration form.
3. Applicant submits the required information.
4. System generates an application reference number.
5. Applicant uses the reference number to track application status.
6. Registrar reviews the application.
7. Registrar accepts or rejects the application.
8. Accepted applicants proceed through the enrollment process.

Application statuses are managed by authorized staff.

**Important account creation rule:** Submitting an admission application does not automatically create an enrolled student account. A student account is created only after the application has been accepted and the enrollment process has been completed by authorized staff.

### 5.3 Student Enrollment

The enrollment module manages accepted applicants and their transition into enrolled students.

It is designed to support:

- Student registration
- Enrollment records
- School-year assignment
- Grade-level assignment
- Section assignment
- Enrollment status tracking
- Student account creation

A student's previous enrollment records should be retained when they advance to another grade level or school year.

### 5.4 Grade Level and Section Management

The registrar manages the school's academic structure.

This includes:

- Grade levels
- Section names
- School years
- Student section assignments
- Class organization

For example, Grade 7 may contain sections such as Apple and Mango. Authorized staff can manage section names and assignments.

Changes to a student's current section should not erase historical enrollment records.

### 5.5 Academic Records and Grades

The academic records module supports teacher grade submission and student grade viewing.

The intended workflow is:

1. Teacher accesses an assigned class.
2. Teacher submits student grades.
3. Authorized staff reviews the submitted records when required.
4. Grades are released.
5. Students can view their released grades.

Students should only be able to access their own academic records.

Official grading rules, grading periods, and computation policies must be confirmed with the school before production use.

### 5.6 School Content Management

Authorized content editors and administrators can manage school announcements and other public content.

Supported content categories include:

- Announcements
- Events
- Achievements
- News
- School activities

The content management workflow supports:

- Creating posts
- Editing posts
- Drafting content
- Publishing content
- Archiving content
- Adding a cover image or video
- Assigning a content category
- Controlling the intended audience

### 5.7 Learning Materials

Teachers can provide learning resources for students.

The module is intended to support:

- Uploading learning materials
- Organizing resources
- Associating materials with classes or subjects
- Allowing authorized students to access applicable resources

Private learning materials should not be publicly accessible through unrestricted file URLs.

### 5.8 Notifications

The system includes a notification model for communicating relevant updates to portal users.

Notifications may be used for:

- Admission updates
- Enrollment information
- Grade releases
- School announcements
- Other account-related updates

External email and SMS delivery are not yet configured.

### 5.9 Audit Logs

The audit log module records selected administrative activities.

It is intended to help administrators review important system actions, such as changes to records and administrative operations.

---

## 6. Admission and Enrollment Workflow

```text
Applicant
   │
   ▼
Submit Admission Application
   │
   ▼
Generate Reference Number
   │
   ▼
Application Under Review
   │
   ├── Rejected
   │      └── Application Status Updated
   │
   └── Accepted
          │
          ▼
     Complete Enrollment
          │
          ▼
     Assign Grade and Section
          │
          ▼
     Create Student Account
          │
          ▼
     Provide Initial Login Credentials
          │
          ▼
     Student Changes Temporary Password
          │
          ▼
     Access Student Portal
```

The workflow separates application submission from confirmed enrollment to avoid treating every applicant as an enrolled student.

---

## 7. Authentication and Security

The existing backend uses Spring Security for authentication and authorization.

Security-related features include:

- Password hashing using BCrypt
- Role-based access control
- Protected portal routes
- Restricted administrative operations
- Access-controlled private documents
- Access-controlled learning materials
- Server-side validation

### File Storage

Uploaded files are separated according to their intended visibility.

| File Type | Storage Purpose |
|---|---|
| Public images and media | Public website content |
| Private admission documents | Restricted staff access |
| Learning materials | Authorized student and teacher access |

Supported image extensions include:

- JPG
- JPEG
- PNG
- WEBP

Supported media extensions include:

- MP4
- WEBM

Uploaded files should be validated before storage. Private documents should be served through authorized application endpoints rather than exposed as unrestricted public files.

---

## 8. Database Structure

The backend uses Spring Data JPA and Hibernate to manage relational data in MySQL.

The existing project includes the following domain models:

| Model | Description |
|---|---|
| AdmissionApplication | Stores applicant information and application status |
| AuditLog | Stores selected administrative activity records |
| ClassAssignment | Connects teachers with classes or subjects |
| ContentPost | Stores announcements, news, and other content |
| GradeLevel | Represents academic grade levels |
| GradeRecord | Stores student academic records |
| LearningMaterial | Stores learning resource information |
| PortalNotification | Stores portal notifications |
| PortalRole | Represents user roles |
| PortalUser | Stores portal user accounts |
| SchoolProfile | Stores school profile information |
| SchoolSchedule | Stores school schedules |
| SchoolSection | Represents class sections |
| SchoolYear | Stores academic school-year information |
| StudentEnrollment | Stores student enrollment records |
| Subject | Represents academic subjects |

Repositories are implemented for database access through Spring Data JPA.

The database schema is managed through JPA entities and application configuration. The actual database name and credentials should match the local environment configuration.

---

## 9. Project Setup and Installation

### Prerequisites

Install the following before running the project:

- JDK 17 or newer
- Apache Maven
- Node.js and npm
- MySQL
- Git
- Visual Studio Code (recommended)

### Step 1: Clone the Repository

```powershell
git clone https://github.com/joseph09123/bnhs-web.git
```

Navigate to the project directory:

```powershell
cd bnhs-web
```

### Step 2: Configure the Database

1. Start MySQL through XAMPP or your installed MySQL service.
2. Open your database management tool.
3. Create the database configured in `src/main/resources/application.properties`.
4. Configure the database connection credentials.

Example database creation:

```sql
CREATE DATABASE bnhs_portal_spring;
```

Check the actual database name in `application.properties` before running the application.

### Step 3: Configure Environment Variables

The application uses an environment variable for the database password.

In PowerShell, you can temporarily set it for the current terminal:

```powershell
$env:DB_PASSWORD = "your_mysql_password"
```

Use your actual local MySQL password. Avoid committing real credentials to GitHub.

### Step 4: Install Frontend Dependencies

Open a terminal and navigate to the frontend directory:

```powershell
cd frontend
```

Install the dependencies:

```powershell
npm install
```

Start the React development server:

```powershell
npm run dev
```

Open the frontend in your browser:

```text
http://localhost:5173
```

### Step 5: Run the Spring Boot Backend

Open another terminal at the project root:

```powershell
mvn spring-boot:run
```

The backend will run at:

```text
http://localhost:8080
```

Both applications must be running during local frontend-backend development.

### Step 6: Run Backend Tests

From the project root:

```powershell
mvn clean test
```

---

## 10. Frontend Dependencies

The React frontend was initialized using Vite.

The main dependencies include:

```text
react
react-dom
vite
react-router-dom
axios
lucide-react
```

To install the additional frontend packages manually:

```powershell
npm install react-router-dom axios lucide-react
```

The frontend source is organized to separate pages, reusable components, layouts, services, and routing.

---

## 11. API Integration

The planned frontend-backend communication uses HTTP requests from React to Spring Boot.

Axios is included for API communication.

The Vite development server is intended to forward requests beginning with `/api` to:

```text
http://localhost:8080
```

API endpoints, request validation, authentication handling, and session or CSRF behavior must be implemented and verified before the React frontend can fully replace the existing Thymeleaf pages.

The existing server-rendered backend remains part of the development application during this transition.

---

## 12. Project Structure

```text
bnhs-web/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── assets/
│   │   ├── components/
│   │   ├── layouts/
│   │   ├── pages/
│   │   │   ├── public/
│   │   │   ├── student/
│   │   │   ├── teacher/
│   │   │   └── admin/
│   │   ├── services/
│   │   ├── hooks/
│   │   ├── context/
│   │   ├── routes/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── index.css
│   │   └── main.jsx
│   │
│   ├── package.json
│   ├── package-lock.json
│   └── vite.config.js
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/bnhs/portal/
│   │   │       ├── BnhsPortalApplication.java
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── images/
│   │       │   ├── js/
│   │       │   └── uploads/
│   │       └── templates/
│   │           ├── fragments/
│   │           ├── admin/
│   │           ├── student/
│   │           ├── teacher/
│   │           └── public pages
│   │
│   └── test/
│       └── java/
│           └── com/bnhs/portal/
│
├── data/
├── private-documents/
├── .gitignore
├── README.md
└── pom.xml
```

*Note: This is a representative structure. Some folders, files, and React pages are still being developed.*

---

## 13. Development Status

| Component | Status |
|---|---|
| Spring Boot application | Existing development build |
| MySQL integration | Existing configuration |
| Spring Data JPA entities and repositories | Implemented |
| Spring Security | Existing implementation |
| Thymeleaf public pages | Existing implementation |
| Administrative pages | Existing implementation |
| Student and teacher server-rendered pages | Existing implementation |
| File storage service | Existing implementation |
| React + Vite setup | Initialized |
| React project folder structure | Initialized |
| React public pages | Pending development |
| React student portal | Pending development |
| React teacher portal | Pending development |
| React administrator portal | Pending development |
| REST API integration | In progress |
| React authentication integration | Pending development |
| Complete Thymeleaf-to-React migration | In progress |
| External email/SMS notifications | Not configured |
| Production deployment | Not ready |

---

## 14. Known Limitations and Future Improvements

The following items require additional implementation, testing, or confirmation:

- Complete React page development and integration.
- Implement and document the REST API endpoints.
- Integrate React authentication with the existing Spring Security configuration.
- Verify session handling, CSRF protection, and role-based API authorization.
- Configure email or SMS notifications.
- Implement a dynamic admission document checklist.
- Add support for multiple images in school posts and galleries.
- Complete student and teacher profile management.
- Complete attendance and timetable functionality.
- Confirm official grading rules and academic computation policies.
- Verify official school information, campus details, and media assets.
- Perform broader functional, security, and usability testing.
- Prepare production deployment and backup procedures.

---

## 15. Development Guidelines

- Keep frontend components reusable and organized.
- Separate frontend pages, layouts, and API services.
- Keep backend business logic in appropriate service classes.
- Use repositories for database operations.
- Validate input on both the frontend and backend.
- Enforce authorization on the backend rather than relying only on hidden frontend pages.
- Never expose private documents through unrestricted public links.
- Do not commit database passwords, private documents, or uploaded user data.
- Preserve historical student enrollment and academic records.
- Test changes before committing them to the main branch.
- Verify school-specific information before presenting it as official.

---

## 16. Git Workflow

Check the current changes:

```powershell
git status
```

Stage the files you intend to commit:

```powershell
git add README.md
```

Commit the README update:

```powershell
git commit -m "docs: update README for React and Spring Boot architecture"
```

Push to GitHub:

```powershell
git push origin main
```

For frontend changes, stage the frontend separately:

```powershell
git add frontend
git commit -m "feat: initialize React and Vite frontend"
git push origin main
```

---

## 17. Repository Information

**Project Name:** BNHS Web Portal

**Project Type:** Full-Stack School Information and Management System

**Frontend:** React + Vite

**Backend:** Java + Spring Boot

**Database:** MySQL

**Repository:** [https://github.com/joseph09123/bnhs-web](https://github.com/joseph09123/bnhs-web)

**Developers:** Joseph Cresencio
                T
**Academic Program:** Bachelor of Science in Information Technology (BSIT)

---

## 18. License and Usage

This project is developed for educational and academic purposes.

School branding, official documents, photographs, and other materials remain subject to their respective owners' permissions. Obtain appropriate authorization before using or publishing official school assets.

The project should not be considered a production-ready school management system until its functionality, security, data handling, and school-specific requirements have been reviewed and approved.
