<!--
Sync Impact Report:
- Version change: [CONSTITUTION_VERSION] (template) → 1.0.0
- Modified principles: None
- Added sections: None
- Removed sections: None
- Templates requiring updates:
  .specify/templates/plan-template.md: ✅ updated
  .specify/templates/spec-template.md: ✅ updated
  .specify/templates/tasks-template.md: ✅ updated
- Follow-up TODOs: None
-->

# Digital Case Tool Proof Of Concept - PoC (DVA) Constitution

## Core Principles

### I. Library-First
Every feature starts as a standalone library; Libraries must be self-contained, independently testable, documented; Clear purpose required - no organizational-only libraries

### II. CLI Interface
Every library exposes functionality via CLI; Text in/out protocol: stdin/args → stdout, errors → stderr; Support JSON + human-readable formats

### III. No Testing (PoC Scope)
Bu proje bir proof of concept çalışmasıdır. Herhangi bir test yazılmaz ve çalıştırılmaz. TDD, unit test, integration test zorunluluğu yoktur.

### IV. Observability, V. Versioning & Breaking Changes, VI. Simplicity
Text I/O ensures debuggability; Structured logging required; Or: MAJOR.MINOR.BUILD format; Or: Start simple, YAGNI principles

## Development Workflow
- Code review requirements: All changes require pull request review by at least one other developer.
- Testing gates: Bu PoC projesinde test zorunluluğu yoktur.
- Deployment approval process: Changes to production require approval from tech lead and product owner.

## Governance
This constitution supersedes all other practices. Amendments require documentation, approval, and a migration plan if needed.
All PRs/reviews must verify compliance with this constitution.
Complexity must be justified in the documentation.

## High‑Level Architecture Overview

```
/ (repo root)
├─ doc/                         ← Documentation (plans, meeting notes)
│
├─ dva-backend/                 ← Shared library (common DTOs, utils, JPA entities)
│   └─ src/main/java/com/thy/adp/common   (models, services, repositories)
│
├─ dva-backend/                 ← Applicant‑facing Spring Boot service
│   └─ src/main/java/com/thy/adp/applicant   (controllers, services, repos)
│
├─ dva-backend/                 ← Management‑facing Spring Boot service
│   └─ src/main/java/com/thy/adp/management   (controllers, services, repos)
│
├─ dva-applicant-frontend/      ← Vue 3, UI for the applicant portal
│   └─ src/            (components, composables, routing)
│
└─ dva-management-frontend/     ← Vue 2 UI for the management portal
    └─ src/            (components, composables, routing)
```

## Technology Stack and Constraints
- Database: Oracle 19c (v19.30)
- dva-backend modülü Java 11, Spring Boot 2.7.18, and Lombok kullanır.
- dva-applicant-frontend Vue 3 (^3.4.15), Vite, TailwindCSS kullanır.
- dva-management-frontend Vue 2 (2.6.14), element-ui, vuex kullanır.
- Modules: dva-applicant-frontend, dva-management-frontend, dva-backend

## Local Development Services
- Jitsi gibi PoC kapsamında ihtiyaç duyulan harici servisler, geliştirici Windows makinesindeki Docker üzerinde çalıştırılır.
- Veritabanı bu kapsam dışındadır (bkz. Database bölümü); sadece uygulama servisleri docker-compose.yml ile ayağa kaldırılır.

## Database 
- Lokal ortamda Oracle Docker kurulumuna gerek yoktur; şirket içerisinde kurulu veritabanına doğrudan bağlanılır.
- Kod tabloları (Lookup/reference) REF_ ile başlar.
- REF_ ile başlayanlar dışındaki kod tabloları REFERANS tablosu içerisindedir.
  - Kod tablosunu sorgulayan yerlerde NAME kolonuna göre veya sort index (SORT_INDEX) kolonuna göre sıralama yapılabilir. 
  - Ayrı bir tablo yapmak yerine TYPE kolonundan ayırt edilir.
- Tablo ve kolon adları ingilizce olmalı, büyük harfle ve alt çizgi ile ayrılmalıdır (ör. `APPLICANT_STATUS`).
- Sistem tarafından oluşturulan tablodaki verilerin cre_by kolonuna sistem kullancısına karşılık gelecek şekilde ID değeri '1' olarak atılır.
- cre_date, mod_date, cre_by, mod_by audit kolonlarıdır.
- mod_date optimistic lock için kullanılacak.
- record_status kolonları soft delete için kullanılır. 1=aktif/geçerli, 2=silinmiş
- Çok dillilik (multi-language): Adı _TR ve _EN ile biten kolonlar UI tarafında belirlenen dile bağlı olarak hangi değerin gösterileceğini belirtir. 
  - Örn. Case entitysi için caseName property değeri, Türkçe seçilmiş ise CASE tablosundaki CASE_NAME_TR kolonundan gelmelidir.
- Common Database Table Columns:
```sql
    "ID" NUMBER(38,0) NOT NULL ENABLE,
    "TENANT_ID" NUMBER(38,0), -- Şirket ayrımı olması gereken tablolarda
    "CRE_DATE" TIMESTAMP,
    "MOD_DATE" TIMESTAMP,
    "CRE_BY" NUMBER(38,0),
    "MOD_BY" NUMBER(38,0),
    "RECORD_STATUS" NUMBER(38,0)             
```

## Security
- *.properties, *.yml veya *.yaml gibi yapılandırma dosyalarının içerisine kesinlikle kullanıcı adı, şifre veya hassas bilgi yazılmamalıdır.


**Version**: 1.0.0 | **Ratified**: 2026-06-16 | **Last Amended**: 2026-06-16