const BASE = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

export async function api(path, method = 'GET', body) {
  const token = localStorage.getItem('token')
  const res = await fetch(BASE + path, {
    method,
    headers: {
      'Content-Type': 'application/json',
      ...(token && { Authorization: `Bearer ${token}` }),
    },
    body: body && JSON.stringify(body),
  })
  if (res.status === 401 && token) {
    localStorage.clear()
    location.reload()
  }
  if (!res.ok) {
    const error = await res.json().catch(() => ({}))
    throw new Error(error.detail || `Қате: ${res.status}`)
  }
  return res.status === 204 ? null : res.json()
}
