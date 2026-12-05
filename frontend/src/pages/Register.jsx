
import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import axios from 'axios'
import { Landmark, ArrowRight, Eye, EyeOff, ShieldCheck } from 'lucide-react'
import './Auth.css'

function Register() {
  const [showPassword, setShowPassword] = useState(false)
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  const navigate = useNavigate()

  const [formData, setFormData] = useState({
    fullName: '',
    email: '',
    phone: '',
    password: ''
  })

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()

    setLoading(true)
    setMessage('')
    setError('')

    try {
      const response = await axios.post(
        'http://localhost:8082/api/auth/register',
        {
          name: formData.fullName,
          email: formData.email,
          phone: formData.phone,
          password: formData.password
        }
      )

      setMessage(response.data)
      setFormData({
        fullName: '',
        email: '',
        phone: '',
        password: ''
      })

      setTimeout(() => navigate('/login'), 1500)

    } catch (err) {
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        'Registration failed. Please try again.'
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="auth-page">
      <div className="auth-header">
        <Link to="/" className="brand">
          <span className="brand-mark"><Landmark size={23} /></span>
          <span>NORTHSTAR<span className="brand-sub">BANK</span></span>
        </Link>
        <Link to="/login" className="auth-back">Already a customer? Sign in</Link>
      </div>

      <div className="auth-container">
        <div className="auth-card">
          <span className="eyebrow">GET STARTED</span>
          <h1>Create your account</h1>
          <p className="auth-description">
            Enter your details to get started with Northstar Bank.
          </p>

          <form onSubmit={handleSubmit}>
            <label>Full name</label>
            <input
              type="text"
              name="fullName"
              placeholder="Enter your full name"
              value={formData.fullName}
              onChange={handleChange}
              required
            />

            <label>Email address</label>
            <input
              type="email"
              name="email"
              placeholder="Enter your email"
              value={formData.email}
              onChange={handleChange}
              required
            />

            <label>Phone number</label>
            <input
              type="tel"
              name="phone"
              placeholder="Enter your phone number"
              value={formData.phone}
              onChange={handleChange}
              required
            />

            <label>Password</label>
            <div className="password-field">
              <input
                type={showPassword ? 'text' : 'password'}
                name="password"
                placeholder="Create a password"
                value={formData.password}
                onChange={handleChange}
                minLength={8}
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

            {error && <p className="auth-error">{error}</p>}
            {message && <p className="auth-success">{message}</p>}

            <button
              type="submit"
              className="auth-submit"
              disabled={loading}
            >
              {loading ? 'Creating account...' : 'Create account'}
              {!loading && <ArrowRight size={17} />}
            </button>
          </form>

          <div className="auth-security">
            <ShieldCheck size={18} />
            <span>Your information will be handled securely.</span>
          </div>

          <p className="auth-switch">
            Already registered? <Link to="/login">Sign in</Link>
          </p>
        </div>
      </div>

      <p className="auth-footer">
        © 2026 Northstar Bank. Demonstration project.
      </p>
    </div>
  )
}

export default Register
