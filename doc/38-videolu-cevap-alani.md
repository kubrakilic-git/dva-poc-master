# Dijital Vaka Aracı — Videolu Cevap Alanı Bileşeni Geliştirme Planı

> **Durum:** Planlama Aşaması
> **Tarih:** 2026-06-11
> **Odak:** Asenkron Video Kaydı, Gemini Destekli Transcript ve Değerlendirme

---

## Proje Dokümanları
- [01. Proje Özeti](01-proje-ozeti.md) — Proje kapsamı, hedefler ve genel mimari
- [30. Vaka Bileşenleri](30-vaka-bilesenleri.md) — Tüm vaka bileşenlerinin genel bakışı ve plan dosyaları

## 1. Genel Bakış
Videolu Cevap Alanı, adayın kendisine sunulan vaka sorularına veya mülakat sorularına web kamerası aracılığıyla görüntülü yanıt vermesini sağlayan bileşendir. Bu bileşen, sadece video kaydı yapmakla kalmaz, aynı zamanda Google Gemini entegrasyonu ile videoyu metne (transcript) dönüştürür ve opsiyonel olarak içerik analizi yapar.

---

## 2. Teknik Mimari

### 2.1. Teknoloji Yığını
- **Frontend (Vue 3 - Aday):** Video.js + `videojs-record` eklentisi (Kayıt arayüzü ve MediaRecorder API yönetimi için).
- **Backend (Spring Boot 2.7.18):** Java 11, JAVE2 (FFmpeg wrapper) ve Google Gemini Java SDK.
- **AI / LLM:** Google Gemini 1.5 Flash (Multimodal yetenekleri ile ses/video işleme).
- **Depolama:** S3 uyumlu depolama (MinIO veya AWS S3) – *Videolar DB'de tutulmaz.*

### 2.2. İş Akışı (Workflow)
1. **Hazırlık:** Aday kamera ve mikrofon izinlerini onaylar.
2. **Kayıt:** Aday "Kaydı Başlat" butonuna basar; tarayıcı üzerinde kayıt başlar.
3. **Yükleme:** Kayıt bitince video `Blob` olarak `aday-backend` servisine POST edilir.
4. **İşleme (Async):**
    - Backend videoyu depolama birimine kaydeder.
    - Spring `@Async` servisi tetiklenerek video Gemini API'ye gönderilir.
5. **Transcript:** Gemini videoyu analiz eder, konuşmaları metne döker ve sonucu veritabanına (`ortak` modülü) yazar.

---

## 3. Veri Modeli (ortak modülü)

```java
@Entity
@Table(name = "case_video_responses")
public class CaseVideoResponse {
    @Id
    private UUID id;
    private Long applicantId;
    private Long questionId;
    
    private String videoUrl;      // S3/MinIO üzerindeki dosya yolu
    private String storageKey;    // Dosya silme/erişim için anahtar
    
    @Column(columnDefinition = "TEXT")
    private String transcript;    // Gemini tarafından oluşturulan metin
    
    @Enumerated(EnumType.STRING)
    private ProcessingStatus status; // PENDING, PROCESSING, COMPLETED, FAILED
    
    private LocalDateTime createdAt;
}
```

---

## 4. API Tasarımı

### 4.1. Aday Backend (aday-backend)
- `POST /api/v1/assessment/video/upload`: 
    - **Açıklama:** Adayın kaydettiği videoyu multipart-file olarak alır.
    - **Süreç:** Dosyayı S3'e yükler, DB kaydını "PENDING" olarak oluşturur ve asenkron transcript sürecini tetikler.
- `GET /api/v1/assessment/video/status/{id}`: 
    - **Açıklama:** Transcript işleminin tamamlanıp tamamlanmadığını kontrol eder.

### 4.2. Yönetim Backend (yonetim-backend)
- `GET /api/v1/management/responses/{applicantId}`: 
    - **Açıklama:** İlgili adayın tüm video cevaplarını, video URL'lerini ve çıkarılan transcript metinlerini döner.

---

## 5. Gemini Entegrasyonu Detayları

