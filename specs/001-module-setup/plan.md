# Implementation Plan: Module Setup

**Branch**: `001-module-setup` | **Date**: 2026-06-16 | **Spec**: [spec.md](spec.md)

**Input**: Feature specification from `specs/001-module-setup/spec.md`

## Summary

Üç modül iskelet olarak oluşturulacak: `dva-backend` (Spring Boot 2.7.18 / Java 11, Oracle JPA entegrasyonu), `dva-applicant-frontend` (Vue 3 + Vite + TailwindCSS), `dva-management-frontend` (Vue 2 + Vue CLI + element-ui + vuex). Her modül bağımsız başlatılabilir; backend ortam değişkenleriyle Oracle 19c'ye bağlanır.

## Technical Context

**Language/Version**: Java 11 (backend); JavaScript ES2020+ (frontends)

**Primary Dependencies**:
- Backend: Spring Boot 2.7.18, Spring Data JPA, Hibernate, Lombok, ojdbc8 (Maven Central), Spring Boot Actuator
- Applicant Frontend: Vue 3 (^3.4.15), Vite, Vue Router 4, TailwindCSS
- Management Frontend: Vue 2 (2.6.14), Vue CLI, Vue Router 3, Vuex 3, element-ui

**Storage**: Oracle 19c (v19.30) — bağlantı ortam değişkenleriyle (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`)

**Testing**: Yok — PoC kapsamı, constitution III. madde

**Target Platform**: Windows geliştirici makinesi (local dev)

**Project Type**: Web application — Spring Boot REST backend + 2 Vue SPA

**Performance Goals**: SC-001: 3 modül 5 dakika içinde lokalde ayağa kalkabilmeli

**Constraints**: PoC kapsamı; basitlik ön planda; YAGNI

**Scale/Scope**: Küçük geliştirme ekibi, PoC demonstrasyon ortamı

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| İlke | Durum | Notlar |
|------|-------|--------|
| I. Library-First | ✅ | Bu özellik uygulama iskeletleri oluşturuyor; paket yapısı (common/applicant/management) bağımsız geliştirilip test edilebilir katmanları modelliyor |
| II. CLI Interface | N/A | Backend ve frontend uygulamalardır; Library-First ilkesinin CLI gerekliliği kütüphaneler için geçerli |
| III. No Testing | ✅ | Hiçbir test yazılmıyor |
| IV. Observability | ✅ | Spring Boot Actuator (`/actuator/health`) dahil edilecek |
| V. Versioning | ✅ | pom.xml ve package.json'da 0.0.1 ile başlanıyor |
| VI. Simplicity | ✅ | Tek Spring Boot uygulaması; multi-module Maven reddedildi |
| DB Standards | ✅ | Tablo/kolon isimlendirme standardı entity'lere uygulanacak; audit kolonları eklenecek |

**Gate Result: PASS** — Phase 0'a geçilebilir.

## Project Structure

### Documentation (this feature)

```text
specs/001-module-setup/
├── plan.md              # Bu dosya
├── research.md          # Phase 0 çıktısı
├── data-model.md        # Phase 1 çıktısı
├── quickstart.md        # Phase 1 çıktısı
├── contracts/           # Phase 1 çıktısı
└── tasks.md             # Phase 2 çıktısı (/speckit-tasks komutu)
```

### Source Code (repository root)

```text
dva-backend/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/thy/adp/
    │   │   ├── DvaBackendApplication.java
    │   │   ├── common/
    │   │   │   ├── model/
    │   │   │   ├── repository/
    │   │   │   └── service/
    │   │   ├── applicant/
    │   │   │   ├── controller/
    │   │   │   ├── service/
    │   │   │   └── repository/
    │   │   └── management/
    │   │       ├── controller/
    │   │       ├── service/
    │   │       └── repository/
    │   └── resources/
    │       └── application.properties
    └── (test dizini oluşturulmaz — PoC)

dva-applicant-frontend/
├── package.json
├── vite.config.js
├── tailwind.config.js
├── index.html
└── src/
    ├── main.js
    ├── App.vue
    ├── router/
    │   └── index.js
    ├── components/
    └── views/

dva-management-frontend/
├── package.json
├── vue.config.js
└── src/
    ├── main.js
    ├── App.vue
    ├── router/
    │   └── index.js
    ├── store/
    │   └── index.js
    ├── components/
    └── views/
```

**Structure Decision**: Web application (Option 2 varyantı) — tek backend + iki frontend. Backend ve frontendler repo kökünde ayrı dizinler olarak yaşar; birbirinden bağımsız başlatılabilir.