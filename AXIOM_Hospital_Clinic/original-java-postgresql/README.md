# AXIOM care — Hospital & Clinic Appointment Management

A connected React + Spring Boot + PostgreSQL appointment application with independent patient, doctor, receptionist and administrator workspaces. Fictional demo records only. No medical diagnosis, prescriptions or treatment recommendations.

## Technology

- React 18.3.1, Vite 8.3.8, JavaScript, Tailwind CSS 3.4.17
- React Router, Axios, Lucide React, React Hook Form, Zod, React Hot Toast, Recharts
- Java 17, Spring Boot 3.5.16, Gradle wrapper 8.14.3
- Spring Web, JPA, Security, Validation, Mail, Actuator, JJWT, Lombok
- PostgreSQL 17, Flyway migrations, BCrypt password hashing
- Docker Compose and Nginx

Exact frontend dependencies are pinned in `frontend/package.json` and `package-lock.json`. Spring Boot dependency management pins its compatible backend libraries; JWT is pinned explicitly in `backend/build.gradle`.

## Start with Docker

1. Install Docker Desktop with Compose v2.
2. Copy `.env.example` to `.env` and replace the database password, JWT secret (at least 32 random characters) and local demo password.
3. For the local demonstration set `DEMO_SEED=true` and keep `SECURE_COOKIE=false` on HTTP.
4. Run `docker compose up --build -d` from this folder.
5. Visit `http://localhost:8088`.
6. Use `admin@axiom.test`, `doctor1@axiom.test`, `reception1@axiom.test` or `patient1@axiom.test`, with your chosen `DEMO_PASSWORD`.

See [installation](documentation/INSTALLATION.md) for native Java/Node/PostgreSQL setup, Windows commands and troubleshooting.

## What works

- Real login, patient registration, short-lived JWT access tokens held in memory, rotating and revocable HTTP-only refresh cookies, logout and optional email-based password reset.
- Server-side role checks and record ownership checks; patient data and assigned doctor appointment isolation.
- Doctor, patient, receptionist and department create/edit/deactivate workflows. Deactivation preserves appointment history; restore through Edit with “Show inactive”.
- Independent weekly doctor hours, duration, breaks and unavailable dates. Available slot calculation excludes occupied intervals and past times.
- Transactional booking, atomic rescheduling, status transitions and cancellation. Doctor row locking serializes concurrent bookings and a PostgreSQL partial unique index independently rejects duplicate occupied slots.
- Persisted in-app notifications and read state, after-commit optional SMTP notifications, audit records, database-derived dashboards and filtered CSV reports.
- Responsive navigation, search/filtering, pagination, visible validation, loading, error/empty states and keyboard-accessible modal controls.

## Verification

See [test report](documentation/TEST_REPORT.md) for executed checks and limits. Never run the integration suite against a live clinic database. Docker and external SMTP/TLS need verification on the target deployment host; do not assume they passed from source configuration alone.

## Deployment boundaries

The Compose port binds to loopback by default. Put a configured HTTPS reverse proxy in front before exposing it, set `SECURE_COOKIE=true`, set the exact `APP_ORIGIN`, use unique secrets, disable demo seeding and replace/remove demo accounts. Do not use real patient data without a separate privacy/security deployment assessment. This application is not certified for healthcare regulatory compliance.

This is the preserved original implementation. The latest approved review application is in ../reviewed-app; see ../START_HERE.md for version differences and run instructions.
