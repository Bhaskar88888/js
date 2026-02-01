const store = {
  employees: new Map(),
  payrolls: new Map(),
  leaves: new Map(),
  nextEmployeeId: 1,
  nextPayrollId: 1,
  nextLeaveId: 1,
};

function createEmployee({ name, department, role, salary }) {
  const id = store.nextEmployeeId++;
  const employee = {
    id,
    name,
    department,
    role,
    salary,
    createdAt: new Date().toISOString(),
  };
  store.employees.set(id, employee);
  return employee;
}

function createPayroll({ employeeId, periodStart, periodEnd, basePay, bonuses, deductions }) {
  const id = store.nextPayrollId++;
  const payroll = {
    id,
    employeeId,
    periodStart,
    periodEnd,
    basePay,
    bonuses,
    deductions,
    netPay: basePay + bonuses - deductions,
    createdAt: new Date().toISOString(),
  };
  store.payrolls.set(id, payroll);
  return payroll;
}

function createLeave({ employeeId, type, startDate, endDate, reason }) {
  const id = store.nextLeaveId++;
  const leave = {
    id,
    employeeId,
    type,
    startDate,
    endDate,
    reason,
    status: "pending",
    createdAt: new Date().toISOString(),
  };
  store.leaves.set(id, leave);
  return leave;
}

module.exports = {
  store,
  createEmployee,
  createPayroll,
  createLeave,
};
