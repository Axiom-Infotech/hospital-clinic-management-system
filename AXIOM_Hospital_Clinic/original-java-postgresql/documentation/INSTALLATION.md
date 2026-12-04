# Installation and operation

## 1. Prerequisites

For Docker: Docker Desktop (or Docker Engine) with Compose v2, at least 4 GB available RAM, and port 8088 free.

For native development: JDK 17, Node.js 22.12+ LTS, npm, PostgreSQL 17. Verify `java -version`, `node -v`, `npm -v`, `psql --version`. The Gradle wrapper downloads Gradle automatically. Internet access is needed on the first dependency installation.

## 2. Environment

From the project root:

- Linux/macOS: `cp .env.example .env`
- Windows PowerShell: `Copy-Item .env.example .env`

Edit `.env`:

- Set `DB_PASSWORD` to a strong unique password.
- Generate `JWT_SECRET`: `node -e "console.log(require('crypto').randomBytes(48).toString('base64url'))"`.
- Set a local `DEMO_PASSWORD` with 10–72 characters and `DEMO_SEED=true` for the fictional demonstration.
- Use `APP_ORIGIN=http://localhost:8088` for Compose or `http://localhost:5173` for Vite.
- Keep `SECURE_COOKIE=false` only on local HTTP. Production HTTPS must use `true`.
- Leave `EMAIL_ENABLED=false` until SMTP credentials are configured.

`.env` is loaded by Compose. Spring Boot native execution uses **environment variables**, not automatic dotenv loading.

## 3. Docker Compose

```
docker compose up --build -d
docker compose ps
docker compose logs backend
```

Open `http://localhost:8088`. On the first run, allow time for Java/npm dependencies and BCrypt seed creation. PostgreSQL schema creation is automatic through Flyway. Nginx proxies `/api` to the backend; there is no browser cross-origin connection in Compose.

Stop with `docker compose down`. This preserves the named database volume. Do not run `down -v` unless you intend to erase all stored data.

## 4. Native PostgreSQL

Using pgAdmin or `psql` as an administrative PostgreSQL user:

```sql
CREATE USER clinic WITH PASSWORD 'your-local-password';
CREATE DATABASE clinic_management_db OWNER clinic;
```

Use a separate database and credentials for tests. Do not manually apply `database/001_schema.sql` when Flyway is enabled.

## 5. Native backend

Linux/macOS, from the project root:

```bash
set -a
. ./.env
set +a
export APP_ORIGIN=http://localhost:5173
cd backend
chmod +x gradlew
./gradlew bootRun
```

Use simple dotenv values without spaces and quote shell-sensitive values. In PowerShell set variables explicitly:

```powershell
$env:DATABASE_URL='jdbc:postgresql://localhost:5432/clinic_management_db'
$env:DB_USER='clinic'
$env:DB_PASSWORD='your-local-password'
$env:JWT_SECRET='your-generated-random-secret-of-at-least-32-characters'
$env:APP_ORIGIN='http://localhost:5173'
$env:DEMO_SEED='true'
$env:DEMO_PASSWORD='your-demo-password-at-least-10-characters'
cd backend
.\gradlew.bat bootRun
```

Expected health response at `http://localhost:8080/actuator/health`: `{"status":"UP"}`. This includes the database but excludes optional SMTP availability. No credentials, stack traces or database connection strings are exposed by the health response.

## 6. Native frontend

In a second terminal:

```
cd frontend
npm ci
npm run dev
```

Open `http://localhost:5173`. Vite proxies `/api` to Spring Boot on 8080. Use the same hostname consistently (do not switch between localhost and 127.0.0.1) so the refresh cookie is sent correctly.

Production frontend build: `npm run build`. Nginx serves `frontend/dist` with history fallback; do not open the compiled `index.html` using `file://`, because real API calls require the running server.

## 7. Demo accounts

| Portal | Email |
|---|---|
| Administrator | admin@axiom.test |
| Doctor | doctor1@axiom.test through doctor8@axiom.test |
| Receptionist | reception1@axiom.test through reception3@axiom.test |
| Patient | patient1@axiom.test through patient25@axiom.test |

All initially use the `DEMO_PASSWORD` you supplied. These addresses and records are fictional. Seeding only runs when users is empty. Changing `DEMO_PASSWORD` later does not change existing password hashes.

## 8. Tests

Frontend: `cd frontend`, then `npm test` and `npm run build`.

Backend integration tests require a **dedicated disposable PostgreSQL database** with an empty schema, `DEMO_SEED=true`, `DEMO_PASSWORD`, `JWT_SECRET`, `DB_USER`, `DB_PASSWORD` and `DATABASE_URL` pointing to it. The tests create real rows, change schedules and appointment statuses. Use the seeded local test database only, never a real clinic database.

```
cd backend
./gradlew clean build
./gradlew test --rerun-tasks
```

Recreate the disposable test schema before a complete rerun because the ordered concurrency scenario intentionally occupies fixed future slots. Alternatively use a fresh test database per run. Reports are in `backend/build/reports/tests/test/` and `frontend` terminal output.

## 9. Inspect the database

In pgAdmin connect to `clinic_management_db`, then Schemas → public → Tables.

In VS Code use a PostgreSQL-capable SQL extension and connect with your configured local database credentials. Compose exposes no database port by default; inspect it with:

```
docker compose exec db psql -U clinic -d clinic_management_db
```

```sql
SELECT id, name, email, active FROM patients ORDER BY id;
SELECT id, patient_id, doctor_id, date, start_time, status FROM appointments ORDER BY id DESC;
SELECT id, actor_id, action, details, created_at FROM audit_logs ORDER BY id DESC LIMIT 20;
```

## 10. Optional email

Set `EMAIL_ENABLED=true`, `SMTP_HOST`, `SMTP_PORT`, `SMTP_USER`, `SMTP_PASSWORD`, `SMTP_AUTH` and `EMAIL_FROM`. STARTTLS is enabled. Restart the backend. Booking emails are sent after the database transaction commits; SMTP failure logs a warning and does not undo the reservation. Password reset gives a generic response and depends on configured SMTP. No reset token is returned to the browser or logged.

## 11. Troubleshooting

- Connection error: check PostgreSQL is running and `DATABASE_URL` matches the deployment. In Compose use host `db`; native setup uses `localhost`.
- Login fails: verify the seeded accounts exist and that you are using the initial `DEMO_PASSWORD`. Deactivated accounts cannot sign in.
- No slots: choose a future date, check doctor availability and unavailable dates, and ensure the doctor and department are active. Past times and breaks are excluded. Booking horizon is six months.
- Cannot remove a department: reassign or deactivate active doctors first.
- Removed a patient accidentally: enable **Show inactive**, click **Edit**, set **Account status** to **Active**, save.
- Unauthorized: use the correct portal account. Public registration can only create a patient account.
- Refresh fails: use one hostname; match `APP_ORIGIN`; enable secure cookies only with HTTPS. Password reset revokes refresh sessions; existing access tokens expire within 15 minutes.
- Login rate limit: wait one minute after 30 authentication attempts from the same source address. Configure trusted proxy handling and an edge rate limiter for internet deployment.
- Migration error: use the PostgreSQL version in the brief, keep migrations unchanged after application, and read the backend log. Do not delete the database to hide a migration error in a live deployment.
- Port conflict: change `APP_PORT` for Compose; for native setup update the Vite proxy if changing the backend port.
