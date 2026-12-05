
import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import axios from 'axios'
import { Landmark, Eye, EyeOff, ShieldCheck, ArrowLeft } from 'lucide-react'
import './Auth.css'

function Login() {
  const [showPassword, setShowPassword] = useState(false)
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')
  const [message, setMessage] = useState('')

  const navigate = useNavigate()

  const handleSubmit = async (e) => {
    e.preventDefault()

    setLoading(true)
    setError('')
    setMessage('')

    try {
      const response = await axios.post(
        'http://localhost:8082/api/auth/login',
        {
          email,
          password
        }
      )

      localStorage.setItem('customerEmail', email)

      console.log(
        'Saved email:',
        localStorage.getItem('customerEmail')
      )

      setMessage(response.data)

      setTimeout(() => {
        navigate('/dashboard')
      }, 1000)

    } catch (err) {
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        'Invalid email or password. Please try again.'
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="auth-page">
      <header className="auth-header">
        <Link to="/" className="brand">
          <span className="brand-mark"><Landmark size={23} /></span>
          <span>
            NORTHSTAR
            <span className="brand-sub">BANK</span>
          </span>
        </Link>
        <Link to="/" className="back-home">
          <ArrowLeft size={16} /> Back to home
        </Link>
      </header>

      <main className="auth-main">
        <div className="auth-content">
          <div className="auth-heading">
            <span className="eyebrow">ONLINE BANKING</span>
            <h1>Welcome back.</h1>
            <p>Sign in to access your Northstar banking account.</p>
          </div>

          <form className="auth-form" onSubmit={handleSubmit}>
            <div className="form-field">
              <label htmlFor="email">Email address</label>
              <input
                id="email"
                type="email"
                placeholder="Enter your email address"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>

            <div className="form-field">
              <label htmlFor="password">Password</label>
              <div className="password-input">
                <input
                  id="password"
                  type={showPassword ? 'text' : 'password'}
                  placeholder="Enter your password"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  required
                />
                <button
                  type="button"
                  onClick={() => setShowPassword(!showPassword)}
                  aria-label="Toggle password visibility"
                >
                  {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
                </button>
              </div>
            </div>

            <div className="form-options">
              <label className="remember-option">
                <input type="checkbox" />
                Remember me
              </label>
              <a href="#forgot-password">Forgot password?</a>
            </div>

            {error && <p className="auth-error">{error}</p>}
            {message && <p className="auth-success">{message}</p>}

            <button
              className="auth-submit"
              type="submit"
              disabled={loading}
            >
              {loading ? 'Signing in...' : 'Sign in'}
            </button>

            <p className="register-prompt">
              Don't have an account? <Link to="/register">Register here</Link>
            </p>
          </form>

          <div className="auth-security">
            <ShieldCheck size={19} />
            <div>
              <strong>Your security matters</strong>
              <p>Never share your password or banking credentials.</p>
            </div>
          </div>
        </div>
      </main>

      <footer className="auth-footer">
        © 2026 Northstar Bank · Demonstration project
      </footer>
    </div>
  )
}

export default Login
