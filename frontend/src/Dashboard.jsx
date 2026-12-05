
import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import axios from 'axios'
import {
  Landmark,
  Wallet,
  ArrowUpRight,
  ArrowDownLeft,
  History,
  LogOut
} from 'lucide-react'

function Dashboard() {
  const [account, setAccount] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const customerEmail = localStorage.getItem('customerEmail')

  useEffect(() => {
    const fetchAccount = async () => {
      try {
        const response = await axios.get(
          'http://localhost:8082/api/accounts'
        )

        const customerAccount = response.data.find(
          (item) => item.customer?.email === customerEmail
        )

        if (customerAccount) {
          setAccount(customerAccount)
        } else {
          setError('No bank account found for this customer.')
        }
      } catch (err) {
        setError('Unable to fetch account details.')
      } finally {
        setLoading(false)
      }
    }

    if (customerEmail) {
      fetchAccount()
    } else {
      setError('Customer information not found. Please log in again.')
      setLoading(false)
    }
  }, [customerEmail])

  const handleLogout = () => {
    localStorage.removeItem('customerEmail')
  }

  return (
    <div className="dashboard">
      <header className="dashboard-header">
        <Link to="/" className="brand">
          <Landmark size={24} />
          <span>NORTHSTAR BANK</span>
        </Link>

        <Link
          to="/login"
          className="dashboard-logout"
          onClick={handleLogout}
        >
          <LogOut size={18} /> Logout
        </Link>
      </header>

      <main className="dashboard-main">
        <div className="dashboard-welcome">
          <p>YOUR PERSONAL BANKING</p>
          <h1>Welcome to Northstar Bank</h1>
          <span>Here's an overview of your banking activity.</span>
        </div>

        {loading ? (
          <p>Loading account details...</p>
        ) : error ? (
          <p className="auth-error">{error}</p>
        ) : (
          <>
            <section className="dashboard-balance">
              <div>
                <p>Available Balance</p>
                <h2>
                  {Number(account.balance).toLocaleString('en-IN', {
                    style: 'currency',
                    currency: 'INR'
                  })}
                </h2>
                <span>Account Number: {account.accountNumber}</span>
              </div>
              <Wallet size={42} />
            </section>

            <h2 className="dashboard-section-title">Quick Actions</h2>

            <section className="dashboard-actions">
              <Link to="/deposit" className="dashboard-action">
                <ArrowDownLeft size={25} />
                <h3>Deposit</h3>
                <p>Add money to your account</p>
              </Link>

              <Link to="/withdraw" className="dashboard-action">
                <ArrowUpRight size={25} />
                <h3>Withdraw</h3>
                <p>Withdraw money from your account</p>
              </Link>

              <Link to="/transfer" className="dashboard-action">
                <Landmark size={25} />
                <h3>Transfer</h3>
                <p>Transfer money to another account</p>
              </Link>

              <Link to="/transactions" className="dashboard-action">
                <History size={25} />
                <h3>Transactions</h3>
                <p>View your transaction history</p>
              </Link>
            </section>
          </>
        )}
      </main>
    </div>
  )
}

export default Dashboard
