# BNHS Web Portal — Spring Boot / Maven

A Java-based rebuild of the Bulusan National High School website and integrated information portal. This project follows the supplied **BNHS Web Portal Revised Proposal** and the subsequent agreed design decisions: separate role workspaces, application-to-enrollment workflow, registrar-managed sections, and one school news/media publishing tool.

> **Important:** This is a development build for review and testing, not an officially approved or production-deployed DepEd/BNHS system. School-specific facts, admission rules, grading policies, data-retention rules, and staff permissions must be confirmed by authorized school representatives before real use.

## Technology

- Java 17+
- Spring Boot 3.4.1
- Maven
- Spring MVC + Thymeleaf
- Spring Security + BCrypt
- Spring Data JPA / Hibernate
- MySQL 8+ (XAMPP MySQL is suitable)
- HTML, CSS, JavaScript

## Implemented modules

### Public website
- Responsive homepage, About page, News & Events listing, and post detail pages.
- Supplied BNHS emblem artwork included in `static/images/bnhs-seal.jpg`.
- School profile fields are editable by authorized staff; unverified history, vision, mission, values, and contact details are not invented.
- Public posts are loaded from the database.
- Admission information, application submission, generated reference number, and application tracking.

### Unified News & Media CMS
- Create posts with title, caption/context, category, audience, and one photo or video attachment.
- Categories: Announcement, Achievement, Event, News, Activities, Admissions, Other.
- Audiences: Public, Students, Teachers, All Portals.
- Draft, Publish, and Archive status.
- Featured-post flag is stored for future homepage placement logic.
- Teachers can publish text announcements to their assigned sections only.

### Admissions and enrollment
- Public applicant form and optional private supporting document upload.
- Unique application reference number.
- Applicant status tracking using both reference number and email.
- Staff review and status changes with internal review note and audit entry.
- Only an Accepted application can be converted through the enrollment workflow.
- Enrollment confirmation creates a student login and an enrollment record for the selected school year, grade level, and section.
- A temporary password is generated for the newly enrolled student; the first login forces a password change.
- Application submission alone does **not** create an enrolled student account.

### Administrator / Registrar
- Dashboard and recent application list.
- Admission review and private document download.
- School profile editor.
- Post/media management.
- School-year creation and activation.
- Grade levels 7–12 seeded as editable starting records.
- Registrar-managed section creation, naming, capacity, adviser assignment, rename, and activation/deactivation.
- Subject creation and teacher-to-section/subject assignment.
- Student section assignment with school-year, grade, capacity, and duplicate-enrollment checks.
- Promotion/retention rollover creates a new school-year placement and preserves the previous enrollment record.
- Portal account creation and activation/deactivation.
- Submitted-grade review and release.

### Teacher Portal
- Separate authenticated dashboard.
- Assigned class/section/subject list and active student roster.
- Grade encoding only when the student belongs to the teacher's assigned section and school year/subject.
- Draft grade submission for review.
- Learning-material upload for assigned section/subject.
- Class-specific announcement publishing.

### Student Portal
- Separate authenticated dashboard.
- Enrollment history.
- Own released grades only.
- Announcements targeted to the student's section or student audience.
- Learning materials limited to the student's active section; file downloads are served through an authorization-checked route.

### Security and accountability
- Role-based access: ADMIN, REGISTRAR, CONTENT_EDITOR, TEACHER, STUDENT.
- Content editors can manage posts without access to admissions, users, or academic setup.
- Registrars can manage admissions and academic setup but cannot manage administrator accounts.
- BCrypt password hashing.
- Private storage for admission documents and learning materials; public media is stored separately.
- Upload extension/size checks and randomized stored filenames.
- Audit entries for important admissions, account, content, section, enrollment, grade, and material actions, with an administrator-only audit log page.

## Important workflow decisions

1. **Applicant account vs. student account:** an applicant receives a reference number and can track an application. A regular student account is created only after staff mark the application Accepted and complete enrollment confirmation.
2. **Sections:** section names such as Apple or Mango are data configured by the Registrar/Admin for a particular school year and grade. They are not hard-coded in Java.
3. **School-year history:** each section and student enrollment belongs to a school year. Promotion/retention creates a new placement instead of overwriting the old one.
4. **Grade release:** teachers encode and submit; authorized administrators review and release. Students can see only released grades belonging to their own account.
5. **Content publishing:** school staff create one post with context and a photo/video, choose a category and audience, then save as draft or publish. The public news feed reads published PUBLIC posts from the database.

## Requirements

- JDK 17 or newer
- Maven 3.8+
- MySQL 8+ or XAMPP MySQL
- SQLyog (optional database client)

Check in PowerShell:

```powershell
java -version
mvn -version
```

## First-time setup (Windows / VS Code)

### 1. Create a separate development database

Do not point this new Spring Boot project at the old Laravel database during initial testing. In SQLyog, create:

```sql
CREATE DATABASE bnhs_portal_spring
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

The default connection already targets `bnhs_portal_spring`.

### 2. Configure the database

Open `src/main/resources/application.properties`. The defaults are:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bnhs_portal_spring?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Manila
spring.datasource.username=root
spring.datasource.password=
```

If your MySQL root account has a password, set it in your local environment or update the local properties file. Do not commit credentials to GitHub.

