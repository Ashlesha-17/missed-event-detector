import { useEffect, useState } from 'react'

export default function App() {
  const [rows, setRows] = useState([])

  useEffect(() => {
    const load = () =>
      fetch('/api/expectations')
        .then(r => (r.ok ? r.json() : Promise.reject()))
        .then(setRows)
        .catch(() => {})
    load()
    const timer = setInterval(load, 2000)
    return () => clearInterval(timer)
  }, [])

  const send = (type, orderId) =>
    fetch('/api/events', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ type, orderId })
    })

  return (
    <main style={{ padding: 24 }}>
      <h1>Missed-Event Detector</h1>
      <button onClick={() => send('ORDER_PAID', String(Date.now()))}>
        Simulate paid order
      </button>
      <table style={{ margin: '24px auto' }} cellPadding="8">
        <thead>
          <tr><th>Order</th><th>Waiting for</th><th>Status</th><th></th></tr>
        </thead>
        <tbody>
          {[...rows].sort((a, b) => b.id - a.id).slice(0, 20).map(e => (
            <tr key={e.id} style={{ color: e.status === 'MISSED' ? 'red' : undefined }}>
              <td>{e.orderId}</td>
              <td>{e.expectedEvent}</td>
              <td>{e.status}</td>
              <td>
                {e.status === 'PENDING' && (
                  <button onClick={() => send(e.expectedEvent, e.orderId)}>Ship</button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </main>
  )
}