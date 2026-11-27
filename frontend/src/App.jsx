import { useState } from 'react'
import Auth from './Auth.jsx'
import Courses from './Courses.jsx'
import Course from './Course.jsx'

export default function App() {
  const [user, setUser] = useState(() => JSON.parse(localStorage.getItem('user')))
  const [course, setCourse] = useState(null)

  if (!user) return <Auth onLogin={setUser} />

  const logout = () => {
    localStorage.clear()
    setUser(null)
    setCourse(null)
  }

  return (
    <div className="mx-auto max-w-4xl p-4">
      <header className="mb-6 flex items-center justify-between">
        <button className="text-2xl font-bold text-indigo-700" onClick={() => setCourse(null)}>SmartLearn</button>
        <div>{user.name} · <button className="underline" onClick={logout}>Шығу</button></div>
      </header>
      {course
        ? <Course course={course} isAdmin={user.role === 'ADMIN'} />
        : <Courses isAdmin={user.role === 'ADMIN'} onOpen={setCourse} />}
    </div>
  )
}
