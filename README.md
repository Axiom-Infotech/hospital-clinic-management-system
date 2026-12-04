<div align="center">

# AXIOM care
### Hospital & Clinic Appointment Management System

A connected workspace for patients, doctors, receptionists and administrators.

**Built by AXIOM INFOTECH**

[Website](https://axiom-infotech.com) · [Contact](mailto:connect@axiom-infotech.com) · [GitHub](https://github.com/Axiom-Infotech)

</div>

---

## About the Project

AXIOM care helps clinics manage appointments and coordinate everyday work through four dedicated portals. Patients can find specialists and book visits, receptionists can manage registrations and check-ins, doctors can organise their schedules, and administrators can manage the clinic team and review activity.

The application includes a responsive React interface, persistent records, role-based access, appointment tracking, notifications and reporting.

## Main Features

- Four separate portals: Administrator, Patient, Doctor and Receptionist.
- Patient registration and email/password login.
- Administrator-managed doctor, receptionist and administrator accounts.
- Doctor search by name, specialisation or department.
- Available appointment slots based on working hours, breaks and unavailable dates.
- Booking, rescheduling and cancellation, with checks to prevent conflicting bookings.
- Appointment confirmation, check-in, completion and no-show tracking.
- Patient visit history, with doctors limited to their own appointments with that patient.
- Calendar-based selection of unavailable dates.
- Add, edit, deactivate and restore directory records while preserving appointment history.
- In-app notifications and profile editing.
- Dashboard charts, searchable tables, filters, pagination and CSV reports.
- A visible administrator Logout button and session restoration after refresh.

## Portals and Responsibilities

| Portal | Main functions |
| --- | --- |
| **Administrator** | Manage patients, doctors, departments, receptionists and administrators; manage appointments; review charts and export reports. |
| **Patient** | Create an account, find a specialist, book or reschedule visits, cancel eligible appointments, view appointment history and update their profile. |
| **Doctor** | View assigned appointments and patient visit history, save appointment notes, update visit status, manage weekly hours and select unavailable dates. |
| **Receptionist** | Register and manage patients, book appointments, reschedule visits, confirm bookings, check patients in and coordinate doctor schedules. |

## Application Workflow

### Account and Access Flow

1. A patient creates an account using their name, phone number, email and password.
2. An existing administrator creates accounts for doctors, receptionists and other administrators, setting an initial password for each new account.
3. The team member signs in with the saved email and initial password shared by the administrator.
4. The application opens the dashboard associated with the account's assigned role.

In the private review application, **Open administrator demo** provides an existing fictional administrator account without requiring clinic credentials. The **Hosted review** selector opens the other fictional portals.

### Appointment Flow

```mermaid
flowchart TD
    A["Find a doctor"] --> B["Choose a date and available slot"]
    B --> C["Book appointment: Pending"]
    C --> D["Confirm appointment"]
    D --> E["Check in patient"]
    E --> F["Complete visit"]
    C --> G["Reschedule or cancel"]
    D --> G
    D --> H["Mark no-show"]
```

Available slots take account of the doctor's working hours, consultation duration, breaks, blocked dates, existing appointments and the current time. The review application uses **Asia/Kolkata (IST)**. Patient changes require at least 30 minutes' notice and are subject to the appointment's status.

### Availability Flow

1. Open the Doctor portal and select **My availability**.
2. Choose **Edit availability** to set working days, start/end times, breaks and consultation duration.
3. Select dates on the calendar to mark them unavailable.
4. Click **Save availability**. New bookings respect the saved schedule.
5. Select a marked date again, or use **Remove**, to make that date available.

## Technologies Used

This repository contains two separate implementations. Use **`reviewed-app`** for the latest reviewed interface and features.

### Shared Frontend Technologies

| Technology | Purpose |
| --- | --- |
| React 18 and JavaScript | Component-based application interface |
| Vite | Development server and frontend builds |
| Tailwind CSS and custom CSS | Styling and responsive layouts |
| React Router | Navigation between portal sections |
| Axios | API requests |
| React Hook Form and Zod | Forms and input validation |
| Lucide React | Interface icons |
| React Hot Toast | Feedback and notifications |
| Recharts | Dashboard charts |

### Latest Reviewed Application — `reviewed-app`

| Technology | Purpose |
| --- | --- |
| Node.js 24+ | Runs the local review API adapter and development tools |
| SQLite through `node:sqlite` | Local persistent demo database |
| Cloudflare Worker API | API implementation used by the hosted review |
| Cloudflare D1 | Persistent database used by the hosted review |
| Drizzle schema and SQL migrations | Database schema definition and migrations |
| Node Test Runner, Vitest and Testing Library | API and interface verification |

The local review API runs alongside Vite. The hosted review uses a Worker and D1; it does not run Java or PostgreSQL.

### Original Java/PostgreSQL Implementation — `original-java-postgresql`

| Technology | Purpose |
| --- | --- |
| Java 17 and Spring Boot 3 | Backend application |
| Spring Web and Spring Data JPA | REST APIs and data access |
| Spring Security and JWT | Authentication and access control |
| Hibernate Validation and Lombok | Validation and Java model support |
| PostgreSQL 17 and Flyway | Database and migrations |
| Spring Mail and Actuator | Configurable email delivery and health checks |
| Gradle, JUnit 5 and Mockito | Builds and backend verification |
| Docker, Docker Compose and Nginx | Container-based deployment configuration |

**Version note:** the Java/PostgreSQL folder preserves the earlier implementation. It does not include every later change made to the reviewed app, such as the newer administrator onboarding and patient-history views. Run each implementation with its own frontend and backend.

## Repository Contents

| Path | Contents |
| --- | --- |
| `AXIOM_Hospital_Clinic/START_HERE.md` | Getting-started instructions and version differences |
| `AXIOM_Hospital_Clinic/reviewed-app/` | Latest reviewed application, API, migrations and tests |
| `AXIOM_Hospital_Clinic/original-java-postgresql/` | Earlier Spring Boot/PostgreSQL project with its original frontend |
| `AXIOM_Hospital_Clinic/DELIVERY_CHECKS.md` | Recorded validation and packaging details |
| `screenshots/` | Screenshots displayed at the end of this README |

If you uploaded the contents of `AXIOM_Hospital_Clinic` directly into your repository root, omit that prefix from the paths below.

## Run the Latest Reviewed App Locally

### Requirements

- Node.js **24 or newer**.
- npm, included with Node.js.
- A browser such as Chrome and an editor such as VS Code.

### Installation

```bash
git clone https://github.com/Axiom-Infotech/hospital-clinic-management-system.git
cd hospital-clinic-management-system
cd AXIOM_Hospital_Clinic/reviewed-app
npm ci
npm run dev
```

Open **http://localhost:5173**. Keep the terminal running while using the application. If the port is occupied, use the URL printed by Vite.

The first run creates a local `.review-dev.sqlite` database with fictional sample records. Hosted accounts, sessions and database contents are not included in the source download.

### Sign In and Explore

- Click **Open administrator demo** on the login screen to enter the fictional administrator portal.
- Use the **Hosted review** selector to explore Admin, Patient, Doctor and Reception portals.
- To test a personal team account, add one from the administrator's relevant directory, sign out, and sign in using its email and initial password.
- Patients can use **Create account** to register themselves.

### Tests and Build

Run from `reviewed-app`:

```bash
npm test
npm run test:ui
npm run build
```

The build produces the hosted Worker bundle and compiled frontend assets. A static frontend upload alone does not provide the appointment API or database.

To run the original Java/PostgreSQL implementation, follow the README and installation documentation inside `original-java-postgresql`.

## Verification

Recorded checks cover:

- Login, session refresh, logout and role restrictions.
- Account creation, editing, deactivation and restoration.
- Booking conflicts, rescheduling, cancellation and status changes.
- Doctor availability, blocked dates and restored slots.
- Patient-history access rules and appointment notes.
- Directory searches, filtered CSV reports and profile updates.
- Two complete interface workflow rounds, plus targeted account and calendar tests.

See the included `REVIEW_CHECKS.md` and `DELIVERY_CHECKS.md` for the detailed scope and limits of those checks.

## Demo Scope

This is a fictional clinic review project. The review role selector is intended for a private demonstration environment. Email invitations and password-reset email delivery are disabled in the reviewed app; the original Java implementation contains configurable SMTP support. A real clinic deployment requires its own hosting, access controls and data-protection review.

## Developed By

**AXIOM INFOTECH** — Website Development & Digital Marketing

- Website: [axiom-infotech.com](https://axiom-infotech.com)
- Email: [connect@axiom-infotech.com](mailto:connect@axiom-infotech.com)
- GitHub: [Axiom-Infotech](https://github.com/Axiom-Infotech)

## Website Screenshots

The screenshots below show the reviewed application with fictional demonstration records.

### Login and Demo Entry

![AXIOM care login page with administrator demo entry](screenshots/01-login.jpg)

### Administrator Portal

![Administrator dashboard with clinic statistics, charts and appointment management](screenshots/02-administrator-portal.jpg)

### Patient Portal

![Patient dashboard with appointment overview and specialist discovery](screenshots/03-patient-portal.jpg)

### Doctor Portal

![Doctor dashboard with assigned appointments and visit activity](screenshots/04-doctor-portal.jpg)

### Receptionist Portal

![Receptionist dashboard for coordinating patient visits and clinic appointments](screenshots/05-receptionist-portal.jpg)

### Doctor Availability Calendar

![Calendar used to select unavailable dates in the doctor availability form](screenshots/06-doctor-availability-calendar.jpg)
