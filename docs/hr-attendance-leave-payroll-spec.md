# HR Attendance + Leave + Payroll Web App (Mobile-first)

## Goal
Build an HR platform where employees can mark attendance from their mobile phone using a selfie and GPS. Attendance is accepted only when the employee is within the configured geo-fence for approved office/site locations.

## Platforms
- Web app for Admin / HR / Manager workflows.
- Mobile-first employee portal (responsive web, with optional native app later).

## User Roles
### Employee
- Check in / check out using selfie + GPS.
- View attendance history, working hours, and exception flags.
- Apply for leave and track balances/status.
- View and download monthly payslips.

### Manager
- Approve/reject leave requests for team members.
- Monitor team attendance and exceptions.

### HR/Admin
- Manage employees, departments, roles, and policies.
- Configure approved locations and radius rules.
- Review company-wide attendance reports.
- Manage leave types/allocations and payroll runs.

## Core Modules
### 1) Attendance (Selfie + GPS + Geo-fence)
#### Check-in flow
1. Employee taps **Check In**.
2. App requests GPS permission and reads coordinates.
3. App captures selfie photo.
4. System computes distance to each configured location using Haversine formula.
5. If distance is within allowed radius of at least one location:
   - Save attendance punch as `IN`.
   - Persist server timestamp, selfie URL, GPS metadata, and device details.
6. If outside radius:
   - Return error and do not save punch.

#### Check-out flow
- Same verification flow as check-in.
- Save punch as `OUT`.
- Calculate total working hours from first valid `IN` and matching `OUT`.

#### Attendance rules
- One check-in per day by default (configurable).
- Check-out requires valid prior check-in.
- Optional policy rules: late mark, half-day, overtime, missed-punch correction.

#### Punch data model
- Server timestamp.
- Employee ID.
- Punch type (`IN` / `OUT`).
- Latitude, longitude, optional GPS accuracy.
- Distance from matched location.
- Matched location ID/name.
- Selfie file URL.
- Device metadata (OS, browser/app version, optional device ID).
- Optional IP address.
- Status (`VALID`, `REJECTED`, `MANUAL_OVERRIDE`).

### 2) Location Setup
- Three approved locations (A/B/C), each with:
  - Name.
  - Address label.
  - Latitude / longitude.
- Allowed radius default: **150 meters** (configurable).
- Optional assignment by employee, department, or branch.

### 3) Leave Management
#### Employee
- View leave balances by type (e.g., Casual, Sick, Earned).
- Submit leave request:
  - Leave type.
  - From/to dates.
  - Half-day option.
  - Reason.
  - Optional attachment.
- Track workflow state (`PENDING`, `APPROVED`, `REJECTED`).

#### Manager/HR
- Approve/reject with remarks.
- Team/company leave calendar.
- Leave policy configuration:
  - Leave types.
  - Annual allocation.
  - Carry-forward rules (optional).
  - Monthly accrual (optional).
  - Holiday/weekend rules.

### 4) Payroll
#### Employee
- View salary details for each month.
- Download payslip PDF.

#### HR/Admin
- Manage payroll profile:
  - Basic salary.
  - Allowances.
  - Deductions.
  - Optional bank details.
- Payroll run actions:
  - Select month.
  - Compute payable days from attendance + approved leave.
  - Optional salary proration.
  - Generate payslips.
  - Export CSV/PDF reports.

#### Payslip structure
- Employee details.
- Pay period.
- Earnings breakdown.
- Deductions breakdown.
- Net pay.
- Attendance summary (present/leave/absent counts).

## Screens
### Employee (mobile-first)
1. Login (password or OTP).
2. Dashboard (today status, check-in/out actions, monthly snapshot).
3. Attendance history (calendar + list, with selfie/location drill-down).
4. Leave (balance cards, apply form, request tracking).
5. Payroll (payslip list + download).

### Manager
1. Team attendance summary.
2. Leave approval queue.
3. Team leave calendar.

### Admin/HR
1. Admin dashboard.
2. Employee management.
3. Location configuration.
4. Shift/policy settings (optional).
5. Attendance reports + export.
6. Leave policies + approvals.
7. Payroll setup, runs, and payslip generation.

## Functional Requirements
- Use Haversine distance check against approved locations.
- Use server time for all punch timestamps.
- Store selfie images securely and link to attendance punches.
- Enforce duplicate/sequence validation on punches.
- Role-based access control per module.
- Reporting and export support.

## Optional Enhancements
- Face match against profile photo.
- Offline queue/sync attendance.
- Notification system (leave status, payroll completion).
- Punch correction workflow.
- Multi-site controls beyond global 3 locations.

## Suggested Technical Design
- Frontend: responsive web app optimized for mobile GPS/camera permissions.
- Backend: REST API for auth, attendance, leave, payroll, reporting.
- Storage: object storage for selfies + signed URLs.
- Documents: PDF generation pipeline for payslips.

### Suggested entities
- `users`
- `roles`
- `departments`
- `locations`
- `attendance_punches`
- `leave_types`
- `leave_balances`
- `leave_requests`
- `payroll_profiles`
- `payroll_runs`
- `payslips`

## Product Decisions to Confirm
1. Should the 3 configured locations be global company-wide, or per branch/department?
2. Should payroll be automatically prorated from attendance/leave, or manually finalized?
