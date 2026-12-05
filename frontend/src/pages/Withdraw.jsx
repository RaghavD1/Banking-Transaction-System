
import { useState } from 'react'
import axios from 'axios'
import { useNavigate } from 'react-router-dom'

function Withdraw() {
  const [amount, setAmount] = useState('')
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  const navigate = useNavigate()
  const accountNumber = '1000000004'

  const handleWithdraw = async (e) => {
    e.preventDefault()

    setLoading(true)
    setMessage('')
    setError('')

    try {
      const transactionId = crypto.randomUUID()

      await axios.post(
        'http://localhost:8082/api/transactions/withdraw',
        null,
        {
          params: {
            accountNumber,
            amount,
            transactionId
          }
        }
      )

      setMessage('Withdrawal successful!')
      setAmount('')

      setTimeout(() => {
        navigate('/dashboard')
      }, 1500)

    } catch (err) {
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        'Withdrawal failed. Please try again.'
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="withdraw-page">
      <h1>Withdraw Money</h1>
      <p>Account Number: {accountNumber}</p>

      <form onSubmit={handleWithdraw}>
        <label>Enter Amount (₹)</label>

        <input
          type="number"
          min="0.01"
          step="0.01"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          placeholder="Enter withdrawal amount"
          required
        />

        {message && <p style={{ color: 'green' }}>{message}</p>}
        {error && <p style={{ color: 'red' }}>{error}</p>}

        <button type="submit" disabled={loading}>
          {loading ? 'Processing...' : 'Withdraw'}
        </button>
      </form>

      <button onClick={() => navigate('/dashboard')}>
        Back to Dashboard
      </button>
    </div>
  )
}

export default Withdraw
