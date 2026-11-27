import { useEffect, useState } from 'react'
import { api } from './api.js'

export default function Course({ course, isAdmin }) {
  const [lessons, setLessons] = useState([])
  const [lesson, setLesson] = useState(null)
  const [question, setQuestion] = useState('')
  const [answer, setAnswer] = useState('')
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const load = () => api(`/lessons?courseId=${course.id}`).then(setLessons).catch(e => setError(e.message))
  useEffect(() => { load() }, [course.id])

  async function askAi(path, body) {
    setLoading(true)
    setError('')
    try {
      setAnswer((await api(path, 'POST', body)).answer)
    } catch (e) {
      setError(e.message)
    } finally {
      setLoading(false)
    }
  }

  function addLesson(e) {
    e.preventDefault()
    const form = e.target
    const data = Object.fromEntries(new FormData(form))
    api('/lessons', 'POST', { ...data, courseId: course.id, position: lessons.length + 1 })
      .then(() => { form.reset(); load() })
      .catch(err => setError(err.message))
  }

  return (
    <div className="space-y-4">
      <h2 className="text-xl font-bold">{course.title}</h2>
      {error && <p className="text-red-600">{error}</p>}
      <div className="flex flex-wrap gap-2">
        {lessons.map(l => (
          <button key={l.id} className="btn" onClick={() => { setLesson(l); setAnswer('') }}>{l.title}</button>
        ))}
      </div>
      {lesson && (
        <div className="card space-y-3">
          <p className="whitespace-pre-wrap">{lesson.content}</p>
          <form className="flex gap-2" onSubmit={e => { e.preventDefault(); askAi('/ai/chat', { lessonId: lesson.id, question }) }}>
            <input className="input" placeholder="AI тьюторға сұрақ" value={question}
                   onChange={e => setQuestion(e.target.value)} required />
            <button className="btn" disabled={loading}>Сұрау</button>
          </form>
          <button className="btn" disabled={loading} onClick={() => askAi(`/ai/quiz/${lesson.id}`)}>Тест құрастыру</button>
          {loading && <p>Күте тұрыңыз...</p>}
          {answer && <p className="whitespace-pre-wrap rounded bg-indigo-50 p-3">{answer}</p>}
        </div>
      )}
      {isAdmin && (
        <form onSubmit={addLesson} className="card space-y-2">
          <h3 className="font-bold">Жаңа сабақ</h3>
          <input className="input" name="title" placeholder="Тақырыбы" required />
          <textarea className="input" name="content" placeholder="Мазмұны" required />
          <button className="btn">Қосу</button>
        </form>
      )}
    </div>
  )
}
