import { Link } from 'react-router-dom'

function Home() {
  const features = [
    {
      title: 'Quick check-in',
      description: 'Record your daily attendance in seconds.',
    },
    {
      title: 'Clear insights',
      description: 'See attendance summaries and recent activity at a glance.',
    },
    {
      title: 'Secure access',
      description: 'Keep employee attendance data in one focused workspace.',
    },
  ]

  return (
    <main>
      <section className="hero-section">
        <span className="badge badge-primary">Attendance Portal</span>
        <h1 className="hero-title">Manage attendance with confidence.</h1>
        <p className="hero-description">
          A simple workspace for employees and administrators to record, review,
          and understand attendance.
        </p>

        <div className="hero-actions">
          <Link className="button button-primary button-large" to="/login">
            Sign in
          </Link>
          <Link className="button button-outline button-large" to="/registration">
            Create account
          </Link>
        </div>
      </section>

      <section className="feature-grid">
        {features.map((feature) => (
          <div className="feature-card" key={feature.title}>
            <div className="card-content">
              <h2 className="card-title">{feature.title}</h2>
              <p className="muted-text">{feature.description}</p>
            </div>
          </div>
        ))}
      </section>
    </main>
  )
}

export default Home
