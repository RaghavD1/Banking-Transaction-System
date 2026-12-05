
import { useState } from 'react'
import axios from 'axios'
import { useNavigate } from 'react-router-dom'

function Deposit() {
  const [amount, setAmount] = useState('')
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  const navigate = useNavigate()
  const accountNumber = '1000000004'

  const handleDeposit = async (e) => {
    e.preventDefault()

    setLoading(true)
    setMessage('')
    setError('')

    try {
      const transactionId = crypto.randomUUID()

      await axios.post(
        'http://localhost:8082/api/transactions/deposit',
        null,
        {
          params: {
            accountNumber,
            amount,
            transactionId
          }
        }
      )

      setMessage('Deposit successful!')
      setAmount('')

      setTimeout(() => {
        navigate('/dashboard')
      }, 1500)

    } catch (err) {
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        'Deposit failed. Please try again.'
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="deposit-page">
      <h1>Deposit Money</h1>
      <p>Account Number: {accountNumber}</p>

      <form onSubmit={handleDeposit}>
        <label>Enter Amount (₹)</label>

        <input
          type="number"
          min="0.01"
          step="0.01"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          placeholder="Enter deposit amount"
          required
        />

        {message && <p style={{ color: 'green' }}>{message}</p>}
        {error && <p style={{ color: 'red' }}>{error}</p>}

        <button type="submit" disabled={loading}>
          {loading ? 'Processing...' : 'Deposit'}
        </button>
      </form>

      <button onClick={() => navigate('/dashboard')}>
        Back to Dashboard
      </button>
    </div>
  )
}

export default Deposit
