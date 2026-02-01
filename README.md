# HR System Backend

Simple Node.js/Express backend for HR operations, including employee records, payroll, and leave requests.

## Setup

```bash
npm install
npm start
```

## API Overview

### Employees
- `GET /employees`
- `POST /employees`
- `GET /employees/:id`

### Payroll
- `GET /payrolls`
- `POST /payrolls`
- `GET /payrolls/:id`

### Leave
- `GET /leaves`
- `POST /leaves`
- `PATCH /leaves/:id`

## Example Payloads

```json
POST /employees
{
  "name": "Asha Rao",
  "department": "Engineering",
  "role": "Backend Developer",
  "salary": 90000
}
```

```json
POST /payrolls
{
  "employeeId": 1,
  "periodStart": "2024-06-01",
  "periodEnd": "2024-06-30",
  "basePay": 7500,
  "bonuses": 250,
  "deductions": 100
}
```

```json
POST /leaves
{
  "employeeId": 1,
  "type": "vacation",
  "startDate": "2024-07-15",
  "endDate": "2024-07-20",
  "reason": "Family trip"
}
```
