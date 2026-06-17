# API Contract: dva-backend

**Base URL (local)**: `http://localhost:8080/dva-backend`

**Format**: JSON (`Content-Type: application/json`)

---

## Health Check

```
GET /dva-backend/actuator/health
```

**Response 200**:
```json
{
  "status": "UP"
}
```

**Response 503** (DB bağlantısı kurulamazsa):
```json
{
  "status": "DOWN",
  "components": {
    "db": { "status": "DOWN" }
  }
}
```

---

## CORS

Development ortamında izin verilen origin'ler:

| Origin | Modül |
|--------|-------|
| `http://localhost:5173` | dva-applicant-frontend (Vite) |
| `http://localhost:8081` | dva-management-frontend (Vue CLI) |

İzin verilen metodlar: `GET, POST, PUT, DELETE, OPTIONS`

---

## Gelecek Endpoint'ler

İskelet aşamasında başka endpoint tanımlanmamıştır. Domain endpoint'leri feature spec'leri geliştikçe bu dosyaya eklenecektir.
