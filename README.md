# DVA PoC

Digital Case Tool Proof of Concept.

## Modüller

| Modül | Teknoloji | Port |
|-------|-----------|------|
| `dva-backend` | Spring Boot 2.7.18, Java 11, Oracle JPA | 8080 |
| `dva-applicant-frontend` | Vue 3, Vite, TailwindCSS | 5173 |
| `dva-management-frontend` | Vue 2, Vue CLI, element-ui, Vuex | 8081 |

## Ortam Değişkenleri

Backend başlatılmadan önce aşağıdaki ortam değişkenleri tanımlanmalıdır:

```
DB_URL=jdbc:oracle:thin:@<host>:<port>/<service_name>
DB_USERNAME=<kullanıcı_adı>
DB_PASSWORD=<şifre>
```

Örnek için `.env.example` dosyasına bakın.

## Başlatma

### Backend

```bash
cd dva-backend
mvn spring-boot:run
```

Doğrulama: `curl http://localhost:8080/dva-backend/actuator/health`

### Applicant Frontend

```bash
cd dva-applicant-frontend
npm install
npm run dev
```

Tarayıcıda `http://localhost:5173` adresini açın.

### Management Frontend

```bash
cd dva-management-frontend
npm install
npm run serve
```

Tarayıcıda `http://localhost:8081` adresini açın.

## Ayrıntılı Bilgi

Kurulum ve doğrulama adımları için `specs/001-module-setup/quickstart.md` dosyasına bakın.
