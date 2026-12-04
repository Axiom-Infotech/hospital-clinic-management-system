# Delivery checks — 24 November 2026

## Latest reviewed application

- API suite: 11 passed after the administrator onboarding change. Covers login/session restoration, role and ownership checks, account CRUD/deactivation, duplicate-booking prevention, rescheduling, persistence, patient-history permissions, report search and IST upcoming counts.
- Full interface workflow suite: two successful rounds covering all portals, directories (including Administrators), booking/rescheduling/cancellation, notes, patient history, availability, profile saves, status updates and logout.
- Account interface tests: seven passed, including first-time demo entry, creating a doctor/admin through the forms, then signing in with the new credentials.
- Most recent targeted interface tests: three passed, including administrator header Logout and two calendar rounds verifying saving, blocked slots, reopening, removing and restored slots.
- Manual browser checks: administrator header logout returned to login; selected calendar date remained after saving and reopening.
- Hosted API smoke checks: all four roles passed session creation, dashboard loading, refresh and logout using the existing private Site test access. This is separate from browser testing the ChatGPT sign-in gate.
- Latest production build: passed for the calendar/logout source commit.

## Original Java/PostgreSQL implementation

Its historical validation report is included at original-java-postgresql/documentation/TEST_REPORT.md. These checks predate the later hosted review updates; no new Java test run is claimed for this delivery.

## Packaging

Dependencies, build caches, runtime databases, local credentials and Git metadata are excluded. A fresh fictional database is created when running the reviewed app locally. The latest reviewed source is packaged from commit cd132ee8b3c9615d31327a47cf72ce82dd804659.
