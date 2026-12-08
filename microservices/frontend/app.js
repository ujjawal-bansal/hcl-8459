const byId = (id) => document.getElementById(id);
const savedId = Number(localStorage.getItem("hrmsEmployeeId"));
let employeeId = null;
let selectionVersion = 0;

function setMessage(id, text, state = "") {
  const node = byId(id);
  node.textContent = text;
  node.className = `message ${state}`.trim();
}

async function api(path, options = {}) {
  const response = await fetch(path, {
    ...options,
    headers: { "Content-Type": "application/json", ...options.headers }
  });
  const text = await response.text();
  let body = text;
  try { body = text ? JSON.parse(text) : null; } catch { /* plain text response */ }
  if (!response.ok) {
    const detail = typeof body === "string" ? body : (body?.message || body?.error || "Request failed");
    throw Object.assign(new Error(`${response.status}: ${detail}`), { status: response.status });
  }
  return body;
}

function money(value) {
  return new Intl.NumberFormat("en-IN", { style: "currency", currency: "INR", maximumFractionDigits: 2 }).format(Number(value || 0));
}

const calculator = byId("estimate-form");
const directCalculator = new URLSearchParams(location.search).get("view") === "payroll";
function clearEstimate() {
  byId("estimate-result").hidden = true;
  setMessage("estimate-message", "");
}
calculator.addEventListener("input", clearEstimate);
calculator.addEventListener("reset", clearEstimate);
calculator.addEventListener("submit", event => {
  event.preventDefault();
  clearEstimate();
  const fields = new FormData(calculator);
  const working = Number(fields.get("working"));
  const present = Number(fields.get("present"));
  if (present > working) {
    setMessage("estimate-message", "Days present can’t exceed working days.", "error");
    return;
  }
  // Match the payroll service by rounding the absence deduction to the nearest paise.
  const paise = name => Math.round(Number(fields.get(name)) * 100);
  const gross = paise("basic") + paise("rent") + paise("other");
  const absence = Math.round(gross * (working - present) / working);
  const deductions = paise("provident") + paise("insurance");
  const net = gross - absence - deductions;
  for (const [key, amount] of Object.entries({gross, absence, deductions, net})) {
    byId("estimate-" + key).textContent = money(amount / 100);
  }
  byId("estimate-result").hidden = false;
});
byId("select-payroll-employee").addEventListener("click", () => byId("switch-employee").click());

const missing = id => `Employee #${id} is not registered. Add them under Employees or select another ID.`;
async function findEmployee(id) {
  const employee = await api(`/v1/user/api/findbyid/${id}`);
  if (employee == null) return null;
  if (Number(employee.empId) !== id) throw new Error("Could not verify this employee. Please try again.");
  return employee;
}

function selectEmployee(employee) {
  const id = Number(employee.empId);
  calculator.reset();
  calculator.hidden = true;
  byId("estimate-help").hidden = true;
  byId("estimate-link").hidden = false;
  byId("employee-payroll").hidden = false;
  byId("employee-history").hidden = false;
  if (directCalculator) {
    const url = new URL(location.href);
    url.searchParams.delete("view");
    history.replaceState(null, "", url);
  }
  selectionVersion++;
  employeeId = id;
  localStorage.setItem("hrmsEmployeeId", String(id));
  byId("current-employee").textContent = `#${id}`;
  byId("employee-name").textContent = employee.empName;
  byId("overview-name").textContent = employee.empName;
  byId("overview-detail").textContent = [employee.designation, employee.stack, employee.email].filter(Boolean).join(" · ");
  byId("overview-pay").hidden = true;
  document.querySelectorAll("[data-go]").forEach(item => item.hidden = false);
  byId("attendance-form").reset();
  byId("employee-find-form").elements.empId.value = id;
  for (const key of ["selection","employee","employee-find","attendance-mark","monthly","calculate","structure","history"]) setMessage(key+"-message", "");
  for (const key of ["basic-salary","hra","other-allowance","pf","esi"]) byId(key).textContent = "—";
  byId("history-rows").replaceChildren();
  byId("structure-form").reset();
  document.querySelector(".create-structure summary").textContent = "Set up salary";
  byId("structure-form").closest("details").open = false;
  loadStructure().catch(() => {});
  loadHistory();
}

