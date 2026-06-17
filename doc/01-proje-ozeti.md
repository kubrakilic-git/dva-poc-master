# Dijital Vaka Aracı (DVA) — Proje Özeti

> Kaynak: `Dijital Vaka Aracı-Kapsam Dokumanı.pdf` (84 sayfa)
> Çıkarım tarihi: 2026-04-27

---

## 🎯 Proje Nedir?

Türk Hava Yolları İnsan Kaynakları Değerlendirme Merkezi'nin şu anda dış firmalardan satın aldığı (Casebot, ManagerReady, VireUp, HRPeak vb.) aday değerlendirme araçlarını, kendi bünyesinde geliştirilecek tek bir dijital platforma taşıma projesidir.

### Mevcut Sorunlar

- Birden fazla farklı uygulama → veri parçalı, takip zor
- Yıllık ~1.5M TL lisans maliyeti
- Vakalar dış firmaya emanet → gizlilik riski
- Özelleştirme yapılamıyor, fiyatlandırma esnek değil
- Aday verileri farklı yerlerde, raporlar standart değil
- Her vaka için ayrı çalışılıyor, admin paneli yok

---

## 🏗️ Üretilecek Sistem — İki Ana Modül

### 1. Dijital Vaka Aracı (DVA)

İK uzmanlarının aday yetkinliklerini ölçtüğü **simülasyon platformu**:

```
Süreç oluştur → Vaka tasarla → Adaya ata → Aday çözer → Değerlendir → Rapor
```

**Vaka Türleri:**

- Bekleyen İşler (in-basket)
- Rol Oyunu
- Yetkinlik Bazlı Mülakat
- Sunum Analiz
- Grup Çalışması
- Gerçekleri Bulma (chatbot ile bilgi toplama)
- Durumsal Yargı Testi
- Video Mülakat

**Vaka Yapı Taşları (Bileşenler / Araç Elemanları):**

Gelen Kutusu, Dökümanlar, Ajanda, Kişiler, Organizasyon Şeması, Chatbot, Test, Videolu Cevap, Canlı Görüşme

Chatbot: https://www.baeldung.com/java-langchain-mongodb benzeri şekilde yapılabilir. Değerlendirilmeli.

LangChain4J 0.31.0 sürümü Space Spring Boot 2 ile uyumlu son sürümdür.

