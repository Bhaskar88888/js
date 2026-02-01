const express = require("express");
const {
  store,
  createEmployee,
  createPayroll,
  createLeave,
} = require("./store");

const app = express();
app.use(express.json());

function validateEmployeeInput(body) {
  const { name, department, role, salary } = body;
  if (!name || !department || !role) {
    return "name, department, and role are required";
  }
  const salaryNumber = Number(salary);
  if (!Number.isFinite(salaryNumber) || salaryNumber < 0) {
    return "salary must be a non-negative number";
  }
  return null;
}

function validatePayrollInput(body) {
  const { employeeId, periodStart, periodEnd, basePay, bonuses, deductions } = body;
  if (!employeeId || !periodStart || !periodEnd) {
    return "employeeId, periodStart, and periodEnd are required";
  }
  const base = Number(basePay);
  const bonus = Number(bonuses || 0);
  const deduct = Number(deductions || 0);
  if (![base, bonus, deduct].every((value) => Number.isFinite(value))) {
    return "basePay, bonuses, and deductions must be numbers";
  }
  if (!store.employees.has(Number(employeeId))) {
    return "employeeId not found";
  }
  return null;
}

function validateLeaveInput(body) {
  const { employeeId, type, startDate, endDate } = body;
  if (!employeeId || !type || !startDate || !endDate) {
    return "employeeId, type, startDate, and endDate are required";
  }
  if (!store.employees.has(Number(employeeId))) {
    return "employeeId not found";
  }
  return null;
}

app.get("/health", (req, res) => {
  res.json({ status: "ok" });
});

app.get("/employees", (req, res) => {
  res.json({ employees: Array.from(store.employees.values()) });
});

app.post("/employees", (req, res) => {
  const error = validateEmployeeInput(req.body);
  if (error) {
    return res.status(400).json({ error });
  }
  const employee = createEmployee({
    name: req.body.name,
    department: req.body.department,
    role: req.body.role,
    salary: Number(req.body.salary),
  });
  res.status(201).json({ employee });
});

app.get("/employees/:id", (req, res) => {
  const employee = store.employees.get(Number(req.params.id));
  if (!employee) {
    return res.status(404).json({ error: "employee not found" });
  }
  res.json({ employee });
});

app.get("/payrolls", (req, res) => {
  res.json({ payrolls: Array.from(store.payrolls.values()) });
});

app.post("/payrolls", (req, res) => {
  const error = validatePayrollInput(req.body);
  if (error) {
    return res.status(400).json({ error });
  }
  const payroll = createPayroll({
    employeeId: Number(req.body.employeeId),
    periodStart: req.body.periodStart,
    periodEnd: req.body.periodEnd,
    basePay: Number(req.body.basePay),
    bonuses: Number(req.body.bonuses || 0),
    deductions: Number(req.body.deductions || 0),
  });
  res.status(201).json({ payroll });
});

app.get("/payrolls/:id", (req, res) => {
  const payroll = store.payrolls.get(Number(req.params.id));
  if (!payroll) {
    return res.status(404).json({ error: "payroll not found" });
  }
  res.json({ payroll });
});

app.get("/leaves", (req, res) => {
  res.json({ leaves: Array.from(store.leaves.values()) });
});

app.post("/leaves", (req, res) => {
  const error = validateLeaveInput(req.body);
  if (error) {
    return res.status(400).json({ error });
  }
  const leave = createLeave({
    employeeId: Number(req.body.employeeId),
    type: req.body.type,
    startDate: req.body.startDate,
    endDate: req.body.endDate,
    reason: req.body.reason || "",
  });
  res.status(201).json({ leave });
});

app.patch("/leaves/:id", (req, res) => {
  const leave = store.leaves.get(Number(req.params.id));
  if (!leave) {
    return res.status(404).json({ error: "leave not found" });
  }
  const { status } = req.body;
  if (!status || !["pending", "approved", "rejected"].includes(status)) {
    return res.status(400).json({ error: "status must be pending, approved, or rejected" });
  }
  leave.status = status;
  leave.updatedAt = new Date().toISOString();
  res.json({ leave });
});

const port = process.env.PORT || 3000;
app.listen(port, () => {
  console.log(`HR system API listening on port ${port}`);
});
