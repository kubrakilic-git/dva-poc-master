# Tasks: Module Setup

**Input**: Design documents from `specs/001-module-setup/`

**Prerequisites**: plan.md ✅ | spec.md ✅ | research.md ✅ | data-model.md ✅ | contracts/ ✅

**Tests**: PoC kapsamında test yazılmaz (Constitution III. madde).

**Organization**: Görevler user story'ye göre gruplandırılmıştır; her hikaye bağımsız olarak tamamlanabilir ve doğrulanabilir.

## Format: `[ID] [P?] [Story] Açıklama`

- **[P]**: Paralel çalıştırılabilir (farklı dosyalar, bağımlılık yok)
- **[Story]**: Hangi user story'ye ait (US1, US2, US3)

---

## Phase 1: Setup (Modül Dizin Yapıları)

**Purpose**: Üç modülün dizin iskeletlerini ve temel yapılandırma dosyalarını oluştur.

- [x] T001 Repo kökünde `dva-backend/src/main/java/com/thy/adp/common/model/`, `common/repository/`, `common/service/`, `applicant/controller/`, `applicant/service/`, `applicant/repository/`, `management/controller/`, `management/service/`, `management/repository/` ve `src/main/resources/` dizinlerini oluştur
- [x] T002 [P] Repo kökünde `dva-applicant-frontend/src/components/`, `dva-applicant-frontend/src/views/`, `dva-applicant-frontend/src/router/` dizinlerini oluştur
- [x] T003 [P] Repo kökünde `dva-management-frontend/src/components/`, `dva-management-frontend/src/views/`, `dva-management-frontend/src/router/`, `dva-management-frontend/src/store/` dizinlerini oluştur

---

## Phase 2: Foundational (Paylaşılan Temel Yapılandırma)

**Purpose**: Tüm modüller için geçerli olan `.gitignore` ve ortam değişkeni şablonları.

**⚠️ CRITICAL**: User story çalışmaları bu aşama tamamlanmadan başlamamalı.

- [x] T004 `dva-backend/.gitignore` dosyasını oluştur — `target/`, `*.class`, `.env`, `application-local.properties` dahil et
- [x] T005 [P] `dva-applicant-frontend/.gitignore` dosyasını oluştur — `node_modules/`, `dist/`, `.env` dahil et
- [x] T006 [P] `dva-management-frontend/.gitignore` dosyasını oluştur — `node_modules/`, `dist/`, `.env` dahil et
- [x] T007 Repo kökünde `.env.example` dosyasını oluştur; `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` değişkenlerini örnek değerlerle belgelir

**Checkpoint**: Temel yapı hazır — user story uygulamaları paralel başlayabilir.

---

## Phase 3: User Story 1 — Backend Modülü Ayağa Kaldırılabilir (Priority: P1) 🎯 MVP

**Goal**: `dva-backend` Spring Boot uygulaması Oracle'a bağlanarak 8080 portunda çalışır; `/actuator/health` `UP` döner.

**Independent Test**: `mvn spring-boot:run` → `curl http://localhost:8080/dva-backend/actuator/health` → `{"status":"UP"}`

### Implementation

- [x] T008 [US1] `dva-backend/pom.xml` dosyasını oluştur — `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-actuator`, `lombok`, `com.oracle.database.jdbc:ojdbc8:21.9.0.0` bağımlılıklarını ekle; Java 11, Spring Boot 2.7.18
- [x] T009 [US1] `dva-backend/src/main/resources/application.properties` dosyasını oluştur — `${DB_URL}`, `${DB_USERNAME}`, `${DB_PASSWORD}` env değişkeni referansları, `Oracle12cDialect`, `ddl-auto=none`, `server.port=8080`, `server.servlet.context-path=/dva-backend`
- [x] T010 [US1] `dva-backend/src/main/java/com/thy/adp/DvaBackendApplication.java` dosyasını oluştur — `@SpringBootApplication` ana sınıf
- [x] T011 [US1] `dva-backend/src/main/java/com/thy/adp/common/model/BaseEntity.java` dosyasını oluştur — `@MappedSuperclass`; `id`, `tenantId`, `creDate`, `modDate`, `creBy`, `modBy`, `recordStatus` alanları; kolon adları UPPER_SNAKE_CASE
- [x] T012 [US1] `dva-backend/src/main/java/com/thy/adp/config/CorsConfig.java` dosyasını oluştur — `WebMvcConfigurer` bean; `http://localhost:5173` ve `http://localhost:8081` origin'lerine izin ver
- [ ] T013 [US1] Backend'i `mvn spring-boot:run` ile başlat ve `curl http://localhost:8080/dva-backend/actuator/health` çıktısını doğrula; konsol logunda `HikariPool ... Start completed` satırını kontrol et