function showPage(name) {
  if (!employeeId && name === "attendance") {
    name = "employees";
    setMessage("selection-message", "Select a registered employee first, or add a new employee below.");
  }
  document.querySelectorAll(".page-view").forEach((page) => { page.hidden = page.id !== `${name}-page`; });
  document.querySelectorAll(".nav-item").forEach((item) => {
    item.classList.toggle("active", item.dataset.page === name);
    if (item.dataset.page === name) item.setAttribute("aria-current", "page");
    else item.removeAttribute("aria-current");
  });
  byId("breadcrumb-page").textContent = name[0].toUpperCase() + name.slice(1);
  document.title = byId("breadcrumb-page").textContent + " · HRMS";
}

document.querySelectorAll(".nav-item").forEach((item) => item.addEventListener("click", () => showPage(item.dataset.page)));
document.querySelectorAll("[data-go]").forEach(item => item.addEventListener("click", () => showPage(item.dataset.go)));
document.querySelector(".brand").addEventListener("click", event => {
  event.preventDefault();
  showPage("overview");
});
document.querySelector('#switch-form [value="cancel"]').addEventListener("click", () => byId("employee-dialog").close());

byId("switch-employee").addEventListener("click", () => {
  const dialog = byId("employee-dialog");
  setMessage("switch-message", "");
  dialog.querySelector("input[name=empId]").value = employeeId || "";
  dialog.showModal();
});
byId("switch-form").addEventListener("submit", async (event) => {
  if (event.submitter?.value === "cancel") return;
  event.preventDefault();
  const id = Number(new FormData(event.currentTarget).get("empId"));
  const dialog = byId("employee-dialog");
  byId("switch-confirm").disabled = true;
  try {
    const employee = await findEmployee(id);
    if (!dialog.open || Number(dialog.querySelector("input").value) !== id) return;
    if (!employee) throw new Error(missing(id));
    selectEmployee(employee);
    dialog.close();
    if (byId("attendance-page").hidden && byId("overview-page").hidden) showPage("payroll");
  } catch (error) {
    setMessage("switch-message", error.message, "error");
  } finally {
    byId("switch-confirm").disabled = false;
  }
});

async function loadStructure() {
  if (!employeeId) return;
  const version = selectionVersion;
  try {
    const structure = await api(`/api/payroll/structure/${employeeId}`);
    if (version !== selectionVersion) return;
    byId("basic-salary").textContent = money(structure.basicSalary);
    byId("hra").textContent = money(structure.hra);
    byId("other-allowance").textContent = money(structure.otherAllowance);
    byId("pf").textContent = money(structure.pf);
    byId("esi").textContent = money(structure.esi);
    const form = byId("structure-form");
    if (!form.closest("details").open) {
      for (const input of form.querySelectorAll("input")) input.value = structure[input.name];
    }
    document.querySelector(".create-structure summary").textContent = "Edit salary";
    setMessage("structure-message", "");
    return structure;
  } catch (error) {
    if (version !== selectionVersion) return;
    ["basic-salary", "hra", "other-allowance", "pf", "esi"].forEach((id) => { byId(id).textContent = "—"; });
    setMessage("structure-message", error.status === 404 ? "Set up a salary before calculating pay." : error.message, error.status === 404 ? "" : "error");
    throw error;
  }
}

byId("load-structure").addEventListener("click", () => loadStructure().catch(() => {}));

