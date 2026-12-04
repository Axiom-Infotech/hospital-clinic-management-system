# User guide

## Patient

Register using your name, email, phone and a password of 10–72 characters, or sign in with an existing account. In Doctors, search by name, specialization or department and choose **Book visit**. Pick an available date/time, add a short reason and click **Confirm booking**. The appointment is saved to PostgreSQL and appears in My appointments. Use **Reschedule** for pending or confirmed visits; status details include **Cancel appointment**. Patient changes have a configurable 30-minute cutoff. Profile changes are saved from My profile. Other patients' appointments and private contact records are not returned to your session.

## Receptionist

Use Patients → Add patient to create an account with an initial password. Use Edit to update contact details. Remove deactivates the account and preserves history. **Show inactive → Edit → Active → Save changes** restores it. Book an appointment for an active patient and doctor. Confirm pending appointments and check patients in from View / Edit. Filter appointments by doctor, date, status and patient name.

## Doctor

Open My availability to set independent weekly consultation hours, breaks, duration and unavailable dates. Uncheck days you do not work. Save availability; new bookings use the updated slots. Existing reservations remain in the schedule. You see only your assigned appointments, can update valid workflow statuses, and save administrative notes. Specialty and department assignment are controlled by the administrator. This app does not provide clinical notes, diagnoses, prescriptions or treatment decisions.

## Administrator

Manage doctors, patients, departments and receptionists from the sidebar. Create departments before adding doctors. New accounts require an initial password. Edit records to update contact details or restore inactive accounts. After adding a doctor, use the doctor's **Availability** button to configure bookable hours. Remove means deactivate; it does not erase appointment history. Active doctors must be reassigned or deactivated before their department can be removed.

Dashboard metrics and charts reflect database records. Reports support date, doctor and status filters and CSV export. The audit endpoint records account changes and appointment operations for authorized administrators.

## Appointment workflow

PENDING → CONFIRMED → CHECKED_IN → COMPLETED.

PENDING and CONFIRMED may be CANCELLED. CONFIRMED may be marked NO_SHOW. Completed, cancelled and no-show records cannot be moved back into active states. Rescheduling applies to pending and confirmed appointments only. The original slot remains reserved if a reschedule fails. Cancellation releases the occupied slot.

## Every portal

Use the bell or Notifications to read persisted booking/status messages. Mark as read saves the state to the database. Profile edits update contact details. Refresh re-queries the backend. Sign out revokes the refresh session. All appointment dates and times are displayed in Asia/Kolkata (IST).
