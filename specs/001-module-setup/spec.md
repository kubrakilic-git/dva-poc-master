# Feature Specification: Module Setup

**Feature Branch**: `001-module-setup`

**Created**: 2026-06-16

**Status**: Draft

**Input**: User description: "poc yapmaya başlayabilmek için öncelikle modülleri oluşturalım"

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Backend Modülü Ayağa Kaldırılabilir (Priority: P1)

Bir geliştirici, DVA PoC projesinin backend modülünü (`dva-backend`) lokalde başlatabilmeli ve şirket Oracle veritabanına başarıyla bağlanabilmelidir.

**Why this priority**: Backend modülü olmadan frontend'ler anlamlı bir şey yapamaz; diğer tüm PoC geliştirme çalışmaları buna bağımlıdır.

**Independent Test**: Geliştirici `dva-backend`'i başlatır, uygulama hata vermeden ayağa kalkar ve `/actuator/health` endpoint'i `UP` döner.

**Acceptance Scenarios**:

1. **Given** Java 11 ve Maven kurulu bir ortam, **When** `mvn spring-boot:run` çalıştırılır, **Then** uygulama 8080 portunda başarıyla başlar ve Oracle veritabanı bağlantısı kurulur.
2. **Given** Yanlış veritabanı konfigürasyonu, **When** uygulama başlatılır, **Then** anlamlı bir hata mesajıyla kapanır.

---

### User Story 2 - Applicant Frontend Çalıştırılabilir (Priority: P2)

Bir geliştirici, `dva-applicant-frontend` (Vue 3) uygulamasını lokalde development modunda başlatabilmelidir.

**Why this priority**: Başvuru yapan kullanıcılara yönelik arayüz; backend hazır olduktan sonra entegrasyon için ihtiyaç duyulacak ilk frontend.

**Independent Test**: Geliştirici `npm run dev` çalıştırır, tarayıcıda uygulama ana sayfası açılır.

**Acceptance Scenarios**:

1. **Given** Node.js ve npm kurulu bir ortam, **When** `npm install && npm run dev` çalıştırılır, **Then** uygulama local'de bir port üzerinde erişilebilir hale gelir ve tarayıcıda boş uygulama iskeleti görüntülenir.
2. **Given** Çalışır durumdaki frontend, **When** backend'e bir API isteği atılır, **Then** CORS hataları olmadan yanıt alınır.

---

### User Story 3 - Management Frontend Çalıştırılabilir (Priority: P3)

Bir geliştirici, `dva-management-frontend` (Vue 2) uygulamasını lokalde development modunda başlatabilmelidir.

**Why this priority**: Yönetim arayüzü; applicant frontend'den bağımsız olarak geliştirilebilir, daha sonraki sprint'lerde öncelik kazanır.

**Independent Test**: Geliştirici `npm run serve` çalıştırır, tarayıcıda uygulama ana sayfası açılır.

**Acceptance Scenarios**:

1. **Given** Node.js ve npm kurulu bir ortam, **When** `npm install && npm run serve` çalıştırılır, **Then** uygulama local'de bir port üzerinde erişilebilir hale gelir.

---

### Edge Cases

- Backend, Oracle JDBC driver bağımlılığı Maven repository'de bulunmazsa ne olur?
- Frontend, backend çalışmıyorken açılırsa API hataları kullanıcıya nasıl gösterilir?

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: `dva-backend` modülü Spring Boot 2.7.18 ile Java 11 kullanılarak oluşturulmalı; Lombok dahil edilmeli.
- **FR-002**: `dva-backend` Oracle 19c veritabanına Spring Data JPA aracılığı ile Hibernate kullanılarak erişilir; bağlantı bilgileri (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) ortam değişkenleri aracılığıyla sağlanmalı ve `application.properties` içinde `${DB_URL}` şeklinde referans edilmelidir.
- **FR-003**: `dva-backend` en az bir sağlık kontrol endpoint'i (`/actuator/health`) sunmalıdır.
- **FR-004**: `dva-backend` tek bir Spring Boot uygulamasıdır; `com.thy.adp.common`, `com.thy.adp.applicant` ve `com.thy.adp.management` aynı uygulama içinde ayrı Java paketleri olarak yapılandırılmalıdır. Maven multi-module kullanılmaz.
- **FR-005**: `dva-applicant-frontend` Vue 3 (^3.4.15), Vite, TailwindCSS kullanılarak oluşturulmalı; boş uygulama iskeleti ve routing altyapısı hazır olmalıdır.
- **FR-006**: `dva-management-frontend` Vue 2 (2.6.14), element-ui, vuex kullanılarak oluşturulmalı; boş uygulama iskeleti ve routing altyapısı hazır olmalıdır.
- **FR-007**: Her üç modül birbirinden bağımsız olarak başlatılabilmelidir.
- **FR-008**: `dva-backend` CORS yapılandırması frontend origin'lerine izin verecek şekilde ayarlanmalıdır.

### Key Entities

- **dva-backend**: Spring Boot uygulaması; applicant ve management servislerini barındırır; Oracle DB ile iletişim kurar.
- **dva-applicant-frontend**: Başvuru sahibi portalı; Vue 3 SPA.
- **dva-management-frontend**: Yönetim portalı; Vue 2 SPA.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Üç modülün tamamı, kurulum adımları tamamlandıktan sonra 5 dakika içinde lokalde çalışır hale getirilebilir.
- **SC-002**: Backend, Oracle veritabanına bağlantı kurduğunda sağlık kontrolü `UP` durumunu döner.
- **SC-003**: Her iki frontend uygulaması tarayıcıda hatasız açılır ve temel bir sayfa render eder.
- **SC-004**: Bir geliştirici, herhangi bir modülü diğerlerini başlatmadan bağımsız olarak çalıştırabilir.

## Clarifications

### Session 2026-06-16

- Q: `dva-backend` tek bir Spring Boot uygulaması mı, yoksa Maven multi-module proje mi? → A: Tek Spring Boot uygulaması; common/applicant/management ayrı paketler olarak aynı uygulama içinde.
- Q: Oracle JDBC driver (`ojdbc8`) nasıl temin edilecek? → A: Maven Central üzerinden.
- Q: Oracle veritabanı bağlantı bilgileri nasıl yönetilecek? → A: Ortam değişkenleri; `application.properties` içinde `${DB_URL}`, `${DB_USERNAME}`, `${DB_PASSWORD}` şeklinde referans verilir.

## Assumptions

- Geliştiricilerin makinesinde Java 11, Maven, Node.js ve npm kurulu olduğu varsayılmaktadır.
- Oracle 19c veritabanı bağlantı bilgileri (host, port, service name, kullanıcı adı, şifre) geliştiricilere ayrıca iletilmekte; `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` ortam değişkenleri olarak tanımlanması beklenmektedir.
- Oracle JDBC driver (`ojdbc8`) Maven Central'dan temin edilir; şirket iç repo veya manuel kurulum gerekmez.
- Frontend'lerin iletişim kuracağı backend API base URL'i development ortamında `http://localhost:8080/dva-backend` olacaktır.
- `dva-applicant-frontend` varsayılan port olarak 5173 (Vite), `dva-management-frontend` 8081 (Vue CLI) kullanır.
