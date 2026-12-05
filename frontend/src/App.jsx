
import Dashboard from './Dashboard'
import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Login from './pages/Login'
import Register from './pages/Register'
import Deposit from './pages/Deposit'
import Withdraw from './pages/Withdraw'
import Transfer from './pages/Transfer'
import Transactions from './pages/Transactions'
import './App.css'
import {
  ArrowRight,
  ArrowUpRight,
  Landmark,
  ShieldCheck,
  CreditCard,
  Wallet,
  Headset,
  Menu,
  X
} from 'lucide-react'
import { useState } from 'react'

function Home() {
  const [menuOpen, setMenuOpen] = useState(false)

  const services = [
    {
      icon: <Wallet />,
      title: 'Everyday banking',
      description: 'A current account that makes managing your everyday money simple.',
      link: 'Explore accounts'
    },
    {
      icon: <ArrowUpRight />,
      title: 'Money transfers',
      description: 'Move money between accounts with a straightforward transfer experience.',
      link: 'Learn about transfers'
    },
    {
      icon: <CreditCard />,
      title: 'Cards and payments',
      description: 'Keep track of your payments and manage your card activity.',
      link: 'Explore payment services'
    }
  ]

  return (
    <div className="website">
      <div className="top-strip">
        <div className="container top-strip-inner">
          <span>Personal banking</span>
          <div>
            <a href="#support">Help & support</a>
            <a href="#security">Security</a>
          </div>
        </div>
      </div>

      <header className="header">
        <div className="container nav-container">
          <a className="brand" href="/">
            <span className="brand-mark"><Landmark size={23} /></span>
            <span>NORTHSTAR<span className="brand-sub">BANK</span></span>
          </a>

          <button
            className="menu-toggle"
            onClick={() => setMenuOpen(!menuOpen)}
            aria-label="Toggle navigation"
          >
            {menuOpen ? <X /> : <Menu />}
          </button>

          <nav className={menuOpen ? 'nav-links open' : 'nav-links'}>
            <a href="/">Home</a>
            <a href="#accounts">Accounts</a>
            <a href="#services">Services</a>
            <a href="#about">About us</a>
            <a href="#support">Contact</a>
          </nav>

          <a className="login-button" href="/login">
            Online banking <ArrowRight size={16} />
          </a>
        </div>
      </header>

      <main>
        <section className="hero">
          <div className="container hero-content">
            <div className="hero-copy">
              <span className="eyebrow">BANKING, MADE CLEAR</span>
              <h1>A better way to manage your <span>money.</span></h1>
              <p>
                Banking should fit into your life. Explore straightforward
                accounts, easy payments and a more convenient way to stay
                on top of your finances.
              </p>
              <div className="hero-actions">
                <a href="#services" className="primary-button">
                  Explore our services <ArrowRight size={17} />
                </a>
                <a href="#about" className="text-button">
                  About Northstar <ArrowUpRight size={17} />
                </a>
              </div>
              <div className="hero-note">
                <ShieldCheck size={18} />
                <span>Designed around clarity, convenience and security.</span>
              </div>
            </div>

            <div className="hero-visual">
              <div className="visual-label">A clearer view of your money</div>
              <div className="bank-card">
                <div className="card-top">
                  <span>NORTHSTAR</span>
                  <Landmark size={22} />
                </div>
                <div className="card-chip"></div>
                <div className="card-number">•••• &nbsp; •••• &nbsp; •••• &nbsp; 2048</div>
                <div className="card-bottom">
                  <span>YOUR NAME</span>
                  <span>DEBIT</span>
                </div>
              </div>
              <div className="visual-caption">
                <span className="caption-line"></span>
                <span>Everyday banking, made simpler.</span>
              </div>
            </div>
          </div>
        </section>

        <section className="intro-section" id="about">
          <div className="container intro-inner">
            <div>
              <span className="eyebrow">WELCOME TO NORTHSTAR</span>
              <h2>Banking that keeps things <span>simple.</span></h2>
            </div>
            <p>
              From everyday payments to keeping an eye on your balance,
              find the banking services you need in one place.
            </p>
          </div>
        </section>

        <section className="services-section" id="services">
          <div className="container">
            <div className="section-heading">
              <div>
                <span className="eyebrow">WHAT WE OFFER</span>
                <h2>Banking for everyday life</h2>
              </div>
              <a href="#accounts" className="section-link">
                View all services <ArrowRight size={16} />
              </a>
            </div>

            <div className="service-grid">
              {services.map((service) => (
                <article className="service-card" key={service.title}>
                  <div className="service-icon">{service.icon}</div>
                  <h3>{service.title}</h3>
                  <p>{service.description}</p>
                  <a href="/login">
                    {service.link} <ArrowUpRight size={15} />
                  </a>
                </article>
              ))}
            </div>
          </div>
        </section>

        <section className="security-section" id="security">
          <div className="container security-inner">
            <div className="security-icon"><ShieldCheck size={30} /></div>
            <div>
              <span className="eyebrow">YOUR SECURITY MATTERS</span>
              <h2>Stay informed. Bank with confidence.</h2>
              <p>
                Learn how to protect your account and recognise common
                online banking risks.
              </p>
            </div>
            <a href="#support" className="security-link">
              Security information <ArrowRight size={17} />
            </a>
          </div>
        </section>

        <section className="online-section" id="online-banking">
          <div className="container online-inner">
            <div>
              <span className="eyebrow">ONLINE BANKING</span>
              <h2>Your banking, all in one place.</h2>
              <p>
                Customer account access will be available here once
                registration and secure sign-in are connected.
              </p>
            </div>
            <a href="/login" className="coming-soon">
              Access online banking
            </a>
          </div>
        </section>
      </main>

      <footer className="footer" id="support">
        <div className="container footer-main">
          <div className="footer-brand">
            <a className="brand footer-logo" href="/">
              <span className="brand-mark"><Landmark size={22} /></span>
              <span>NORTHSTAR<span className="brand-sub">BANK</span></span>
            </a>
            <p>A simpler way to manage everyday banking.</p>
          </div>
          <div className="footer-column">
            <h4>Banking</h4>
            <a href="#accounts">Accounts</a>
            <a href="#services">Payments</a>
            <a href="#services">Transfers</a>
          </div>
          <div className="footer-column">
            <h4>Information</h4>
            <a href="#about">About us</a>
            <a href="#security">Security</a>
            <a href="#support">Contact</a>
          </div>
          <div className="footer-column">
            <h4>Need help?</h4>
            <a href="#support"><Headset size={15} /> Customer support</a>
            <a href="#security">Online safety</a>
          </div>
        </div>
        <div className="container footer-bottom">
          <span>© 2026 Northstar Bank. Demonstration project.</span>
          <span>Northstar Bank is a fictional banking brand.</span>
        </div>
      </footer>
    </div>
  )
}

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/deposit" element={<Deposit />} />
        <Route path="/withdraw" element={<Withdraw />} />
        <Route path="/transfer" element={<Transfer />} />
        <Route path="/transactions" element={<Transactions />} />
      </Routes>
    </BrowserRouter>
  )
}

export default App
