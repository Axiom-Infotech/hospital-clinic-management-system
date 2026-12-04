# Database architecture

`clinic_management_db`, PostgreSQL 17, schema controlled by Flyway. Hibernate validates rather than modifies it.

| Table | Purpose / relationships |
|---|---|
| users | Unique normalized email, BCrypt password hash, contact fields, active status |
| roles | ADMIN, PATIENT, DOCTOR, RECEPTIONIST lookup |
| user_roles | Composite key; foreign keys to users and roles |
| patients | Optional unique user reference; patient contact record and active status |
| doctors | Unique user reference, department foreign key, specialization/contact/bio |
| departments | Unique name, description, active status |
| doctor_availability | One weekday row per doctor, time window, optional break, duration |
| doctor_unavailability | Unique doctor and date pair |
| appointments | Patient/doctor foreign keys, local clinic date/time interval, status foreign key, reason, notes, creation instant, optimistic version |
| appointment_status | Allowed status lookup |
| notifications | Owner user foreign key, text, persisted read state, creation instant |
| audit_logs | Actor user foreign key, action/details, creation instant |
| refresh_tokens | Hashed random refresh token, user, expiry, revoked status |
| password_reset_tokens | Hashed random single-use reset token, user, expiry, consumed status |

## Booking integrity

1. A pessimistic write lock on the selected doctor serializes concurrent booking and availability changes for that doctor.
2. Slots are recalculated after acquiring the lock. Occupied intervals, breaks, unavailable days and invalid dates are excluded.
3. PostgreSQL additionally enforces uniqueness on `(doctor_id,date,start_time)` for every status except CANCELLED.
4. Appointments use an optimistic version to reject simultaneous conflicting updates.
5. Rescheduling validates the new slot and saves the same appointment in one transaction. A failed validation or conflict rolls back everything, preserving the original slot.
6. Notifications and audit events are inserted in that same transaction. Optional email delivery occurs after commit.

The partial unique index protects identical starts; interval overlap prevention for differing start times is implemented by the locked service calculation. All application booking writes must use this service. Direct SQL writes must not be used to bypass booking validation.

## History

Directories use deactivation rather than cascading deletion. Appointments retain valid references after patient/doctor deactivation. Cancellation retains the appointment record and releases the slot. Audit logs never contain passwords or tokens.

Indexes cover doctor/date and patient/date appointments, notification owner/date, unique emails, weekday schedules, unavailable dates and normalized name/specialty lookups. Most business data is retrieved through authenticated role-scoped REST endpoints.
