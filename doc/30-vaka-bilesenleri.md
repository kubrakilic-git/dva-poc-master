# Dijital Vaka Aracı — Vaka Bileşenleri (Yapı Taşları) Geliştirme Planı

> **Durum:** Planlama Aşaması (Geliştirme Yapılmamıştır)  
> **Tarih:** 2026-06-09  
> **Odak:** Chatbot (Yapay Zeka destekli soru-cevap) Bileşeni Detaylı Mimarisi

---

## İçindekiler

### Proje Dokümanları
- [01. Proje Özeti](01-proje-ozeti.md) — Proje kapsamı, hedefler ve genel mimari

### Vaka Bileşenleri (Yapı Taşları)
- [31. Gelen Kutusu (In-Basket) Bileşeni](31-gelen-kutusu.md) — E-posta ve görev yönetimi
- [32. Döküman Yönetimi Bileşeni](32-dokuman-yonetimi.md) — Dosya yükleme, indirme ve önizleme
- [36. Chatbot Bileşeni](36-chatbot.md) — AI destekli soru-cevap (LangChain4j, Gemini)
- [37. Canlı Görüşme Bileşeni](37-canli-gorusme.md) — Video görüşme ve WebRTC entegrasyonu
- [38. Videolu Cevap Alanı Bileşeni](38-videolu-cevap-alani.md) — Video kaydı, Gemini Transcript

### Diğer Bileşenler (Plan Dosyaları Bekleniyor)
- Ajanda Bileşeni — Zaman sınırı gösterimi, takvim entegrasyonu
- Kişiler — Karakter profilleri, iletişim seçenekleri
- Organizasyon Şeması Bileşeni — Hiyerarşi görselleştirme (SVG/D3.js)
- Test Modülü Bileşeni — Çoktan seçmeli sorular, quiz

---

## Vaka Bileşenleri Genel Bakış

Şartnamede tanımlanan **9 vaka bileşeni (Yapı Taşları / Araç Elemanları):**

| # | Bileşen | Kullanıldığı Vaka Türü | Amaç | Teknoloji Pil                   |
|---|---------|------------------------|------|---------------------------------|
| 1 | **Gelen Kutusu** | Bekleyen İşler | E-mail/görev listesi, filtreleme, açma | HTML/Vue, Form handling         |
| 2 | **Dökümanlar** | Sunum Analiz, Bekleyen İşler | Dosya yukl./indir., önizleme | File API, PDF.js, Office viewer |
| 3 | **Ajanda** | Bekleyen İşler, tüm vakalar | Zaman sınırı gösterimi, takvim | Calendar kütüphanesi (Vue)      |
| 4 | **Kişiler** | Rol Oyunu, Bekleyen İşler | Karakter profili, iletişim seçenekleri | Vue components, Graph           |
| 5 | **Organizasyon Şeması** | Bekleyen İşler, Rol Oyunu | Hiyerarşi görselleştirme | SVG/D3.js, Tree component       |
| 6 | **Chatbot** 🤖 | Gerçekleri Bulma | **AI destekli soru-cevap** | **LangChain4j, Gemini, RAG**    |
| 7 | **Test Modülü** | Durumsal Yargı Testi, diğer | Çoktan seçmeli sorular | Vue form, validation            |
| 8 | **Videolu Cevap Alanı** | Yetkinlik Bazlı Mülakat | Video kaydı, stream | MediaRecorder API, WebRTC       |
| 9 | **Canlı Görüşme** | Rol Oyunu, Grup Çalışması | Aday-rol oyuncu etkileşimi | **Jitsi**, LiveKit, WebRTC      |

---

Her bileşen, **Chatbot** bölümündeki ayrı bir *.md dosyasına gibi kapsamlı şekilde planlanacaktır:
- ✅ Mimarilendirme
- ✅ Use Cases & Veri Modeli
- ✅ Teknik Tasarım (Backend/Frontend/API)
- ✅ Entegrasyon Noktaları
- ✅ Riskler & Maliyetler
- ✅ Süre Tahmini
