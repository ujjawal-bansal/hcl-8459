import { useState } from 'react'
import { API_BASE_URL } from '../api'

function Registration() {
  const [form, setForm] = useState({
    empName: '',
    designation: '',
    progStack: '',
    email: '',
  })

  const [loading, setLoading] = useState(false)

  function change(event) {
    const { name, value } = event.target

    setForm({
      ...form,
      [name]: value,
    })
  }

  async function submit(event) {
    event.preventDefault()

    setLoading(true)

    try {
      const response = await fetch(`${API_BASE_URL}/addemp`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(form),
      })

      if (!response.ok) {
        const errorText = await response.text()
        throw new Error(errorText || `Request failed: ${response.status}`)
      }

      const savedEmployee = await response.json()

      alert(`Employee saved successfully! ID: ${savedEmployee.empId}`)

      setForm({
        empName: '',
        designation: '',
        progStack: '',
        email: '',
      })
    } catch (error) {
      console.error('Error saving employee:', error)
      alert(`Failed to save employee: ${error.message}`)
    } finally {
      setLoading(false)
    }
  }

  return (
    <main className="container py-5">
      <div className="row justify-content-center">
        <div className="col-12 col-md-8 col-lg-5">
          <div className="card shadow-sm">
            <div className="card-body p-4">
              <h1 className="h3 mb-2">Register Employee</h1>

              <p className="text-secondary mb-4">
                Enter employee details.
              </p>

              <form onSubmit={submit}>
                <input
                  className="form-control mb-3"
                  name="empName"
                  placeholder="Employee name"
                  value={form.empName}
                  onChange={change}
                  required
                />

                <input
                  className="form-control mb-3"
                  name="designation"
                  placeholder="Designation"
                  value={form.designation}
                  onChange={change}
                  required
                />

                <input
                  className="form-control mb-3"
                  name="progStack"
                  placeholder="Programming stack"
                  value={form.progStack}
                  onChange={change}
                  required
                />

                <input
                  className="form-control mb-4"
                  name="email"
                  type="email"
                  placeholder="Email address"
                  value={form.email}
                  onChange={change}
                  required
                />

                <button
                  className="btn btn-primary w-100"
                  type="submit"
                  disabled={loading}
                >
                  {loading ? 'Saving...' : 'Register Employee'}
                </button>
              </form>
            </div>
          </div>
        </div>
      </div>
    </main>
  )
}

export default Registration