Mevcut projede bulunan Google Gemini entegrasyonu, multimodal (video/ses) yetenekleriyle kullanılacaktır:

- **Model Seçimi:** Gemini 1.5 Flash (Hız ve maliyet verimliliği için tercih edilmiştir).
- **İşleme Metodu:** 
    - Video dosyası önce Google File API'ye yüklenir (veya doğrudan ByteStream olarak gönderilir).
    - **Prompt Örneği:** 
      > "Bu videodaki konuşmaları kelimesi kelimesine Türkçe transcript haline getir. Gereksiz duraksamaları (ııı, eee gibi) temizle. Teknik terimlerin (Java, Spring, Microservices vb.) yazımını düzelt."
- **Ekstra Özellik (Analiz):** Transcript çıkarılırken Gemini'den cevabın "soruyla ilgisi" hakkında 1-10 arası bir puanlama yapması da talep edilebilir.

---

## 6. Riskler ve Çözümler

| Risk | Çözüm |
|:---|:---|
| **Yüksek Dosya Boyutu** | Frontend'de kayıt sırasında çözünürlük kısıtlaması (örn: 720p) ve backend'de JAVE2 ile MP4 sıkıştırma uygulanacaktır. |
| **Tarayıcı Uyumluluğu** | `videojs-record` kütüphanesi, Safari ve mobil tarayıcılar için gerekli polyfill'leri sağlar. |
| **Uzun İşlem Süresi** | Transcript işlemi 30-60 saniye sürebileceği için Spring `@Async` kullanılarak aday arayüzünde "İşleniyor" statüsü gösterilecektir. |
| **Veri Gizliliği** | Videolar S3 üzerinde "private" tutulacak, sadece yönetim paneli üzerinden geçici "Signed URL" ile izlenebilecektir. |

---

## 7. Gerçekçi Süre Tahmini (Geliştirme + Test + QA)

Aşağıdaki süreler, developer'ın kendi birim testlerini (Unit Test), entegrasyon testlerini ve tarayıcı bazlı manuel testlerini içerir.

| İş Kalemi | Kodlama (Gün) | Test & Refactor (Gün) | Toplam |
|:---|:---:|:---:|:---:|
| **Frontend (Vue 3) Kayıt Bileşeni:** MediaRecorder API, UI/UX tasarımı ve farklı tarayıcılarda (Safari, Chrome) kamera/mikrofon izin testleri. | 3 | 1.5 | **4.5 Gün** |
| **Backend (Java 11) Altyapısı:** File Upload, S3/MinIO entegrasyonu ve dosya erişim yetkilendirme (Security) testleri. | 2 | 1 | **3 Gün** |
| **Medya Pipeline (JAVE2):** Video sıkıştırma, ses ayıklama ve farklı codec/formatların dönüştürülme testleri. | 1 | 0.5 | **1.5 Gün** |
| **Gemini AI Entegrasyonu:** Prompt mühendisliği, asenkron işleme (Async/Future) hata yönetimi ve transcript doğruluk testleri. | 2 | 1 | **3 Gün** |
| **Yönetim Paneli (Vue 2):** Video oynatıcı, transcript görüntüleme ve aday listesi entegrasyon testleri. | 1 | 0.5 | **1.5 Gün** |
| **GENEL TOPLAM** | **9 Gün** | **4.5 Gün** | **13.5 İş Günü** |

### Test Kapsamı (Developer QA):
- **Birim Testler:** Service katmanında Gemini'den dönen verinin parse edilmesi ve DB kayıt mantığının test edilmesi (JUnit 5).
- **Entegrasyon Testleri:** S3 yükleme ve dosya okuma süreçlerinin mocklanmadan gerçek ortamda testi.
- **Cross-Browser:** Videonun sadece Chrome'da değil, adayların sık kullandığı Safari (iOS) ve Edge üzerinde de sorunsuz kaydedilip kaydedilmediğinin testi.
- **Edge Cases:** Yükleme sırasında internet kopması, çok büyük dosya yükleme denemesi veya geçersiz dosya formatı gibi senaryoların yönetimi.