# API reference

Base path `/api`. JSON requests/responses except CSV export. Bearer JWT in `Authorization: Bearer <accessToken>`. Every unsafe request must also send `X-Requested-With: XMLHttpRequest`; Axios sets it automatically. Refresh token is an HTTP-only cookie limited to `/api/auth`. Access JWT expires after 15 minutes; refresh expires after 7 days and rotates on use. Error envelope: `{"message":"Useful explanation"}`. Validation failures use 400, unauthenticated access 401, unauthorized records 403, missing records 404, booking/uniqueness conflicts 409 and authentication throttling 429.

## Authentication

| Method | Path | Input / behavior |
|---|---|---|
| POST | /auth/register | name, email, phone, password; patient only; ignores any requested roles |
| POST | /auth/login | email, password; returns accessToken and safe user, sets refresh cookie |
| POST | /auth/refresh | rotates valid cookie and returns a new session |
| POST | /auth/logout | revokes refresh cookie and clears it |
| GET | /auth/me | current user's safe profile |
| POST | /auth/forgot-password | email; generic response; email delivery must be configured |
| POST | /auth/reset-password | token, password; hashed single-use token, 30-minute expiry; revokes refresh sessions |
| PUT | /profile | name, email, phone, active; updates the current user's contact records |

No password hashes or reset/refresh tokens are returned in user DTOs. Access tokens are held in React memory, never localStorage. Public registration never assigns staff roles. Deactivated users cannot authenticate or use an existing access token.

## Directories

| Method | Path | Permission |
|---|---|---|
| GET | /patients | administrator/receptionist; patient receives their own record only |
| POST | /patients | administrator/receptionist |
| PUT | /patients/{id} | administrator/receptionist, or own patient contact details |
| DELETE | /patients/{id} | administrator/receptionist; deactivates user and patient |
| GET | /doctors | authenticated; active directory, all for administrator |
| POST | /doctors | administrator |
| PUT | /doctors/{id} | administrator, or own doctor contact/bio fields; department/specialty/status are administrator-only |
| DELETE | /doctors/{id} | administrator; deactivates doctor/user |
| GET | /departments | authenticated |
| POST / PUT / DELETE | /departments, /departments/{id} | administrator; deleting a department with active doctors is rejected |
| GET / POST | /admin/staff | administrator; receptionists only |
| PUT / DELETE | /admin/staff/{id} | administrator; edits/deactivates receptionist |
| GET | /admin/audit | administrator; latest 100 audit events |

Contact payload: `{name,email,phone,active,password}`. New accounts require a password of 10–72 characters; password is ignored on contact edits. Doctor payload additionally includes `departmentId`, `specialization`, `bio`. Department payload: `{name,description,active}`. Delete means deactivate, preserving all foreign keys and history; restoring is a PUT with `active:true`.

## Availability and booking

| Method | Path | Behavior |
|---|---|---|
| GET | /availability/{doctorId} | weekly schedule and unavailableDates, authenticated |
| PUT | /availability/{doctorId} | administrator or owning doctor; atomic replacement |
| GET | /doctors/{id}/slots?date=YYYY-MM-DD | available time strings; optional authorized `exclude` appointment ID for reschedule |
| GET | /appointments | role-scoped list; optional from, to, status and doctorId filters |
| POST | /appointments | patient booking self, or administrator/receptionist booking on behalf |
| PUT | /appointments/{id} | atomic rescheduling; same patient; pending/confirmed only |
| PUT | /appointments/{id}/status | `{status}` with valid transition and record ownership |
| PUT | /appointments/{id}/notes | `{notes}`; authorized doctor/receptionist/admin; maximum 250 characters; non-clinical notes only |

Booking payload:

```json
{"patientId":1,"doctorId":1,"date":"2026-12-01","startTime":"09:30","reason":"Routine consultation"}
```

Availability payload:

```json
{"schedule":[{"dayOfWeek":1,"startTime":"09:00","endTime":"18:00","breakStart":"13:00","breakEnd":"14:00","durationMinutes":30}],"unavailableDates":["2026-12-25"]}
```

Days use ISO Monday=1 through Sunday=7. Missing days are closed. Break start/end must both be null or both valid times inside working hours. Duration is 10–120 minutes. Existing reservations are preserved when schedules change; available slots subtract all occupied intervals. Dates/times represent the configured clinic timezone Asia/Kolkata; audit/token/notification timestamps are UTC instants. Past slots, unavailable dates, inactive doctors/departments and dates beyond six months are excluded. Patients cannot reschedule/cancel within `CUTOFF_MINUTES` of the visit; staff may handle exceptions.

Appointment responses include IDs, patientName, doctorName, department, date, startTime, endTime, status, reason and notes. They exclude patient credentials and contact details. A doctor receives only assigned appointments; a patient only their own.

## Dashboard, notifications, reports

| Method | Path | Behavior |
|---|---|---|
| GET | /dashboard | authorized appointment records and counts; administrator also receives directory totals |
| GET | /notifications | current user's notifications, newest first |
| PUT | /notifications/{id}/read | persists read state only for owning user |
| GET | /reports/export | administrator CSV; from, to, doctorId, status filters |
| GET | /actuator/health | process/database health; no internal connection details |

The frontend renders search, filters and eight-row pagination over its role-scoped directory/appointment datasets. This release does not implement server-side pagination for these lists; use a bounded demo dataset, and add paginated repository queries before operating a large multi-clinic deployment. CSV values are quoted and spreadsheet-formula prefixes are escaped.