**Checkpoint**: Backend çalışıyor — `actuator/health` `UP` dönüyor. US1 tamamlandı.

---

## Phase 4: User Story 2 — Applicant Frontend Çalıştırılabilir (Priority: P2)

**Goal**: `dva-applicant-frontend` (Vue 3 + Vite + TailwindCSS) lokalde 5173 portunda açılır; boş uygulama iskeleti tarayıcıda görüntülenir.

**Independent Test**: `npm run dev` → tarayıcıda `http://localhost:5173` → sayfa hatasız render edilir.

### Implementation

- [x] T014 [US2] `dva-applicant-frontend/package.json` dosyasını oluştur — `vue@^3.4.15`, `vue-router@^4`, `axios`, devDependencies: `vite`, `@vitejs/plugin-vue`, `tailwindcss`, `autoprefixer`, `postcss`
- [x] T015 [US2] `dva-applicant-frontend/vite.config.js` dosyasını oluştur — `@vitejs/plugin-vue` plugin'ini ekle; `server.port: 5173` ve `server.proxy` ile `/dva-backend` isteklerini `http://localhost:8080`'e yönlendir
- [x] T016 [US2] `dva-applicant-frontend/tailwind.config.js` ve `dva-applicant-frontend/postcss.config.js` dosyalarını oluştur — içerik `src/**/*.{vue,js}` olarak ayarla
- [x] T017 [US2] `dva-applicant-frontend/index.html` ve `dva-applicant-frontend/src/main.js` dosyalarını oluştur — Vue uygulamasını `#app`'e mount et; Vue Router'ı yükle; TailwindCSS'i import et
- [x] T018 [US2] `dva-applicant-frontend/src/router/index.js` dosyasını oluştur — Vue Router 4; tek `HomeView` rotası (`/`)
- [x] T019 [US2] `dva-applicant-frontend/src/views/HomeView.vue` ve `dva-applicant-frontend/src/App.vue` dosyalarını oluştur — `<router-view>` içeren minimal iskelet
- [ ] T020 [US2] `npm install && npm run dev` çalıştır; `http://localhost:5173` tarayıcıda hatasız açıldığını doğrula; browser console'da hata olmadığını kontrol et

**Checkpoint**: Applicant frontend çalışıyor. US2 tamamlandı.

---

## Phase 5: User Story 3 — Management Frontend Çalıştırılabilir (Priority: P3)

**Goal**: `dva-management-frontend` (Vue 2 + Vue CLI + element-ui + vuex) lokalde 8081 portunda açılır; boş uygulama iskeleti tarayıcıda görüntülenir.

**Independent Test**: `npm run serve` → tarayıcıda `http://localhost:8081` → sayfa hatasız render edilir.

### Implementation

- [x] T021 [US3] `dva-management-frontend/package.json` dosyasını oluştur — `vue@2.6.14`, `vue-router@^3`, `vuex@^3`, `element-ui@^2`, `axios`, devDependencies: `@vue/cli-service@^5`, `vue-template-compiler@2.6.14`
- [x] T022 [US3] `dva-management-frontend/vue.config.js` dosyasını oluştur — `devServer.port: 8081`; `/dva-backend` proxy'si `http://localhost:8080`'e yönlendirilir
- [x] T023 [US3] `dva-management-frontend/src/router/index.js` dosyasını oluştur — Vue Router 3; tek `Home` rotası (`/`)
- [x] T024 [US3] `dva-management-frontend/src/store/index.js` dosyasını oluştur — Vuex 3; boş state/mutations/actions/getters
- [x] T025 [US3] `dva-management-frontend/src/main.js` dosyasını oluştur — Vue 2 oluştur; element-ui yükle (`Vue.use(ElementUI)`); router ve store ekle; `#app`'e mount et
- [x] T026 [US3] `dva-management-frontend/src/views/Home.vue` ve `dva-management-frontend/src/App.vue` dosyalarını oluştur — `<router-view>` içeren minimal iskelet; element-ui `<el-container>` kullan
- [ ] T027 [US3] `npm install && npm run serve` çalıştır; `http://localhost:8081` tarayıcıda hatasız açıldığını doğrula; element-ui bileşeninin render edildiğini kontrol et