byId("structure-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  if (!employeeId) return;
  const version = selectionVersion;
  const form = event.currentTarget;
  const button = form.querySelector("button[type=submit]");
  button.disabled = true;
  try {
    const data = Object.fromEntries(new FormData(event.currentTarget).entries());
    const structure = { employeeId, basicSalary: Number(data.basicSalary), hra: Number(data.hra),
      otherAllowance: Number(data.otherAllowance), pf: Number(data.pf), esi: Number(data.esi) };
    if (!await findEmployee(structure.employeeId)) throw new Error(missing(structure.employeeId));
    if (version !== selectionVersion) return;
    await api("/api/payroll/structure", { method: "POST", body: JSON.stringify(structure) });
    if (version !== selectionVersion) return;
    await loadStructure();
    if (version !== selectionVersion) return;
    form.closest("details").open = false;
    setMessage("structure-message", "Salary saved.", "success");
    setMessage("calculate-message", "");
  } catch (error) {
    if (version === selectionVersion) setMessage("structure-message", error.message, "error");
  } finally {
    button.disabled = false;
  }
});

function renderHistory(rows) {
  const tbody = byId("history-rows");
  tbody.replaceChildren();
  const latest = rows[0];
  byId("overview-pay").hidden = false;
  byId("overview-pay").textContent = latest
    ? `${periodName(latest.year, latest.month)} · Net pay ${money(latest.netSalary)}`
    : "No payroll saved yet.";
  if (!rows.length) {
    const row = tbody.insertRow();
    const cell = row.insertCell();
    cell.colSpan = 4;
    cell.className = "empty-cell";
    cell.textContent = "No payroll history for this employee.";
    return;
  }
  rows.forEach((payroll) => {
    const row = tbody.insertRow();
    const period = periodName(payroll.year, payroll.month, "short");
    [period, payroll.presentDays, payroll.totalWorkingDays, money(payroll.netSalary)].forEach((value) => {
      row.insertCell().textContent = value;
    });
  });
}

async function loadHistory() {
  if (!employeeId) return;
  const version = selectionVersion;
  try {
    const rows = await api(`/api/payroll/history/${employeeId}`);
    if (version !== selectionVersion) return;
    renderHistory(rows);
    setMessage("history-message", "", "success");
  } catch (error) {
    if (version === selectionVersion) setMessage("history-message", error.message, "error");
  }
}
byId("load-history").addEventListener("click", loadHistory);

async function monthlyAttendance(id, month, year) {
  try {
    return await api(`/v1/user/api/attendance/employee/${id}/monthly?month=${month}&year=${year}`);
  } catch (error) {
    if (error.status !== 404) throw error;
    if (!await findEmployee(id)) throw new Error(missing(id));
    throw new Error("Monthly attendance could not be loaded. Try again before calculating payroll.");
  }
}

byId("calculate-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  if (!employeeId) return;
  const id = employeeId, version = selectionVersion;
  let calculating = false;
  const button = event.currentTarget.querySelector("button[type=submit]");
  button.disabled = true;
  setMessage("calculate-message", "Checking attendance…");
  try {
    const data = Object.fromEntries(new FormData(event.currentTarget).entries());
    if (!/^[1-9]\d{3}-(0[1-9]|1[0-2])$/.test(data.payrollMonth)) throw new Error("Enter the month as YYYY-MM, for example 2026-12.");
    const [year, month] = data.payrollMonth.split("-").map(Number);
    const attendance = await monthlyAttendance(id, month, year);
    if (version !== selectionVersion) return;
    const params = new URLSearchParams({ employeeId: id, month, year, totalWorkingDays: data.totalWorkingDays,
      presentDays: attendance.presentDays });
    calculating = true;
    const payroll = await api(`/api/payroll/calculate?${params}`, { method: "POST" });
    if (version !== selectionVersion) return;
    setMessage("calculate-message", `${periodName(year, month)} saved. Net pay ${money(payroll.netSalary)} for ${payroll.presentDays} of ${data.totalWorkingDays} working days.`, "success");
    await loadHistory();
  } catch (error) {
    if (version === selectionVersion) setMessage("calculate-message", calculating && error.status === 404
      ? `Create a salary structure for employee #${id} before calculating pay.` : error.message, "error");
  } finally {
    button.disabled = false;
  }
});

