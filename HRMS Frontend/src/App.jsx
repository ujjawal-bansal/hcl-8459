import { useState } from 'react'
import {
  Link,
  Navigate,
  NavLink,
  Route,
  Routes,
  useNavigate,
} from 'react-router-dom'
import './App.css'
import Dashboard from './components/Dashboard'
import Home from './components/Home'
import Login from './components/Login'
import Registration from './components/Registration'

function App() {
  const [user, setUser] = useState(null)
  const navigate = useNavigate()

  // This is a demo login. A real app would call an API here.
  function loginUser(name) {
    setUser(name)
    navigate('/dashboard')
  }

  function logoutUser() {
    setUser(null)
    navigate('/')
  }

  return (
    <>
      <nav className="site-navigation">
        <div className="page-container navigation-content">
          <Link className="brand-link" to="/">
            Attendance Portal
          </Link>

          <div className="navigation-links">
            {!user && (
              <>
                <NavLink className="link-button" to="/login">
                  Login
                </NavLink>
                <NavLink className="button button-primary" to="/registration">
                  Register
                </NavLink>
              </>
            )}

            {user && (
              <NavLink className="button button-outline" to="/dashboard">
                Dashboard
              </NavLink>
            )}
          </div>
        </div>
      </nav>

      <div className="page-container">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<Login onLogin={loginUser} />} />
          <Route
            path="/registration"
            element={<Registration onRegister={loginUser} />}
          />
          <Route
            path="/dashboard"
            element={
              user ? (
                <Dashboard user={user} onLogout={logoutUser} />
              ) : (
                <Navigate to="/login" replace />
              )
            }
          />
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </div>
    </>
  )
}

export default App
