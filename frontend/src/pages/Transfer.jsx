
import { useState } from 'react'
import axios from 'axios'
import { useNavigate } from 'react-router-dom'

function Transfer() {
  const [toAccountNumber, setToAccountNumber] = useState('')
  const [amount, setAmount] = useState('')
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  const navigate = useNavigate()

  const fromAccountNumber = '1000000004'

  const handleTransfer = async (e) => {
    e.preventDefault()

    setLoading(true)
    setMessage('')
    setError('')

    if (toAccountNumber === fromAccountNumber) {
      setError('You cannot transfer money to your own account.')
      setLoading(false)
      return
    }

    try {
      const transactionId = crypto.randomUUID()

      await axios.post(
        'http://localhost:8082/api/transactions/transfer',
        null,
        {
          params: {
            fromAccountNumber,
            toAccountNumber,
            amount,
            transactionId
          }
        }
      )

      setMessage('Money transferred successfully!')
      setAmount('')
      setToAccountNumber('')

      setTimeout(() => {
        navigate('/dashboard')
      }, 1500)

    } catch (err) {
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        'Transfer failed. Please check the account details and try again.'
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="transfer-page">
      <h1>Transfer Money</h1>

      <p>From Account: {fromAccountNumber}</p>

      <form onSubmit={handleTransfer}>
        <label>Recipient Account Number</label>
        <input
          type="text"
          value={toAccountNumber}
          onChange={(e) => setToAccountNumber(e.target.value)}
          placeholder="Enter recipient account number"
          required
        />

        <label>Enter Amount (₹)</label>
        <input
          type="number"
          min="0.01"
          step="0.01"
          value={amount}
          onChange={(e) => setAmount(e.target.value)}
          placeholder="Enter transfer amount"
          required
        />

        {message && <p style={{ color: 'green' }}>{message}</p>}
        {error && <p style={{ color: 'red' }}>{error}</p>}

        <button type="submit" disabled={loading}>
          {loading ? 'Processing...' : 'Transfer Money'}
        </button>
      </form>

      <button onClick={() => navigate('/dashboard')}>
        Back to Dashboard
      </button>
    </div>
  )
}

export default Transfer
