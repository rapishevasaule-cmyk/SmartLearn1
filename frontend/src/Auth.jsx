import { useState } from 'react'
import { api } from './api.js'

export default function Auth({ onLogin }) {
  const [isRegister, setRegister] = useState(false)
  const [error, setError] = useState('')

  async function submit(e) {
    e.preventDefault()
    const data = Object.fromEntries(new FormData(e.target))
    try {
      const res = await api(isRegister ? '/auth/register' : '/auth/login', 'POST', data)
      const user = { name: res.name, role: res.role }
      localStorage.setItem('token', res.token)
      localStorage.setItem('user', JSON.stringify(user))
      onLogin(user)
    } catch (err) {
      setError(err.message)
    }
  }

  return (
    <form onSubmit={submit} className="card mx-auto mt-20 max-w-sm space-y-3">
      <h1 className="text-xl font-bold">{isRegister ? 'Тіркелу' : 'Кіру'}</h1>
      {isRegister && <input className="input" name="name" placeholder="Аты" required />}
      <input className="input" name="email" type="email" placeholder="Email" required />
      <input className="input" name="password" type="password" placeholder="Құпиясөз" minLength={8} required />
      {error && <p className="text-red-600">{error}</p>}
      <button className="btn w-full">{isRegister ? 'Тіркелу' : 'Кіру'}</button>
      <button type="button" className="text-sm underline" onClick={() => setRegister(!isRegister)}>
        {isRegister ? 'Аккаунтым бар' : 'Тіркелу'}
      </button>
    </form>
  )
}