[LangChain4J Documentation](https://github.com/langchain4j/langchain4j/blob/0.31.0/docs/docs/tutorials/spring-boot-integration.md)

### 2. Envanter Test Modülleri

**Kişilik Envanteri** + **Kültürel Uyum Envanteri** (gözlemcili 360° değerlendirme):

- 7 farklı ölçüm metodu (Likert, Forced-Choice, Weighted, Ranking, Ipsative, Point Allocation, Likert+Forced)
- Pozisyon/ülke/odak bazlı uyum skorları
- Manipülasyon ve tutarlılık tespiti
- Bireysel + bütünleşik (vaka ile birleşik) raporlar

---

## 👥 Kullanıcı Rolleri

| Rol | Yetki |
|-----|-------|
| **Aday** | Kendisine atanan vaka/envanteri çözer |
| **Admin / Moderatör** | Süreç & vaka tasarlar, yönetir |
| **User** | Süreç talep eder, durumunu takip eder |
| **Değerlendirici** | Sadece kendi atandığı adayı değerlendirir (KVKK) |
| **Gözlemci** | Kültürel uyum envanterinde 360° geri bildirim verir |

---

## 🔑 Kritik Özellikler

- ✅ Çoklu dil (TR/EN, modifiye edilebilir)
- ✅ Online + Onsite (yüz yüze) süreç desteği
- ✅ Toplu aday yükleme (Excel)
- ✅ THY SSO ile iç aday girişi
- ✅ YYS entegrasyonu (pozisyon, iş kodu, görev kodu otomatik)
- ✅ SAP organizasyon entegrasyonu
- ✅ SPACE güvenli sınav ihlal kuralları (kopya tespit)
- ✅ Canlı videolu görüşme + kayıt + transkripsiyon
- ✅ Çoklu rapor formatı (PDF/Word/Excel/PowerPoint)
- ✅ Dashboard'lar ve analitik
- ✅ Mail/SMS otomasyon (davet, hatırlatma, takvim)
- ✅ KVKK uyumu (yetkili olmayan kullanıcı aday verisi göremez)
- ✅ Tam aktivite log (mouse, tıklama, kopya/yapıştır)
- ✅ AI değerlendirme + insan revizyonu (öğrenme döngüsü)

---

## 📈 Beklenen Kazanımlar

| Alan | Kazanım |
|------|---------|
| **Maliyet** | Yıllık ~1.5M TL lisans iptali, dış firmaya bağımlılık biter |
| **Gizlilik** | Aday verisi & vaka içeriği şirket dışına çıkmaz |
| **Hız** | Manuel süreçler azalır, rapor hazırlama 1 haftadan saatlere iner |
| **Standart** | Tüm değerlendirmeler tek skala, tek rapor formatı |
| **Esneklik** | Yeni vaka türü/yetkinlik admin tarafından eklenebilir |
| **Veri** | Tüm değerlendirme verisi tek havuzda, analitik mümkün |
| **AI Hazırlık** | Yetkinlik analizinde AI Agent entegrasyonu için altyapı |

---

## 🎬 Tek Cümleyle

> THY, dış firmalara verdiği yıllık 1.5M+ TL'yi sıfırlayıp, kendi adaylarını kendi platformunda değerlendirmek istiyor. Sistem; süreç tasarımı, vaka kurgulama, aday simülasyonu, AI destekli değerlendirme ve standart rapor üretimini tek çatı altında toplayacak — hem dijital vaka senaryoları (DVA) hem de psikometrik envanterler (kişilik + kültürel uyum) için.

---

## 📚 Temel Kavramlar — Sözlük

### 1️⃣ Süreç (Process)

Bir **pozisyon için oluşturulan değerlendirme akışı**dır:

```
Süreç Oluştur → Yetkinlikler Belirle → Vakaları Seç → Adaylara Ata → Değerlendirme & Rapor
```

**Özellikleri:**

- İK uzmanları (Admin/Moderatör) tarafından oluşturulur
- Terfi, işe alım, gelişim, rotasyon gibi tiplerde olabilir
- Yurt içi/dışı, kabin/kokpit gibi türlerde olabilir
- Her süreçte ölçülecek **yetkinlikler** belirlenir
- Her süreçte **vakaların sıralaması** yapılır
- Adaylara toplu atanır ve mail gönderilir
- Online veya Onsite (yüz yüze) şeklinde yürütülebilir

---

### 2️⃣ Vaka / Senaryo (Case / Scenario)

Adayları değerlendirmek için kullanılan **iş simülasyonlarıdır**. Adaydan somut bir görev veya problem çözmesini ister.

| Vaka Türü | Tanım |
|-----------|-------|
| **Bekleyen İşler** (In-Basket) | Adaydan gelen mailler ve görevleri önem ve öncelik sırasına göre planlaması, delege etmesi istenir |
| **Rol Oyunu** | Aday, verilen role bürünüp rol oyuncuyla görüşme yaparak karar alır |
| **Yetkinlik Bazlı Mülakat** | Video ile adaydan geçmiş deneyimlerine dayanarak yetkinlik örnekleri anlatması istenir |
| **Sunum Analiz** | Adaydan sayısal/sözel veriler üzerinde analiz yapması ve sunum yapması istenir |
| **Grup Çalışması** | Adaylar ekip olarak problem çözerler ve birlikte karar alırlar |
| **Gerçekleri Bulma** | Adaydan kısıtlı bilgiyle karar alabilmek için değerlendiriciye sorular sorması ve bilgi toplaması istenir |
| **Durumsal Yargı Testi** | Çoktan seçmeli senaryo sorularında uygunluğu değerlendirmesi istenir |
| **Video Mülakat** | Adaydan hazırlanmamış şekilde video üzerinden sorulara cevap vermesi istenir |

**Vaka Bileşenleri (Yapı Taşları / Araç Elemanları):**

Bir vakanın içinde kullanılabilecek teknik sistem parçaları:

- **Gelen Kutusu** (Mail & Görevler listesi)
- **Dökümanlar** (Raporlar, Sunumlar, Dosyalar)
- **Ajanda** (Takvim ve Zaman Yönetimi)
- **Kişiler & Organizasyon Şeması** (İletişim kurulabilecek karakterler)
- **Chatbot** (Yapay Zeka destekli soru-cevap)
- **Test Modülleri** (Çoktan seçmeli sorular)
- **Videolu Cevap Alanı** (Aday video kaydı)
- **Canlı Görüşme** (Role oyuncu veya gözlemci ile etkileşim)

💡 **Not:** Bu bileşenler seçilerek **araçlar oluşturulur**. Örneğin "Bekleyen İşler Aracı" = Gelen Kutusu + Kişiler + Ajanda bileşenlerinin kombinasyonu.

---

### 3️⃣ Değerlendirme Aracı (Assessment Tool / Instrument)

Adayın performansını **ölçmeye yarayan teknik sistem / işlem yöntemidir**. Bir değerlendirme aracı, bir veya daha fazla **vaka bileşeni içerir**.

**Örnek:** 
- "**Bekleyen İşler Aracı**" → Gelen Kutusu + Kişiler + Ajanda bileşenlerini içerir
- "**Rol Oyunu Aracı**" → Role bürünme + Görüşme + Video kaydı bileşenlerini içerir

---

## 🏗️ Hiyerarşi: Vaka Türü → Bileşenler → Araç

```
VAKA TÜRÜ (kategori)
│
├─ Bekleyen İşler ———→ Yapılan: Gelen Kutusu + Kişiler + Ajanda → ARAÇ
│
├─ Rol Oyunu ———————→ Yapılan: Kişiler + Canlı Görüşme + Video Kayıt → ARAÇ
│
├─ Yetkinlik Bazlı Mülakat → Yapılan: Videolu Cevap Alanı + Test → ARAÇ
│
└─ Sunum Analiz ———→ Yapılan: Dökümanlar + Sunuş + Test → ARAÇ
```

📊 **Açıklama:**

| Katman | Ne İçerir | Örnek |
|--------|-----------|-------|
| **VAKA TÜRÜ** | Genel kategori | "Bekleyen İşler" |
| **VAKA BİLEŞENLERİ** | Teknik sistem parçaları | Gelen Kutusu, Ajanda, Kişiler |
| **ARAÇ** | Bileşenlerin vaka türü etrafında organize edilmesi | "Bekleyen İşler Aracı" = bu 3 bileşenin kombinasyonu |

**Somut Örnek:**

```
VAKA TÜRÜ: Bekleyen İşler
     ↓
BİLEŞENLER SEÇİMİ:
  ├─ Gelen Kutusu ✓ (emailler listesi)
  ├─ Kişiler ✓ (iletişim kurulacak karakterler)
  ├─ Ajanda ✓ (zaman sınırı)
  ├─ Dökümanlar ✗ (seçilmedi)
  └─ Chatbot ✗ (seçilmedi)
     ↓
ARAÇ → "Bekleyen İşler Aracı" (3 bileşenle oluşan sistem)
```

---

## ⚠️ Vaka vs Araç — Fark Nedir?

| Boyut | VAKA | ARAÇ |
|-------|------|------|
| **Tanım** | İçerik / Senaryo | Teknik sistem / Yönetim yöntemi |
| **Ne işe yarar** | Adayı test eder, görev veya problem sunar | Vakayı sunup cevapları toplar |
| **Örnek** | "Şirkete 20 yeni email geldi, bu emailleri öncelik sırasına göre işle" | Gelen Kutusu + Kişiler + Ajanda sistemi |
| **Kim oluşturur** | IK Müdürü (İçerik yazısı, senaryo kurgusu) | Sistemci/Geliştirici (Platform & arayüz) |
| **Kim kontrol eder** | Admin panelinden (metin düzenleme, senaryo güncelleme) | Sistem otomatik (zaman, cevap kaydı, puanlama) |

---

### 📌 Pratik Ayırım

**VAKA (İçerik):**
```
"Siz yeni atanan Operasyon Müdürüsünüz. Tatilden döndüğünüzde 20 acil email ve 15 görev bekliyorsunuz. 
Bunları 2 saatte çözmeniz gerekiyor. Hangi siparişle hangi işleri yaparsınız?"
```

**ARAÇ (Sistem):**
```
Gelen Kutusu
├─ Email listesi (araştırılabilir, filtrelenebilir)
├─ Her email açılabilir (dosya ekleri var mı?)
├─ Kişiler menüsü (kimi arayabileceğim?)
├─ Ajanda (zaman sınırı gösteriliyor)
└─ Cevap gönderme (email/görev atama seçenekleri)
```

**Sistem avantajı:** Aynı **Bekleyen İşler Aracı**'nı farklı **senaryo/içerikle** (vaka) kullanabilirsiniz:
- **Vaka 1** (Bekleyen İşler türü): "Operasyon Müdürü" → 20 email, 15 görev, 2 saat süre
- **Vaka 2** (Bekleyen İşler türü): "İnsan Kaynakları Müdürü" → 40 email, 5 görev, 3 saat süre
- **Vaka 3** (Bekleyen İşler türü): "Pazarlama Müdürü" → 10 email, 30 görev, 4 saat süre

Üç vaka da **aynı araç (Gelen Kutusu + Kişiler + Ajanda sistema)** üzerinden yürütülür, ama **içerik (senaryo) farklıdır**.

---

**Not:** Dokümanda "araç" ve "vaka" terimleri çoğu zaman **birbiri yerine kullanılabilir** (ör: "Bekleyen İşler Vakası" = "Bekleyen İşler Aracı"), ancak teknik olarak **vaka = içerik**, **araç = sistem**'dir.

---

## 🔗 Aralarındaki İlişki

```
SÜREÇ (Process)
│
├─ Yetkinlikler tanımlanır
│  ├─ Liderlik
│  ├─ Karar Verme
│  └─ İletişim
│
└─ Vakalar seçilir ve sıralanır
   │
   ├─ Vaka 1: Rol Oyunu (Aracı)
   │  ├─ Gelen Kutusu
   │  ├─ Kişiler
   │  └─ Karar Alma
   │
   ├─ Vaka 2: Sunum Analiz (Aracı)
   │  ├─ Dökümanlar
   │  └─ Analiz & Sunum
   │
   └─ Vaka 3: Yetkinlik Bazlı Mülakat (Aracı)
      └─ Video Cevap
```

---

## 💡 Pratik Örnek

### Senaryo: Müdür Pozisyonu için Terfi Süreci

1. **SÜREÇ OLUŞTURMA** (Admin/Moderatör)
    - Süreç adı: "Müdür Terfi - 2026"
    - Pozisyon: "Operasyon Müdürü"
    - Süreç tipi: Terfi
    - Süreç türü: Yurt içi

2. **YETKİNLİKLER BELİRLEME**
    - Liderlik (Odak Yetkinlik)
    - Karar Verme (Odak Yetkinlik)
    - İletişim (Temel Yetkinlik)

3. **VAKALARI SEÇ ve SIRALA**
    - Vaka 1: **Bekleyen İşler** (Liderlik + Karar Verme ölçülecek)
        - 45 dakika süre
        - Gelen Kutusu + Kişiler + Ajanda

    - Vaka 2: **Rol Oyunu** (Liderlik + İletişim ölçülecek)
        - 30 dakika süre
        - Role bürünme + Görüşme

    - Vaka 3: **Yetkinlik Bazlı Mülakat** (Tüm yetkinlikler ölçülecek)
        - 20 dakika süre
        - Video cevap

   **Toplam değerlendirme süresi: 95 dakika**

4. **ADAYLA ATAMA**
    - 5 müdür pozisyonu adayına bu süreç atanır
    - Her adaya email gönderilir (davet + başlama linki)

5. **ADAY SÜRECİ TAMAMLAR**
    - Aday 1: Bekleyen İşleri çözer (45 dk)
    - Aday 2: Rol Oyununu tamamlar (30 dk)
    - Aday 3: Video mülakatta cevaplar (20 dk)

6. **DEĞERLENDİRİCİ DEĞERLENDİRME YAPAR**
    - Her vakada adayın performansını puanlar
    - Yetkinlik bazında not verir
    - Sistem otomatik rapor hazırlar

7. **RAPOR VE ANALİTİK**
    - Sistem standart rapor üretir (PDF/Word/Excel)
    - Dashboard'da 5 adayın karşılaştırması görülür
    - Yetkinlik profilleri görselleştirilir

---

## 🎯 Neden Ayrı Terimler Var?

| Terim | Kapsamı | Kim Kullanır |
|-------|---------|------------|
| **Süreç** | Tüm yönetim akışı (yetkinlik + aday + vaka + değerlendirme) | Admin/IK Müdürü |
| **Vaka** | Somut senaryo (makale, email, video sorusu vb.) | Aday |
| **Araç** | Vakayı sunan & cevapları toplayan teknik sistem | Sistem/Geliştirici |

---

## ✅ Ringsum Bakış

Özet olarak bu üç kavrım şu şekilde çalışır:

1. **Admin** bir **Süreç** oluşturur (ör: "Müdür Terfi 2026")
2. **Admin** sürece **Vakaları** seçer (ör: Rol Oyunu, Bekleyen İşler)
3. **Sistem** bu vakaların cevaplarını **Araçlar** üzerinden toplar
4. **Aday** vakayı çözer ve cevaplar kaydedilir
5. **Değerlendirici** cevaplara bakarak rapor yazar
6. **Sistem** raporları standartlaştırarak sunar

Proje bu üç kavramı **tek bir dijital platform**'da birleştirerek dış firmalarla olan bağımlılığı ortadan kaldırıyor.

---

## 🛠️ Yönetim Paneli (Admin/Moderatör) Geliştirme Planı

### 1. Süreç (Process) Yönetimi

**Varlıklar (Entities):**

| Varlık | Tablo | Açıklama |
|--------|-------|----------|
| `AdpProcess` | `ADP_PROCESSES` | Değerlendirme süreci (pozisyon, tip, tür, süre) |
| `AdpProcessCapability` | `ADP_PROCESS_CAPABILITIES` | Sürece bağlı yetkinlikler (many-to-many) |
| `AdpProcessCase` | `ADP_PROCESS_CASES` | Sürece atanmış vakalar (sıralama, süre, araç) |

**API Endpointleri (`yonetim-backend`):**
```
GET    /api/v1/processes                 ← Süreç listesi
POST   /api/v1/processes                 ← Yeni süreç oluştur
GET    /api/v1/processes/{id}            ← Süreç detayı
PUT    /api/v1/processes/{id}            ← Süreç güncelle
DELETE /api/v1/processes/{id}            ← Süreç sil (soft delete)

GET    /api/v1/processes/{id}/capabilities ← Sürecin yetkinlikleri
POST   /api/v1/processes/{id}/capabilities   ← Yetkinlik ekle
DELETE /api/v1/processes/{id}/capabilities/{capId} ← Yetkinlik çıkar

GET    /api/v1/processes/{id}/cases        ← Sürecin vakaları
POST   /api/v1/processes/{id}/cases          ← Vaka ekle
PUT    /api/v1/processes/{id}/cases/{caseId} ← Sıralama/süre güncelle
DELETE /api/v1/processes/{id}/cases/{caseId} ← Vaka çıkar
```

### 2. Yetkinlik (Capability/Skill) Tanımları

**Varlıklar:**

| Varlık | Tablo | Açıklama |
|--------|-------|----------|
| `AdpCapability` | `ADP_CAPABILITIES` | Yetkinlik tanımı (ad, açıklama, tip) |
| `AdpCapabilityCategory` | `ADP_CAPABILITY_CATEGORIES` | Yetkinlik kategori (Odak/Temel) |

**Yetkinlik Tipleri:**
- **Odak Yetkinlik** (Primary): Liderlik, Karar Verme, Stratejik Düşünme
- **Temel Yetkinlik** (Secondary): İletişim, Takım Çalışması, Problem Çözme

### 3. Vaka Türleri & Bileşenler (Case Types & Components)

**Varlıklar:**

| Varlık | Tablo | Açıklama |
|--------|-------|----------|
| `AdpCaseType` | `ADP_CASE_TYPES` | Vaka türü (Bekleyen İşler, Rol Oyunu, vb.) |
| `AdpCaseComponent` | `ADP_CASE_COMPONENTS` | Bileşen (Gelen Kutusu, Ajanda, Chatbot, vb.) |
| `AdpAssessmentTool` | `ADP_ASSESSMENT_TOOLS` | Bileşenlerin vaka türüne göre kombinasyonu |

**Vaka Türleri (8 tane):**
1. Bekleyen İşler (In-Basket)
2. Rol Oyunu (Role Play)
3. Yetkinlik Bazlı Mülakat
4. Sunum Analiz
5. Grup Çalışması
6. Gerçekleri Bulma (Chatbot)
7. Durumsal Yargı Testi
8. Video Mülakat

**Bileşenler (8 tane):**
- Gelen Kutusu, Dökümanlar, Ajanda, Kişiler, Organizasyon Şeması, Chatbot, Test, Videolu Cevap, Canlı Görüşme

### 4. Süreç - Vaka - Araç İlişkileri

```
ADP_PROCESSES (1)
│
├─ ADP_PROCESS_CAPABILITIES (N) → ADP_CAPABILITIES
│
└─ ADP_PROCESS_CASES (N)
   │
   ├─ ADP_CASE_TYPES (1)
   │  ├─ ADP_CASE_COMPONENTS (N) ← Araç bileşenleri
   │
   └─ ADP_ASSESSMENT_TOOLS (1) ← Hazır araç şablonu
```

### 5. Yönetim Frontend (yonetim-frontend) Geliştirme Yaklaşımları

**Teknoloji Stack:**
- Vue 2 Options API
- Element UI
- Vuex (state yönetimi)
- Vue Router

**Sayfa Yapısı:**
```
src/pages/dva/
├─ ProcessManagement.vue      ← Süreç listesi/orghat
├─ ProcessDetail.vue          ← Süreç detay, yetkinlik/vaka yönetimi
├─ CaseTypes.vue             ← Vaka türleri yönetimi
├─ AssessmentTools.vue        ← Araç şablonları
└─ Capabilities.vue         ← Yetkinlik tanımları
```

---

## 📋 Varsayımlar (Teknik Altyapı & Hizmetler)

Aşağıdaki teknik altyapı, entegrasyonlar ve hizmetlerin **Türk Hava Yolları tarafından sağlanması ve işletilmesi** varsayılmıştır:

### 🔐 Kimlik Doğrulama & Entegrasyonlar

- **THY SSO (Single Sign-On) Entegrasyonu:** Aday ve iç kullanıcıların kurumsal kimlik doğrulaması için gerekli SSO sunucusu, API ve lisans hizmetlerinin sağlanması varsayılmıştır.
- **YYS (Yönetim Yetkinlik Sistemi) Entegrasyonu:** Pozisyon, iş kodu, görev kodu, organizasyon hiyerarşisi verilerinin otomatik çekilmesi için gerekli API ve sunucunun sağlanması varsayılmıştır.
- **SAP Organizasyon Entegrasyonu:** SAP sisteminden GMY, Başkanlık, Müdürlük, Şeflik verilerinin çekilmesi için API ve lisansın sağlanması varsayılmıştır.

### 📹 Canlı Görüşme & Medya Hizmetleri

- **Canlı Video Görüşme Altyapısı:** Rol Oyunu ve Grup Çalışması modüllerinde aday-gözlemci/rol oyuncu arası ve aynı gruptaki adaylar arasındaki canlı video/ses iletişimi için gerekli sunucu, bant genişliği ve CDN (içerik dağıtım ağı) sağlanması varsayılmıştır.
- **Video Kayıt Hizmeti:** Tüm canlı görüşmelerin server-side kaydedilmesi için gerekli depolama sunucusu ve altyapısının sağlanması varsayılmıştır.
- **Otomatik Transkripsiyon Servisi:** Video/ses kayıtlarından metin çıkarımı için gerekli AI transkripsiyon servisi (Türkçe/İngilizce) ve ilgili API lisanslarının sağlanması varsayılmıştır.
- **Dosya Depolama Sistemi:** Adayların yüklediği dökümanlar, sunum dosyaları ve video kayıtları için merkezi depolama sunucusunun sağlanması varsayılmıştır.

### 💬 Yapay Zeka Hizmetleri

- **Chatbot Hizmeti:** "Gerçekleri Bulma" modülünde adaylar tarafından sorulacak soruları anlayan ve yanıtlayan chatbot için gerekli NLP (Natural Language Processing) servisi ve AI entelligence
- **Yetkinlik Analiz Sistemi:** Adayların video/metin cevaplarından yetkinlikleri otomatik olarak analiz etmek için AI/ML modelleri ve ilgili computing kaynakları

### 📊 Veri & Analitik Altyapısı

- **Veritabanı Sunucusu:** Proje genelinde tüm verilerin depolanacağı RDBMS sunucusu (Oracle/PostgreSQL vb.), backup ve disaster recovery altyapısı
- **Analitik & Dashboard Platformu:** Raporlama, dashboard görselleştirmesi ve veri analitik sorgulamaları için gerekli BI/analitik platform ve servisi
- **Dosya Raporlama Servisi:** PDF, Word, Excel, PowerPoint formatında raporlar oluşturmak için gerekli document generation servisi

### 📧 İletişim & Otomasyon

- **E-Posta Hizmeti:** Adaylara davet, hatırlatma, sonuç bildirimi göndermek için SMTP sunucusu ve kurumsal e-posta servisi
- **SMS Hizmeti:** SMS hatırlatmaları ve bildirimler için kurumsal SMS Gateway ve ilgili kredi

### 🔒 Güvenlik & Uyum

- **SPACE Güvenli Sınav Entegrasyonu:** Kopya tespit, mouse tracking, ekran kaydı kontrolü gibi proctoring kuralları için SPACE sisteminin API ve entegrasyonu
- **SSL/TLS Sertifikası:** Platformun HTTPS üzerinden güvenli çalışması için gerekli kurumsal sertifikalar
- **KVKK & Veri Güvenliği Altyapısı:** Kişi başı veri gizliliği, audit logging, role-based access control için gerekli güvenlik altyapısı

### 🖥️ İşletim & Bakım

- **Hosting & Sunucu Kaynakları:** Platformun çalışacağı production sunucu(ları), network altyapısı, load balancing ve auto-scaling hizmeti
- **Sistem Yönetimi & Monitoring:** Server monitoring, log management, performance tuning ve incident response hizmetleri
- **Veritabanı Yönetimi:** DBA hizmeti, query optimization, backup/restore ve recovery planlanması
- **Network & Güvenlik Operasyonları:** Firewall yönetimi, DDoS protection, penetration testing gibi güvenlik hizmetleri

### 📱 İstemci & Tarayıcı Desteği

Platformun aşağıdaki cihazlarda ve tarayıcılarda sorunsuz çalışması için uygun ağ altyapısı ve istemci konfigürasyonu:
- Desktop (Windows, macOS, Linux)
- Tablet (iOS, Android)
- Mobil cihazlar (gerektiğinde)

---

**📌 Not:** Yukarıda belirtilen tüm teknik altyapı, entegrasyonlar, lisanslar ve hizmetlerin kurumun sorumluluk alanında olduğu ve proje süresince kesintisiz bir şekilde işletilmesi varsayılmıştır. Söz konusu altyapı ve hizmetlerdeki aksaklıklar nedeniyle ortaya çıkacak gecikmeler ve sorunlar kurumun sorumluluğundadır.