byId("employee-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  const form = event.currentTarget;
  const button = form.querySelector("button");
  const data = Object.fromEntries(new FormData(form).entries());
  data.empId = Number(data.empId);
  button.disabled = true;
  try {
    for (const key of ["empName", "stack", "designation"]) {
      data[key] = data[key].trim();
      if (!data[key]) throw new Error("Enter a name, designation and tech stack.");
    }
    if (await findEmployee(data.empId)) throw new Error("That ID is already registered. Use Find and select.");
    const employee = await api("/v1/user/api/addemp", { method: "POST", body: JSON.stringify(data) });
    selectEmployee(employee);
    form.reset();
    setMessage("employee-message", `${employee.empName} added and selected.`, "success");
  } catch (error) {
    setMessage("employee-message", error.message, "error");
  } finally {
    button.disabled = false;
  }
});

byId("employee-find-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  const id = Number(new FormData(event.currentTarget).get("empId"));
  try {
    const employee = await findEmployee(id);
    if (!employee) throw new Error(missing(id));
    selectEmployee(employee);
    setMessage("employee-find-message", [employee.empName, employee.designation, employee.email].filter(Boolean).join(" · "), "success");
  } catch (error) {
    setMessage("employee-find-message", error.message, "error");
  }
});

byId("attendance-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  const comment = new FormData(event.currentTarget).get("comment");
  const version = selectionVersion;
  const button = event.currentTarget.querySelector("button");
  button.disabled = true;
  try {
    const result = await api("/v1/user/api/attendance/markattendance", {
      method: "POST", body: JSON.stringify({ employee: { empId: employeeId }, comment })
    });
    if (version !== selectionVersion) return;
    setMessage("attendance-mark-message", "Marked present for today.", "success");
    setMessage("monthly-message", "");
  } catch (error) {
    if (version === selectionVersion) setMessage("attendance-mark-message", error.status === 409 ? "Attendance is already marked for today." : error.message, "error");
  } finally {
    button.disabled = false;
  }
});

byId("monthly-form").addEventListener("submit", async (event) => {
  event.preventDefault();
  const data = Object.fromEntries(new FormData(event.currentTarget).entries());
  const version = selectionVersion;
  try {
    const result = await monthlyAttendance(employeeId, data.month, data.year);
    if (version !== selectionVersion) return;
    const days = result.presentDays;
    setMessage("monthly-message", `${days} ${days === 1 ? "day" : "days"} present in ${periodName(data.year, data.month)}.`, "success");
  } catch (error) {
    if (version === selectionVersion) setMessage("monthly-message", error.message, "error");
  }
});

function periodName(year, month, format = "long") {
  return new Date(year, month - 1, 1).toLocaleDateString("en-IN", { month: format, year: "numeric" });
}
const now = new Date();
byId("today").textContent = now.toLocaleDateString("en-IN", { weekday: "long", day: "numeric", month: "long", year: "numeric" });
byId("calculate-form").elements.payrollMonth.value = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, "0")}`;
byId("monthly-form").elements.month.value = now.getMonth() + 1;
byId("monthly-form").elements.year.value = now.getFullYear();
showPage(directCalculator ? "payroll" : "employees");
async function restoreSelection() {
  if (!Number.isSafeInteger(savedId) || savedId <= 0) return;
  setMessage("selection-message", "Checking saved employee…");
  try {
    const employee = await findEmployee(savedId);
    if (selectionVersion) return;
    if (!employee) {
      localStorage.removeItem("hrmsEmployeeId");
      byId("employee-form").elements.empId.value = savedId;
      setMessage("selection-message", missing(savedId), "error");
      return;
    }
    selectEmployee(employee);
    showPage("payroll");
  } catch (error) {
    if (!selectionVersion) setMessage("selection-message", error.message, "error");
  }
}
if (!directCalculator) restoreSelection();
