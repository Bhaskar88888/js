# HR Attendance + Leave + Payroll (Java Fullstack)

A runnable Java full-stack system built with **Spring Boot + H2 + mobile-first web UI**.

## Features implemented
- Attendance check-in/check-out API with server timestamp.
- Geo-fence validation using Haversine formula against configured office locations.
- Selfie metadata capture flow (mobile file capture from frontend).
- Leave apply + manager/admin status update endpoints.
- Payroll profile + payroll run + payslip history endpoints.
- Admin APIs for users and locations.
- Mobile-first frontend at `/` to use attendance, leave, and payroll flows.

## Run locally
```bash
mvn spring-boot:run
```
Then open: `http://localhost:8080`

## Demo seeded data
- Employee ID: `1`
- Manager ID: `2`
- Admin ID: `3`
- Three default allowed locations are seeded.

## API overview
- `POST /api/attendance/punch`
- `GET /api/attendance/{userId}`
- `POST /api/leaves`
- `PATCH /api/leaves/{leaveId}?status=APPROVED|REJECTED&remarks=...`
- `GET /api/leaves/user/{userId}`
- `POST /api/payroll/run/{userId}?month=YYYY-MM`
- `GET /api/payroll/user/{userId}`
- `GET/POST /api/admin/users`
- `GET/POST /api/admin/locations`

## Existing product spec
Detailed product handoff remains in:
- `docs/hr-attendance-leave-payroll-spec.md`
