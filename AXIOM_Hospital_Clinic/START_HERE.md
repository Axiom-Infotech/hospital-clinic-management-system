# AXIOM Hospital & Clinic — source delivery

## Run the latest approved demo

Open `reviewed-app` in VS Code. Install **Node.js 24 LTS or newer** first.

Open a terminal inside `reviewed-app` and run:

```powershell
npm ci
npm run dev
```

Open **http://localhost:5173** in Chrome. Leave the terminal running while using the app.

On the login page, click **Open administrator demo**. No clinic email/password is needed for that demo entry. The bottom-right Hosted review bar also opens Admin, Patient, Doctor and Reception portals.

To create a new team account, enter the Admin demo, then use Doctors, Reception team or Administrators and choose Add. Enter the person's email and an initial password of 10–72 characters. Save, log out, and sign in using that email/password. Patients can also use Create account.

### Latest included changes

- Visible Logout button in the administrator's top bar.
- Calendar for doctor's unavailable dates: open My availability, Edit availability, select dates and Save availability. Select again or use Remove to unblock a date.
- Booking, rescheduling, cancellation, patient visit history, appointment notes, status changes, directories, notifications, profile editing and filtered CSV reports.
- Corrected first-time demo entry and login/session restoration.

The local database is created automatically as `.review-dev.sqlite` inside `reviewed-app`. It contains fresh fictional sample records. Your hosted demo's accounts, records and sessions are not bundled.

### Check or build

```powershell
npm test
npm run test:ui
npm run build
```

`npm run build` produces the hosted Worker bundle. The compiled frontend alone does not provide an API; use `npm run dev` for the complete local review app. Port 5173 is the default; if it is occupied, Vite prints the alternative URL in the terminal.

## What is in this ZIP

| Folder | Purpose |
| --- | --- |
| reviewed-app | Latest approved React interface, review API, local SQLite adapter, hosted Worker/D1 source, migrations and tests. Start here to run the app you reviewed. |
| original-java-postgresql | Preserved original Java 17 / Spring Boot / PostgreSQL project, including its original React frontend, Docker setup and documentation. |

**The original Java/PostgreSQL folder is the earlier implementation, not the backend running the latest hosted review.** It has not been updated with all later review changes, including administrator onboarding and patient history. Do not mix the two frontends/backends. Follow that folder's README if you specifically want to run the original Java version.

Email invitations and password-reset email delivery are disabled in the reviewed app. The original Java project has configurable SMTP.

See `reviewed-app/REVIEW_CHECKS.md` and `DELIVERY_CHECKS.md` for validation details. Use fictional records for this demo.
