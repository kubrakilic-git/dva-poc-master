# Research: Module Setup

**Date**: 2026-06-16 | **Plan**: [plan.md](plan.md)

## Karar 1 — Spring Boot Proje Başlatma Yöntemi

**Decision**: Spring Initializr (`start.spring.io`) çıktısı temel alınarak manuel `pom.xml` oluşturulur.

**Rationale**: Spring Initializr GUI yerine doğrudan `pom.xml` yazmak, sürüm sabitlemesini ve bağımlılık kümesini net kontrol altında tutar. Bu PoC için `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-actuator`, `lombok`, `ojdbc8` yeterli.

**Alternatives considered**: Maven wrapper (`mvnw`) ile Initializr zip — gereksiz wrapper scriptleri ekler; PoC'da fazlalık.

---

## Karar 2 — ojdbc8 Maven Central Koordinatı

**Decision**: `com.oracle.database.jdbc:ojdbc8:21.9.0.0` (Maven Central'da mevcut).

**Rationale**: Oracle, ojdbc sürücülerini Maven Central'a 2019'dan itibaren açtı. Oracle 19c veritabanıyla `ojdbc8` sürücüsü ileri/geri uyumludur; sürücü sürümünün DB sürümüyle birebir eşleşmesi zorunlu değil.

**Alternatives considered**: `ojdbc8:19.x` — doğrudan Oracle Maven repo gerektirir, kimlik doğrulaması ekler. Maven Central'daki 21.x tercih edildi.

---

## Karar 3 — Vue 3 Scaffold Yöntemi

**Decision**: `npm create vue@latest` (resmi `create-vue` scaffold aracı, Vite tabanlı).

**Rationale**: `vue-cli` Vue 3 için önerilmiyor; `create-vue` Vite + Vue Router + TailwindCSS seçeneklerini interaktif olarak sunar. Üretilen iskelet minimal ve bakımı kolaydır.

**Alternatives considered**: `vue-cli` ile Vue 3 — bakım modunda, Webpack tabanlı, yavaş. Reddedildi.

---

## Karar 4 — Vue 2 Scaffold Yöntemi

**Decision**: `npm install -g @vue/cli && vue create dva-management-frontend` (Vue CLI 5.x).

**Rationale**: Vue 2 için Vue CLI hâlâ standart araçtır. Vue CLI 5 Webpack 5 kullanır; element-ui ve vuex manuel olarak eklenir.

**Alternatives considered**: Vite + Vue 2 — `@vitejs/plugin-vue2` ile mümkün ama ekosistem desteği zayıf; element-ui Vite uyumu sorunlu. Vue CLI seçildi.

---

## Karar 5 — Backend Port ve Context Path

**Decision**: Backend `8080` portunda, context path `/dva-backend` ile çalışır.

**Rationale**: Spec Assumptions bölümünde `http://localhost:8080/dva-backend` olarak belirtilmiş; Spring Boot'ta `server.servlet.context-path=/dva-backend` ile ayarlanır.

**Alternatives considered**: Root context path (`/`) — frontend entegrasyonunda endpoint çakışması riski. `/dva-backend` prefix daha net.

---

## Karar 6 — CORS Yapılandırması

**Decision**: `@CrossOrigin` yerine global `WebMvcConfigurer` bean'i; development'ta `http://localhost:5173` ve `http://localhost:8081` origin'lerine izin verilir.

**Rationale**: Global config, controller başına tekrar gerektirmez; PoC kapsamında tüm HTTP metodlarına izin vermek yeterli.

---

## Karar 7 — Oracle Hibernate Dialect

**Decision**: `org.hibernate.dialect.Oracle12cDialect` (Spring Boot 2.7.x Hibernate 5 ile uyumlu).

**Rationale**: Oracle 19c, Oracle 12c+ özelliklerini destekler; `Oracle12cDialect` Hibernate 5'te önerilen dialect'tir. Hibernate 6 `OracleDialect`'i Spring Boot 2.7.x'te mevcut değil.