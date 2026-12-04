# Dashboard review — 24 November 2026

The browser walkthrough uses the same React and Worker API source as the hosted site, with an isolated local review database. The hosted site remains private behind ChatGPT sign-in; its deployment was confirmed ready before this review. The browser did not authenticate through that private platform gate.

## Manual browser walkthrough

- Administrator: overview, every directory, appointments, filters, pagination, notifications, profile save; department create/edit/deactivate and inactive record visibility; filtered CSV download.
- Patient: specialist/department search, doctor profile, booking from doctor profile, reschedule, cancellation, profile save and notifications.
- Doctor: schedule, appointment notes, patient visit history, completion, availability save, profile save and notifications.
- Receptionist: overview, doctor and patient directories, profile save, booking, confirmation, check-in and notifications.
- Connected flow: patient books at 09:00, reschedules to 09:30; receptionist confirms and checks in; doctor saves notes and completes; all portals show the updated record.
- Doctor unavailable date is persisted, displayed and blocks patient booking.
- Sign-out returns to the login screen. The earlier browser pass confirmed session persistence across refresh.

## Corrections from this review

- Upcoming visit counts now compare appointment time in IST and exclude earlier visits today.
- Appointment details now include patient visit history. Doctors can see only their own appointments with that patient; unrelated patients are denied.
- Report charts follow the displayed filters, and CSV export includes the search query as well as status, doctor and date filters.
- Changing the booking date or doctor clears obsolete slot-loading errors.

## Automated verification

- Two complete UI workflow rounds against the actual review API with isolated SQLite persistence: portal switching, patient/doctor/department/receptionist create/edit/save/deactivate/restore, profile save, booking/reschedule/cancel, patient history, notes, availability, status changes and logout.
- API regressions cover empty-body session refresh and logout, cookie rotation, ownership, concurrent booking, reschedule conflicts, account and department constraints, persistence, history permissions, CSV search filters and IST upcoming counts.

## Hosted review boundaries

Email/password-reset delivery remains disabled in this review copy. The original Java/PostgreSQL project is separate. ZIP delivery was approved by the user on 24 November 2026.

## Account onboarding addition

- Login page now exposes Create account and an Account type selector.
- Patients self-register; doctor/receptionist/administrator selections explain how an existing admin provisions the account.
- Administrators directory supports adding, editing, deactivating and restoring administrator accounts. Self-deactivation is blocked server-side, and the current user's Remove button is hidden.
- New doctor, receptionist and administrator email/password logins passed interface tests. Patient self-registration also passed. Both full workflow rounds now include administrator directory operations.

## First-time demo entry correction

The previous onboarding instructions did not make the existing demo administrator entry obvious. Added a prominent Open administrator demo button above both login and signup, plus direct role demo entry for doctor/receptionist onboarding. The button uses the existing private review session endpoint and needs no clinic password. Real team accounts still require an existing administrator to create their credentials.

New interface tests start signed out, select administrator/doctor account creation, open the admin demo, create a new team member through the form, sign out, and sign in with the new email/password. Both connected flows pass. The corrected administrator entry was also clicked manually in the browser and reached Clinic overview.

## Visible administrator logout and availability calendar

- Added Logout beside the administrator's profile in the top bar. Browser check confirmed it returns to the login screen; interface test confirms the session can no longer refresh.
- Replaced the doctor's comma-separated unavailable date input with a monthly calendar. Dates toggle unavailable/available, selected dates can be removed individually, and past unselected dates are disabled.
- Two interface test rounds verify selecting a date, saving it, blocking booking slots, reopening, removing the date, saving and restoring slots.
- Manual browser check selected 25 December 2026 and confirmed it remained selected after saving and reopening the form.
