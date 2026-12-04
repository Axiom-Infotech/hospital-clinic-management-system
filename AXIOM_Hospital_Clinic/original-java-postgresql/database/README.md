# Database
PostgreSQL 17 database: `clinic_management_db`.

The authoritative migration is `backend/src/main/resources/db/migration/V1__clinic_schema.sql`. Flyway applies it automatically. `001_schema.sql` is a synchronized copy for review; do not run it after Flyway has created the schema.

Fictional seed data is generated transactionally by `DemoSeed.java` only when `DEMO_SEED=true`, `DEMO_PASSWORD` is supplied and the users table is empty. It creates 1 administrator, 3 receptionists, 8 doctors, 25 patients, 6 departments, daily availability, 56 appointments and notifications. Passwords are BCrypt hashes. A Java seed avoids placing unhashed or precomputed credential hashes in SQL.

Deletion means account deactivation; users, appointments, notifications and audit history retain referential integrity. Removing a department requires reassignment/deactivation of active doctors first.