**Checkpoint**: Management frontend çalışıyor. US3 tamamlandı.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Modüller arası entegrasyon doğrulaması ve dökümentasyon.

- [ ] T028 [P] `quickstart.md` adımlarını çalıştırarak üç modülün bağımsız başlatılabildiğini doğrula; `SC-001`–`SC-004` başarı kriterlerini kontrol et
- [ ] T029 Backend çalışırken frontend'lerden `/dva-backend/actuator/health` isteği at; CORS hatası olmadığını doğrula (browser DevTools Network sekmesi)
- [x] T030 [P] Repo kökünde `README.md` oluştur — modül dizinleri, başlatma komutları ve ortam değişkeni gereksinimleri özetlenir

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: Bağımlılık yok — hemen başlanabilir
- **Foundational (Phase 2)**: Phase 1 bitmeli — tüm user story'leri bloklar
- **US1 (Phase 3)**: Phase 2 bitmeli — US2/US3 ile paralel çalışabilir
- **US2 (Phase 4)**: Phase 2 bitmeli — US1/US3 ile paralel çalışabilir
- **US3 (Phase 5)**: Phase 2 bitmeli — US1/US2 ile paralel çalışabilir
- **Polish (Phase 6)**: Tüm istenen story'ler tamamlanmalı

### User Story Dependencies

- **US1 (P1)**: Phase 2 sonrası başlayabilir — diğer story'lere bağımlı değil
- **US2 (P2)**: Phase 2 sonrası başlayabilir — US1 ile paralel çalışabilir
- **US3 (P3)**: Phase 2 sonrası başlayabilir — US1/US2 ile paralel çalışabilir

### Within Each User Story

- Yapılandırma dosyaları (pom.xml/package.json) önce oluşturulur
- Ardından uygulama ana sınıfı / router / store
- Doğrulama adımı (T013, T020, T027) her story'nin son adımıdır

### Parallel Opportunities

- T002, T003 paralel çalıştırılabilir (Phase 1)
- T005, T006 paralel çalıştırılabilir (Phase 2)
- Phase 2 bittikten sonra US1, US2, US3 farklı kişiler tarafından paralel yürütülebilir
- T028, T030 paralel çalıştırılabilir (Phase 6)

---

## Parallel Example: Phase 2 Tamamlandıktan Sonra

```
Geliştirici A → Phase 3 (US1): T008 → T009 → T010 → T011 → T012 → T013
Geliştirici B → Phase 4 (US2): T014 → T015 → T016 → T017 → T018 → T019 → T020
Geliştirici C → Phase 5 (US3): T021 → T022 → T023 → T024 → T025 → T026 → T027
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Phase 1: Setup tamamla
2. Phase 2: Foundational tamamla
3. Phase 3: US1 (Backend) tamamla
4. **STOP & VALIDATE**: `curl http://localhost:8080/dva-backend/actuator/health` → `UP`
5. Backend çalışıyor — diğer story'lere geçilebilir

### Incremental Delivery

1. Setup + Foundational → Temel hazır
2. US1 tamamla → Backend çalışıyor (MVP)
3. US2 tamamla → Applicant frontend çalışıyor
4. US3 tamamla → Management frontend çalışıyor
5. Polish → CORS entegrasyonu doğrulandı

### Parallel Team Strategy

Birden fazla geliştirici varsa:
1. Ekip birlikte Phase 1 + Phase 2'yi tamamlar
2. Phase 2 biter:
   - Geliştirici A → US1 (Backend)
   - Geliştirici B → US2 (Applicant Frontend)
   - Geliştirici C → US3 (Management Frontend)

---

## Notes

- [P] görevler farklı dosyalar içerir; bağımlılık yoktur
- [Story] etiketi görevin hangi user story'ye ait olduğunu gösterir
- PoC kapsamında test dosyası oluşturulmaz
- Her checkpoint'te quickstart.md ile bağımsız doğrulama yapılabilir