### 3. Create the first administrator

The application creates the first administrator only when both environment variables are supplied and the username does not already exist. In PowerShell, in the same terminal where you will start Spring Boot:

```powershell
$env:BNHS_ADMIN_USERNAME = "admin"
$env:BNHS_ADMIN_PASSWORD = "Use-A-Strong-Unique-Password-Here"
```

Use a unique password of at least 12 characters. Do not use the example password literally. The password is stored as a BCrypt hash.

### 4. Build and run

From the folder containing `pom.xml`:

```powershell
mvn clean test
mvn spring-boot:run
```

Open:

- Public website: `http://localhost:8080`
- Portal login: `http://localhost:8080/login`
- Admin dashboard: `http://localhost:8080/admin`

Stop the server with `Ctrl + C`.

If `mvn` is not recognized, install Apache Maven and reopen the VS Code terminal. Do not run Composer or Artisan; this is the Java/Maven project.

## Initial administrator setup checklist

After signing in:

1. Open **School Profile** and enter only school details confirmed by BNHS.
2. Open **Academic Structure** and create the current school year (for example, the actual year approved by the school).
3. Confirm grade levels and create the school's actual sections (e.g. Grade 7 – Apple, Grade 7 – Mango). Names in this example are illustrative.
4. Create teacher and registrar accounts under **Accounts**. Give credentials privately.
5. Add subjects and assign teachers to their actual sections/subjects.
6. Set up admission instructions and requirements after the school confirms them. (The form currently captures initial applicant information and one optional supporting document; detailed requirement configuration is not yet a full checklist builder.)
7. Publish approved school posts using **News & Media**.
8. Review applications. Mark an applicant Accepted only after official review. Use the enrollment action to select the school year, grade, and section and create the student account.
9. Give the generated one-time credentials directly to the verified student/guardian. The student must change the temporary password on first login.
10. Teachers encode grades and submit them. Authorized staff release them after review.

## Upload handling

- Public post media: `./data/uploads` (served as `/uploads/...`).
- Admission documents and learning materials: `./data/private-documents` (not directly exposed as static files; access is checked by controller routes).
- Default limits: 25 MB for public media and 10 MB for admission documents/private learning materials.
- Allowed admission/private file extensions: PDF, JPG, JPEG, PNG, DOC, DOCX, PPT, PPTX, XLS, XLSX.
- Allowed public media extensions: JPG, JPEG, PNG, WebP, MP4, WebM. Videos and images are previewed in public post cards and detail pages.

Back up both the database and `data/` before moving or deploying the application.

## Database model overview

Core tables are created/updated by JPA entities:

- `portal_users`
- `school_profile`
- `content_posts`
- `admission_applications`
- `school_years`, `grade_levels`, `school_sections`
- `student_enrollments`
- `subjects`, `class_assignments`
- `grade_records`
- `learning_materials`
- `school_schedules`, `portal_notifications`
- `audit_logs`

The application uses foreign-key-like ID relationships in the domain for some modules; a formal ERD and stronger database-level foreign keys are recommended before production deployment.

## Known gaps / items that must not be mistaken as complete

This is a substantial functional development build, but it is **not yet production-ready** and should not be represented as perfect or officially approved. The following still require implementation or school confirmation:

- SMTP/email/SMS notifications are not configured. In-portal notifications can be sent to student or teacher accounts; application status changes are visible through tracking, and temporary account credentials are shown once to authorized staff after enrollment.
- The application requirements are not yet configurable as a dynamic per-period checklist; the public form currently supports one optional document.
- Multiple photo attachments/albums, public attachment download controls, scheduled publishing, and full gallery management are not yet complete. The CMS supports one media attachment per post, post editing, draft/publish/archive, and category/audience.
- Detailed grade computation, grading periods, report cards, correction/appeal workflow, and promotion eligibility rules must be confirmed and implemented to BNHS policy. Grade entry currently stores a numeric grade (0–100) and a grading-period label.
- Student/teacher profile editing, full timetable/schedule management, notification preferences, and attendance are not complete.
- School history, vision, mission, core values, actual SHS strands, section names, contact information, and campus photos/video need official source material and school approval.
- The supplied seal image has a seasonal background. Replace it with an approved clean school seal file if the school provides one.
- There is no production deployment, TLS, backup automation, retention/disposal policy, external security audit, load test, or school acceptance test in this package.

## Development safety notes

- `spring.jpa.hibernate.ddl-auto=update` is for local development only. For production, use reviewed versioned database migrations (e.g. Flyway) and a controlled deployment process.
- Do not use real student records or personal documents during development. Use synthetic test data.
- Do not publish student photos, names, grades, or admission information without proper school authorization and consent.
- Do not expose private applicant/student documents by placing them in `static/` or public `/uploads/` storage.
- The system must be reviewed against applicable DepEd and Philippine data-privacy requirements before real use.

## Project structure

```text
src/main/java/com/bnhs/portal/
  config/       Security, bootstrap data, resource configuration
  controller/  Public, admin, teacher, student, and account controllers
  model/       JPA entities and role/status enums
  repository/  Spring Data repositories
  service/     File storage, audit, and user authentication services
src/main/resources/
  templates/   Public pages and role-specific dashboards
  static/      CSS, JavaScript, and supplied school emblem artwork
```
