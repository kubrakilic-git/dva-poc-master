# Quickstart: Module Setup

**Date**: 2026-06-16

Her üç modülün lokalde nasıl başlatılacağını ve başarıyla çalıştığının nasıl doğrulanacağını açıklar.

---

## Ön Koşullar

| Araç | Minimum Sürüm |
|------|--------------|
| Java | 11 |
| Maven | 3.6+ |
| Node.js | 18+ |
| npm | 9+ |

Ortam değişkenleri tanımlanmış olmalıdır:

```
DB_URL=jdbc:oracle:thin:@<host>:<port>/<service_name>
DB_USERNAME=<kullanıcı_adı>
DB_PASSWORD=<şifre>
```

---

## 1. dva-backend

```bash
cd dva-backend
mvn spring-boot:run
```

**Doğrulama**:

```bash
curl http://localhost:8080/dva-backend/actuator/health
# Beklenen: {"status":"UP"}
```

Konsol çıktısında şunları görmelisiniz:
- `Tomcat started on port(s): 8080`
- `HikariPool ... - Start completed`

---

## 2. dva-applicant-frontend

```bash
cd dva-applicant-frontend
npm install
npm run dev
```

**Doğrulama**: Tarayıcıda `http://localhost:5173` açın. Uygulama ana sayfası hatasız yüklenmelidir.

---

## 3. dva-management-frontend

```bash
cd dva-management-frontend
npm install
npm run serve
```

**Doğrulama**: Tarayıcıda `http://localhost:8081` açın. Uygulama ana sayfası hatasız yüklenmelidir.

---

## Bağımsızlık Kontrolü

Her modül diğerleri çalışmadan başlatılabilmelidir:

- Backend, frontendlere bağımlı değildir.
- Her frontend, backend çalışmasa da arayüzünü açabilmeli (API hataları varsa hata sayfası gösterir, crash etmez).

---

## Yaygın Sorunlar

| Sorun | Olası Neden | Çözüm |
|-------|------------|-------|
| `ORA-01017` | Yanlış DB_USERNAME/DB_PASSWORD | Ortam değişkenlerini kontrol et |
| `Cannot connect to Oracle` | DB_URL yanlış veya VPN bağlantısı yok | URL formatını ve VPN'i kontrol et |
| `Port 8080 already in use` | Başka bir uygulama portu kullanıyor | `server.port` değiştir ya da mevcut prosesi sonlandır |
| `npm install` hataları | Node sürümü uyumsuz | `node -v` ile 18+ olduğunu doğrula |
