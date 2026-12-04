# AXIOM care — private hosted review

This is the separately authorized Lotus-style hosted review copy of the React clinic interface. It uses a Cloudflare Worker review API and durable D1 persistence so it does not depend on a temporary Java server. The original Java 17/Spring Boot/PostgreSQL project remains separate and unchanged for delivery.

## Review scope

- Same React interface, all four role portals, booking, rescheduling, cancellation, directories, availability, notifications, profiles and CSV reports.
- D1 stores the fictional clinic dataset, account password hashes and sessions. Conditional version updates serialize concurrent changes; a racing second booking reloads and fails if the slot is already occupied.
- Private owner-only platform access is essential: the review portal selector deliberately allows the owner to inspect any fictional role. Do not make this site public or enter real patient data.
- New fictional accounts can be created. Passwords use salted PBKDF2; sessions use hashed opaque random tokens with HTTP-only secure cookies. Seeded accounts use the review selector; no demo password is embedded in the client.
- SMTP/email reset delivery is disabled here. The Java delivery project contains configurable SMTP.
- This Worker/D1 adapter is for review, not a claim that Java/PostgreSQL is deployed on Cloudflare.

## Build / verify

`npm ci`, `npm run db:generate`, `npm test`, `npm run test:ui`, `npm run build`.

`npm run dev` serves the React interface and review API together, using an ignored local SQLite database. Node 24+ is required for this local review adapter. The hosted deployment continues to use D1.

Interface tests run each full workflow twice against the actual review API and an isolated SQLite database: all four portal logins, directory add/edit/save/deactivate/restore, patient booking/rescheduling/cancellation, doctor notes and availability, receptionist status updates, profile saves and logout. API tests also cover empty-body refresh/logout, invalid payloads, concurrent booking conflicts, permissions and persistence.

D1 schema migrations live in `drizzle/`. Dataset seeding is outside migrations and uses atomic INSERT OR IGNORE. The deterministic build embeds compiled React assets and the API into `dist/server/index.js`. Hosting configuration declares the `DB` D1 binding.

## New accounts

The login page has a Create account tab and a prominent signup link. Patients register themselves with their name, phone, email and password. The Account type selector explains staff onboarding for doctors, receptionists and administrators.

An existing administrator creates team accounts from Doctors, Reception team or Administrators, using Add and an initial password of 10–72 characters. The saved email is the login ID. Share the initial password securely; the team member signs in through the common email/password form and is routed to the assigned dashboard. Role selection at public registration cannot grant staff privileges. Administrators cannot deactivate themselves, and other roles cannot create administrator accounts. Email invitations are not sent by the hosted demo.
