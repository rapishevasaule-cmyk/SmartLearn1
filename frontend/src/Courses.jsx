import { useEffect, useState } from 'react'
import { api } from './api.js'

export default function Courses({ isAdmin, onOpen }) {
  const [courses, setCourses] = useState([])
  const [mine, setMine] = useState([])
  const [query, setQuery] = useState('')
  const [page, setPage] = useState(0)
  const [pages, setPages] = useState(1)
  const [advice, setAdvice] = useState('')
  const [error, setError] = useState('')

  async function load() {
    const res = await api(`/courses?query=${encodeURIComponent(query)}&page=${page}`)
    setCourses(res.content)
    setPages(res.page.totalPages)
    setMine(await api('/enrollments'))
  }

  useEffect(() => { load().catch(e => setError(e.message)) }, [query, page])

  const run = action => action().then(load).catch(e => setError(e.message))

  function create(e) {
    e.preventDefault()
    const form = e.target
    run(async () => {
      await api('/courses', 'POST', Object.fromEntries(new FormData(form)))
      form.reset()
    })
  }

  return (
    <div className="space-y-4">
      {error && <p className="text-red-600">{error}</p>}
      <input className="input" placeholder="Курс іздеу..." value={query}
             onChange={e => { setQuery(e.target.value); setPage(0) }} />
      <div className="grid gap-4 sm:grid-cols-2">
        {courses.map(c => {
          const enrollment = mine.find(m => m.courseId === c.id)
          return (
            <div key={c.id} className="card space-y-2">
              <h2 className="font-bold">{c.title}</h2>
              <p className="text-sm text-slate-600">{c.category} · {c.description}</p>
              {enrollment && <p className="text-sm">Прогресс: {enrollment.progress}%</p>}
              <div className="flex flex-wrap gap-2">
                <button className="btn" onClick={() => onOpen(c)}>Ашу</button>
                {enrollment ? (
                  <button className="btn" disabled={enrollment.progress >= 100}
                          onClick={() => run(() => api(`/enrollments/${enrollment.id}`, 'PATCH',
                            { progress: Math.min(100, enrollment.progress + 25) }))}>+25%</button>
                ) : (
                  <button className="btn" onClick={() => run(() => api('/enrollments', 'POST', { courseId: c.id }))}>Жазылу</button>
                )}
                {isAdmin && <button className="text-red-600"
                  onClick={() => confirm('Өшіру керек пе?') && run(() => api(`/courses/${c.id}`, 'DELETE'))}>Өшіру</button>}
              </div>
            </div>
          )
        })}
      </div>
      <div className="flex items-center gap-3">
        <button className="btn" disabled={page === 0} onClick={() => setPage(page - 1)}>←</button>
        <span>{page + 1} / {Math.max(pages, 1)}</span>
        <button className="btn" disabled={page + 1 >= pages} onClick={() => setPage(page + 1)}>→</button>
      </div>
      <button className="btn" onClick={() => api('/ai/recommend').then(r => setAdvice(r.answer)).catch(e => setError(e.message))}>
        AI ұсынысы
      </button>
      {advice && <p className="card whitespace-pre-wrap">{advice}</p>}
      {isAdmin && (
        <form onSubmit={create} className="card space-y-2">
          <h3 className="font-bold">Жаңа курс</h3>
          <input className="input" name="title" placeholder="Атауы" required />
          <input className="input" name="category" placeholder="Санаты" required />
          <textarea className="input" name="description" placeholder="Сипаттамасы" required />
          <button className="btn">Қосу</button>
        </form>
      )}
    </div>
  )
}
