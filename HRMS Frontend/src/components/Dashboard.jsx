import { useEffect, useState } from 'react'
import { API_BASE_URL } from '../api'

function Dashboard({ user, onLogout }) {
  const [employees, setEmployees] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  // Search employee states
  const [searchId, setSearchId] = useState('')
  const [searchedEmployee, setSearchedEmployee] = useState(null)
  const [searchError, setSearchError] = useState('')
  const [searchLoading, setSearchLoading] = useState(false)

  // Fetch all employees
  useEffect(() => {
    async function getEmployees() {
      try {
        const response = await fetch(`${API_BASE_URL}/getemp`)
        if (!response.ok) throw new Error('Request failed')
        const data = await response.json()

        setEmployees(data)
      } catch {
        setError('Failed to fetch employees.')
      } finally {
        setLoading(false)
      }
    }

    getEmployees()
  }, [])

  // Fetch employee by ID
  async function handleSearchEmployee(e) {
    e.preventDefault()

    setSearchedEmployee(null)
    setSearchError('')
    try {
      setSearchLoading(true)
      const response = await fetch(
        `${API_BASE_URL}/getempbyid?empId=${searchId}`
      )
      if (!response.ok) throw new Error('Request failed')
      const employee = await response.json()
      if (employee && employee.empId) {
        setSearchedEmployee(employee)
      } else {
        setSearchError('Employee not found.')
      }
    } catch {
      setSearchError('Failed to fetch employee.')
    } finally {
      setSearchLoading(false)
    }
  }

  return (
    <main>
      <p>Welcome, {user}!</p>
      <p>Here are the registered employees.</p>
      {/* Search employee by ID */}
      <section className="activity-card">
    <div className="card-content">
      <h2 className="card-title">Find Employee by ID</h2>
      <form onSubmit={handleSearchEmployee}>
        <input
          type="number"
          value={searchId}
          onChange={(e) => setSearchId(e.target.value)}
          placeholder="Enter employee ID"
          required
        />
        <button
          type="submit"
          className="button button-primary"
          disabled={searchLoading}
        >
          {searchLoading ? 'Searching...' : 'Search'}
        </button>
      </form>
      {searchError && (
        <p className="text-danger">{searchError}</p>
      )}
      {searchedEmployee && (
        <div>
          <h3>Employee Details</h3>
          <p><strong>ID:</strong> {searchedEmployee.empId}</p>
          <p><strong>Name:</strong> {searchedEmployee.empName}</p>
          <p><strong>Designation:</strong> {searchedEmployee.designation}</p>
          <p><strong>Stack:</strong> {searchedEmployee.progStack}</p>
          <p><strong>Email:</strong> {searchedEmployee.email}</p>
        </div>
      )}
    </div>
      </section>
      {/* Display all employees */}
      <section className="activity-card">
    <div className="card-content">
      <h2 className="card-title">All Employees</h2>
      {loading && (
        <p className="muted-text">Loading employees...</p>
      )}
      {error && (
        <p className="text-danger">{error}</p>
      )}
      {!loading && !error && employees.length === 0 && (
        <p className="muted-text">No employees found.</p>
      )}
      {!loading && !error && employees.length > 0 && (
        <div className="table-wrapper">
          <table className="attendance-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Designation</th>
                <th>Stack</th>
                <th>Email</th>
              </tr>
            </thead>
            <tbody>
              {employees.map((employee) => (
                <tr key={employee.empId}>
                  <td>{employee.empId}</td>
                  <td>{employee.empName}</td>
                  <td>{employee.designation}</td>
                  <td>{employee.progStack}</td>
                  <td>{employee.email}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
      </section>
      <button
        className="link-button sign-out-button"
        onClick={onLogout}
      >
        Sign out
      </button>
    </main>

  )
}

export default Dashboard
