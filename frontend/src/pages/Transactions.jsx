
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useNavigate } from 'react-router-dom'

function Transactions() {
  const [transactions, setTransactions] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const navigate = useNavigate()
  const accountNumber = '1000000004'

  useEffect(() => {
    const fetchTransactions = async () => {
      try {
        const response = await axios.get(
          `http://localhost:8082/api/transactions/history/${accountNumber}`
        )

        setTransactions(response.data)
      } catch (err) {
        setError('Unable to fetch transaction history.')
      } finally {
        setLoading(false)
      }
    }

    fetchTransactions()
  }, [])

  const formatDate = (date) => {
    return date ? new Date(date).toLocaleString('en-IN') : 'N/A'
  }

  const formatAmount = (amount) => {
    return Number(amount).toLocaleString('en-IN', {
      style: 'currency',
      currency: 'INR'
    })
  }

  return (
    <div className="transactions-page">
      <h1>Transaction History</h1>
      <p>Account Number: {accountNumber}</p>

      {loading ? (
        <p>Loading transactions...</p>
      ) : error ? (
        <p style={{ color: 'red' }}>{error}</p>
      ) : transactions.length === 0 ? (
        <p>No transactions found.</p>
      ) : (
        <div className="transactions-table-container">
          <table className="transactions-table">
            <thead>
              <tr>
                <th>Transaction ID</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Status</th>
                <th>Date</th>
              </tr>
            </thead>

            <tbody>
              {transactions.map((transaction) => (
                <tr key={transaction.id}>
                  <td>{transaction.transactionId}</td>
                  <td>{transaction.type}</td>
                  <td>{formatAmount(transaction.amount)}</td>
                  <td>{transaction.status}</td>
                  <td>{formatDate(transaction.createdAt)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      <button onClick={() => navigate('/dashboard')}>
        Back to Dashboard
      </button>
    </div>
  )
}

export default Transactions
