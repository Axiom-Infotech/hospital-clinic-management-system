# Verification report — 23 November 2026

## Executed environment

- Java: Eclipse Temurin 17.0.21.1.
- Spring Boot: 3.5.16; Gradle: wrapper 8.14.3 (distribution SHA-256 verified).
- Database: actual PostgreSQL 17.7, running locally for integration and live preview. No H2, SQLite or simulated database was used.
- Frontend: React 18.3.1, Vite 8.3.8; Node 24.22.3 in the verification environment. Docker build uses Node 22 LTS.
- Browser: Chrome, driven through visible UI controls in the preview environment.

## Automated checks

| Check | Pass 1 | Pass 2 |
|---|---|---|
| Backend clean build with Java 17 and real PostgreSQL | Passed | Passed |
| JUnit/Mockito tests | 12 passed, 0 failed | 12 passed, 0 failed |
| Frontend Vitest/Testing Library tests | 10 passed, 0 failed | 10 passed, 0 failed |
| Frontend production build | Passed | Rebuilt after the final frontend fixes; passed |
| npm dependency audit | 0 known vulnerabilities in final installed dependency tree | Same pinned dependency tree retained |
| Gradle wrapper bootstrap and checksum | Passed | Wrapper used for final backend runs |

Backend runs use fresh disposable PostgreSQL schemas and execute `clean build`, including tests. The required wrapper and all source files are included. Frontend tests execute real React event handlers with mocked API boundaries; backend integration tests separately execute real HTTP handlers and assert persisted PostgreSQL records.

### Backend test coverage

1. Health is UP without optional SMTP; unauthenticated access rejected; role restrictions; missing request-protection header rejected.
2. Public registration can create only a patient, even if the request includes an ADMIN role.
3. Patient create/edit/deactivate/restore; unauthorized patient edits rejected; values inspected through repositories.
4. Two concurrent requests for the same doctor/time: exactly one 200, exactly one 409; one reserved database record.
5. Failed rescheduling keeps the original appointment; successful rescheduling changes the stored time.
6. Invalid status transitions rejected; receptionist confirmation, doctor notes, patient cancellation and rebooking a released slot persist; audit rows generated.
7. Doctors cannot modify another doctor's availability; own availability saves.
8. Refresh-cookie rotation rejects replay; logout revokes refresh access.
9. Administrator department/doctor/receptionist create/edit/deactivate; a department with active doctors cannot be deactivated; receptionist cannot create staff.
10. Notification ownership checks, persisted read update and authorized CSV export; patient reports access denied.
11. Availability unit test verifies occupied intervals, breaks, exclusion during reschedule and unavailable dates, using Mockito.
12. Appointment transition unit test rejects terminal-state reactivation and invalid shortcuts.

### Frontend test coverage

- Invalid patient input prevents submission and shows visible field errors.
- New patient save posts correct data, including the default active status, then reloads records.
- Patient edit sends the correct ID/payload; server rejection remains visible and does not close the editor.
- Booking requires an explicitly selected available slot.
- Booking conflict stays visible and keeps the dialog open.
- No available slots disables confirmation.
- Changing the date triggers a new available-slot request.
- Invalid login does not call the login endpoint.
- Rejected credentials show an error without opening a workspace.
- Patient login opens only patient navigation.

## Live browser checks

Performed against the connected React → Spring Boot → PostgreSQL preview:

- Administrator dashboard loaded real seed totals.
- Patient edit survived a full page reload. Removal hid the patient from the active directory. Show inactive → Edit → Active restored the patient, and restoration persisted after reload.
- Patient booked a future appointment, viewed it in history, rescheduled it and verified the changed time after reload.
- Receptionist saw the same booking and confirmed it.
- Assigned doctor saw the confirmed booking, saved administrative notes and marked it checked in.
- A second patient booking was created and cancelled; the table showed its stored cancelled status.
- Doctor availability saved successfully and the schedule view reloaded.
- Profile save worked in all four portals.
- Administrator created, edited and removed a department; edited, removed and restored a receptionist; edited, removed and restored a doctor.
- Notification mark-as-read survived reload.
- CSV export completed as a browser download.
- Browser logs showed no application JavaScript errors during the completed checks.

New account creation requiring an initial password was verified through frontend automated form tests and backend HTTP/database tests. No user credentials were requested or used for browser QA. The local review switcher is an isolated preview fixture outside the delivered application; normal application authentication remains required in the source/Compose build.

## Issues found and fixed

- Replaced the earlier HTML-only browser-storage prototype with the specified React/Spring/PostgreSQL architecture.
- Corrected the active-status form conversion so new patients are not silently created inactive.
- Added explicit date-input updates so available slots refresh when a date changes in the preview browser.
- Made directory order deterministic so edits do not unexpectedly move a row off the current page.
- Added visible validation and server errors; save/booking dialogs remain open on failure.
- Replaced destructive directory deletion with deactivation and restoration, preserving appointment history.
- Corrected proxy/service access during dependency injection and excluded unused generated-user authentication.
- Excluded optional SMTP from process/database health reporting.
- Updated packages flagged by the dependency audit; final npm audit reports zero known vulnerabilities.

## Not executed / limits

- **Docker, Docker Compose and Nginx execution:** unavailable because Docker is not installed in this environment. Files and service references were checked statically; a real container start and target-host networking check remain outstanding.
- **External SMTP delivery and reset email delivery:** not executed; no SMTP account was supplied. Optional mail configuration and failure isolation are implemented.
- **Public HTTPS/TLS:** the private development preview uses local HTTP. Certificate installation, secure cookies over HTTPS and a target-host TLS handshake remain deployment checks. No claim is made that these were tested.
- **Security certification/penetration testing:** not performed. Automated authorization/ownership tests and npm audit are evidence for their tested scope, not a guarantee of absolute security or regulatory compliance. No separate Java dependency CVE scanner was executed.
- **Scale:** search/pagination is frontend-side over role-scoped datasets. Add server-side paginated queries and load testing before large multi-clinic use.
- **Device coverage:** desktop browser UI was inspected; responsive layouts are implemented, but a complete physical tablet/mobile browser matrix was not executed.

The project is ready for functional/design review. It is not described as fully production-verified while the above deployment checks remain outstanding. No delivery ZIP has been created; packaging is awaiting user approval.
