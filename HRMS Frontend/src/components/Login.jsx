import { useState } from 'react'
import { Link } from 'react-router-dom'

function Login({ onLogin }) {
  const [name, setName] = useState('')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')

  function handleSubmit(event) {
    event.preventDefault()

    onLogin(name || 'Employee')
  }

  return (
    <main className="container py-5">
      <div className="row justify-content-center">
        <div className="col-12 col-md-8 col-lg-5">
          <div className="card shadow-sm">
            <div className="card-body p-4">
              <h1 className="card-title h3 mb-2">Welcome back</h1>
              <p className="card-text text-secondary mb-4">
            Sign in to access your attendance dashboard.
              </p>

              <form onSubmit={handleSubmit}>
                <div className="mb-3">
                  <label className="form-label" htmlFor="login-name">
                    Name
                  </label>
                  <input
                    className="form-control"
                    id="login-name"
                    type="text"
                    placeholder="Enter your name"
                    value={name}
                    onChange={(event) => setName(event.target.value)}
                    required
                  />
                </div>

                <div className="mb-3">
                  <label className="form-label" htmlFor="login-email">
                    Email address
                  </label>
                  <input
                    className="form-control"
                    id="login-email"
                    type="email"
                    placeholder="Enter your email"
                    autoComplete="email"
                    value={email}
                    onChange={(event) => setEmail(event.target.value)}
                    required
                  />
                </div>

                <div className="mb-4">
                  <label className="form-label" htmlFor="login-password">
                    Password
                  </label>
                  <input
                    className="form-control"
                    id="login-password"
                    type="password"
                    placeholder="Enter your password"
                    autoComplete="current-password"
                    value={password}
                    onChange={(event) => setPassword(event.target.value)}
                    required
                  />
                </div>

                <button className="btn btn-primary w-100" type="submit">
                  Sign in
                </button>
              </form>

              <p className="text-center text-secondary mt-4 mb-0">
                New here? <Link to="/registration">Create an account</Link>
              </p>
            </div>
          </div>
        </div>
      </div>
    </main>
  )
}

export default Login
