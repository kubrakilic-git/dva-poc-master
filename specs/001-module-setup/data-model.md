# Data Model: Module Setup

**Date**: 2026-06-16 | **Plan**: [plan.md](plan.md)

Bu özellik uygulama iskeletleri oluşturur; henüz domain entity'si yoktur. Aşağıda modüllerin veri katmanı yapısı ve ileride eklenecek entity'ler için zorunlu standartlar belgelenmiştir.

---

## Paket Yapısı

```
com.thy.adp
├── common/          ← Paylaşılan DTO'lar, base entity'ler, yardımcı servisler
│   ├── model/       ← JPA entity base sınıfları ve paylaşılan DTO'lar
│   ├── repository/  ← Paylaşılan repository interface'leri
│   └── service/     ← Paylaşılan servis sınıfları
├── applicant/       ← Başvuru sahibi işlemleri
│   ├── controller/
│   ├── service/
│   └── repository/
└── management/      ← Yönetim işlemleri
    ├── controller/
    ├── service/
    └── repository/
```

---

## Base Entity Standardı

Tüm JPA entity'leri aşağıdaki `BaseEntity` abstract sınıfından türetilecektir. Bu sınıf constitution'daki ortak kolon standartlarını uygular.

```
BaseEntity (abstract, com.thy.adp.common.model)
├── id           : Long       — PK, sequence ile üretilir
├── tenantId     : Long       — Şirket ayrımı (gerektiğinde)
├── creDate      : Timestamp  — Oluşturulma tarihi, otomatik set edilir
├── modDate      : Timestamp  — Son güncelleme tarihi, otomatik set edilir
├── creBy        : Long       — Oluşturan kullanıcı ID
├── modBy        : Long       — Güncelleyen kullanıcı ID
└── recordStatus : Integer    — 1=aktif, 2=silinmiş (soft delete)
```

**Kolon adı kuralı**: Veritabanında UPPER_SNAKE_CASE (`CRE_DATE`, `MOD_DATE`, `RECORD_STATUS` vb.)

---

## Oracle Sequence Standardı

Her entity için ayrı bir Oracle sequence kullanılır:

```
SEQ_<TABLE_NAME>  (start with 1, increment by 1, nocache)
```

Örnek: `SEQ_APPLICANT`, `SEQ_APPLICATION`

---

## application.properties Yapılandırması

```properties
# Datasource
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# JPA / Hibernate
spring.jpa.database-platform=org.hibernate.dialect.Oracle12cDialect
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=false

# Context path
server.servlet.context-path=/dva-backend
server.port=8080
```

`spring.jpa.hibernate.ddl-auto=none` — DDL yönetimi uygulama tarafından yapılmaz; veritabanı şeması manuel ya da migration scriptiyle yönetilir.