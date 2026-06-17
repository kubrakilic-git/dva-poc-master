# Dijital Vaka Aracı — Canlı Görüşme Bileşeni Geliştirme Planı

> **Durum:** Planlama Aşaması (Geliştirme Yapılmamıştır)  
> **Tarih:** 2026-06-10  
> **Odak:** Canlı Görüşme (Real-time Video Interview) Mimarilendirmesi

---

## Proje Dokümanları
- [01. Proje Özeti](01-proje-ozeti.md) — Proje kapsamı, hedefler ve genel mimari
- [30. Vaka Bileşenleri](30-vaka-bilesenleri.md) — Tüm vaka bileşenlerinin genel bakışı ve plan dosyaları

## İçindekiler

1. [Canlı Görüşme Bileşeni Genel Bakış](#1-canlı-görüşme-bileşeni-genel-bakış)
2. [Canlı Görüşme Bileşeni](#2-canlı-görüşme-bileşeni)
   - 2.1 [Mimarilendirme & Use Cases](#21-mimarilendirme--use-cases)
   - 2.2 [Canlı Görüşme Teknoloji Seçimi](#22-canlı-görüşme-teknoloji-seçimi)
   - 2.3 [Geliştirme Yaklaşımları (A/B/C/D Seçenekleri)](#23-geliştirme-yaklaşımları-abcd-seçenekleri)
   - 2.4 [Mevcut SPACE & Proctoring Altyapısının Yeniden Kullanımı](#24-mevcut-space--proctoring-altyapısının-yeniden-kullanımı)
   - 2.5 [Teknik Detaylar & Kod Yapısı](#25-teknik-detaylar--kod-yapısı)
   - 2.6 [Riskler & Belirsizlikler](#26-riskler--belirsizlikler)
   - 2.7 [Maliyet & Süre Tahmini](#27-maliyet--süre-tahmini)

---

## 1. Canlı Görüşme Bileşeni Genel Bakış

**Canlı Görüşme** (Live Interview), iki ana vaka türünde kullanılır:

| Vaka Türü | Katılımcılar | Amaç | Kaydedilen Veriler |
|-----------|--------------|------|-------------------|
| **Rol Oyunu** | Aday + Rol Oyuncu | Karşılıklı görüşme, karar alma, iletişim değerlendirmesi | Video, Ses, Transkript, Ekran Aktiv. |
| **Grup Çalışması** | 3-4 Aday + Gözlemci | Ekip problem çözümü, liderlik, katılım oranı | Video, Ses, Transkript, İstatistikler |

**Temel Özellikler:**
- ✅ HD Video/Ses iletişimi (real-time)
- ✅ Server-side video recording (GDPR/KVKK uyumlu)
- ✅ Otomatik transkripsiyon (Türkçe/İngilizce)
- ✅ Ekran paylaşımı (opsiyonel — Rol Oyuncu için)
- ✅ Chat mesajlaşması (dokuman/notlar paylaşımı)
- ✅ Timing & Zaman Yönetimi (Ajanda bileşeni ile entegre)
- ✅ Proctoring kuralları (kamera/mikrofon kontrolü, kopya tespit)
- ✅ AI Değerlendirmesi (konuşma analizi, yetkinlik skoru)

---

## 2. Canlı Görüşme Bileşeni

> **Vaka Türleri:** Rol Oyunu, Grup Çalışması  
> **Real-time:** Evet (WebRTC)  
> **Recording:** Evet (Server-side)  
> **Transkripsiyon:** Evet (AI powered)  
> **Oracle 19.30 Uyumlu:** ✅

### 2.1 Mimarilendirme & Use Cases

#### 2.1.1 Rol Oyunu Vaka Akışı

```
┌─────────────────────────────────────────────────────────────┐
│ ADAY VAKAYA BAŞLAR — "Rol Oyunu" Vaka Türü                │
└─────────────────────────────────────────────────────────────┘
                            ↓
         ┌─────────────────────────────────────┐
         │ 1. HAZIRLIK AŞAMASI (Pre-call)      │
         │                                     │
         │ • Kamera/Mikrofon kontrolü          │
         │ • Rol Oyuncu profili görüntüle     │
         │ • Senaryoyu oku (1-2 dk)            │
         │ • "Başla" butonuna tıkla            │
         └─────────────────────────────────────┘
                            ↓
         ┌─────────────────────────────────────┐
         │ 2. GÖRÜŞME AŞAMASI (10-15 dakika)   │
         │                                     │
         │ WebRTC Kurulması:                   │
         │ ├─ Aday kamerası: açık             │
         │ ├─ Rol Oyuncu kamerası: açık       │
         │ ├─ Audio codec: opus               │
         │ ├─ Video codec: VP9/H264           │
         │ └─ Recording: server-side          │
         │                                     │
         │ Etkileşim:                         │
         │ ├─ Rol Oyuncu sorar (initial)      │
         │ ├─ Aday cevaplar                   │
         │ ├─ Rol Oyuncu react/follow-up      │
         │ └─ Chat aracılığı not paylaşımı    │
         │                                     │
         │ Monitoring (Sistem):               │
         │ ├─ Bağlantı kalitesi (latency)    │
         │ ├─ Packet loss tespiti             │
         │ ├─ İhlal kuralları (kamera off vb) │
         │ └─ Transkript real-time            │
         └─────────────────────────────────────┘
                            ↓
         ┌─────────────────────────────────────┐
         │ 3. KAPANıŞ AŞAMASI (Post-call)      │
         │                                     │
         │ • Video/Ses kaydı bitir            │
         │ • Transkript işlemini başlat       │
         │ • Oracle'a kaydet                  │
         │ • Aday görüşme sonlandırır         │
         └─────────────────────────────────────┘
                            ↓
         ┌─────────────────────────────────────┐
         │ 4. DEĞERLENDİRME AŞAMASI            │
         │                                     │
         │ Sistem Otomatik:                   │
         │ ├─ Video transkripti çıkar         │
         │ ├─ Duygusal analiz (tone/sentiment)│
         │ ├─ Yetkinlik eşleştirmesi (AI)     │
         │ └─ Konuşma zamanı analizi          │
         │                                     │
         │ Değerlendirici Manuel:             │
         │ ├─ Video izler                     │
         │ ├─ Transkripti okur                │
         │ ├─ Not yazar                       │
         │ └─ Yetkinlik puan verir            │
         └─────────────────────────────────────┘
```

#### 2.1.2 Grup Çalışması Vaka Akışı

```
Benzer yapı, ekstra özellikler:
- 3-4 aday kamerası açık
- Paylaşılan problem yazısı
- Tahtada işbirlikçi yazma
- Gözlemci muted / sadece izleme
- Konuşma paylaşım analizi (kim kaç dk konuştu)
```

#### 2.1.3 Ölçülen Yetkinlikler

| Yetkinlik | Ölçüm Metodu | Veriler |
|-----------|--------------|---------|
| **İletişim** | Konuşma hızı, tonlama, ekran dilinin kullanımı | Transkript, Sentiment |
| **Liderlik** | Grup içinde yön verme, karar alma | Video analizi, zaman paylaşımı |
| **Problem Çözme** | Soruların niteliği, çözüm yolu | Transkript, AI analiz |
| **Takım Çalışması** | Diğerleriyle ortak çalışma, destek | Video, Konuşma sırası |
| **Stres Yönetimi** | Sakin kalma, dış baskıya tepki | Sentiment analizi, Göz hareketi |

#### 2.1.4 Veri Modeli

```sql
-- Canlı Görüşme Oturum Bilgisi
ADP_LIVE_SESSION
├─ id (PK)
├─ subscriber_answer_id (FK) — Hangi aday/vaka cevabına ait?
├─ session_uuid — WebRTC session ID
├─ session_type (ROLE_PLAY / GROUP_STUDY)
├─ scheduled_start_time
├─ actual_start_time
├─ actual_end_time
├─ duration_seconds
├─ connection_quality (EXCELLENT/GOOD/FAIR/POOR)
├─ recording_status (PENDING/PROCESSING/COMPLETED)
├─ transcription_status (PENDING/PROCESSING/COMPLETED)
└─ cre_date

-- Video/Ses Kaydı (Binary)
ADP_LIVE_RECORDING
├─ id (PK)
├─ session_id (FK)
├─ video_file_path (Oracle BFILE / S3)
├─ video_duration_seconds
├─ file_size_mb
├─ codec (VP9/H264/OPUS)
├─ storage_type (ORACLE_LOB / EXTERNAL)
└─ cre_date

-- Otomatik Transkripsiyon
ADP_LIVE_TRANSCRIPT
├─ id (PK)
├─ session_id (FK)
├─ speaker_id (Aday ID / Rol Oyuncu ID)
├─ timestamp_seconds (görüşme içinde kaçıncı saniye)
├─ text_tr (Türkçe transkript)
├─ text_en (İngilizce transkript)
├─ confidence_score (0-1)
├─ emotion_score (sentiment: positive/negative/neutral)
└─ cre_date

-- AI Değerlendirmesi
ADP_LIVE_EVALUATION
├─ id (PK)
├─ session_id (FK)
├─ capability_id (FK) — Hangi yetkinlik?
├─ ai_score (1-5 otomatik)
├─ evaluator_score (1-5 manuel)
├─ evaluator_notes
├─ confidence_level (düşük/orta/yüksek)
└─ cre_date

-- Bağlantı Kalitesi Metrikleri
ADP_LIVE_METRICS
├─ id (PK)
├─ session_id (FK)
├─ timestamp_seconds
├─ latency_ms
├─ packet_loss_percent
├─ bandwidth_mbps
├─ cpu_usage_percent
├─ frame_rate
└─ audio_level_db
```

---

### 2.2 Canlı Görüşme Teknoloji Seçimi

#### 2.2.1 Teknoloji Seçenekleri Karşılaştırması

| Aspekt | WebRTC (Self-Hosted) | Jitsi Meet (Open Source) | LiveKit (SaaS) | LiveKit Enterprise (On-Prem) | Pexip (Enterprise) | Cisco Webex (Hybrid) | Dyte (SDK) |
|--------|----------------------|--------------------------|----------------|------------------------------|--------------------|-----------------------|------------|
| **Kurulum** | Kompleks | Orta, Docker | Basit, SaaS | Orta, on-prem | Kurumsal kurulum | Hybrid | SDK entegrasyonu |
| **Maliyet modeli** | Sunucu sabit | Sunucu sabit | Kullanım bazlı | Lisans + sunucu | Yıllık lisans | Yıllık lisans | Kullanım bazlı |
| **Scaling** | Manuel | Manuel K8s | Otomatik | Otomatik | Kurumsal scaling | Otomatik | Otomatik |
| **Recording** | Manuel (FFmpeg) | Jibri (ffmpeg) | Cloud built-in | Server-side built-in | Built-in | Built-in | Built-in |
| **Transkripsiyon** | Dış servis gerekir | Dış (Gemini vb.) | Built-in API | Built-in API | API entegrasyonu | Built-in | API entegrasyonu |
| **Privacy/GDPR** | ⭐⭐⭐⭐⭐ On-prem | ⭐⭐⭐⭐⭐ On-prem | ⭐⭐⭐ SaaS | ⭐⭐⭐⭐⭐ On-prem | ⭐⭐⭐⭐⭐ On-prem | ⭐⭐⭐⭐ Hybrid | ⭐⭐⭐ SaaS |
| **Latency** | 50-100ms | 50-100ms | 100-200ms | 50-100ms | 50-100ms | 100-200ms | 100-200ms |
| **Java/Spring Ent.** | Custom REST | REST API | Java SDK | Java SDK | REST API | REST API | Java SDK |
| **Production Ready** | ⚠️ Kompleks | ✅ Stabil | ✅ Stabil | ✅ Stabil | ✅ Kurumsal | ✅ Kurumsal | ✅ Stabil |
| **Ticari Destek** | ❌ Community | ❌ Community | ✅ SLA | ✅ SLA | ✅ Kurumsal SLA | ✅ Kurumsal SLA | ✅ SLA |
| **Güvenlik Yaması** | Manuel | Manuel | Firma yapar | Firma yapar | Firma yapar | Firma yapar | Firma yapar |
| **Bakım Yükü** | Çok yüksek | Yüksek | Düşük | Orta | Düşük (SLA) | Düşük (SLA) | Düşük |
| **Kurumsal Kabul** | ⚠️ "Uzmanlık var mı?" | ⚠️ "Bakım kim yapacak?" | ⚠️ "Veri dışarıda mı?" | ✅ "Paralı + on-prem" | ✅ "Kurumsal SLA" | ✅ "Tanınmış marka" | ⚠️ "Yeni, referans sınırlı" |
| **Tahmini maliyet** | 304-760K TL | 368-690K TL | 144-270K TL + SaaS | 250-400K TL + lisans | €50-100K/yıl lisans | $30-50K/yıl lisans | 100-200K TL + SaaS |

---

### 2.2.2 Seçenek A: Jitsi Meet (Open Source)

**Açıklama:** Open-source, self-hosted, recording + WebRTC

**Mimarisi:**
```
┌────────────────────────────────────────────────────┐
│ Frontend (Vue 3)                                   │
│ ├─ Jitsi Embed Library                            │
│ ├─ LocalStorage: room-name, user-display-name     │
│ └─ DOM: #jitsi-container                          │
└────────────────┬─────────────────────────────────┘
                 ↓
┌────────────────────────────────────────────────────┐
│ Spring Boot Backend                                │
│ ├─ JitsiController (API endpoints)                │
│ ├─ JitsiRoomService (room creation, token gen)    │
│ ├─ LiveSessionService (recording tracking)        │
│ └─ WebSocketHandler (server-side room monitoring) │
└────────────────┬─────────────────────────────────┘
                 ↓
┌────────────────────────────────────────────────────┐
│ Jitsi Meet Server (Docker)                        │
│ ├─ prosody (XMPP)                                 │
│ ├─ jicofo (focus component)                       │
│ ├─ jvb (video bridge)                             │
│ ├─ jibri (recording + streaming)                  │
│ └─ turn-server (NAT traversal)                    │
└────────────────┬─────────────────────────────────┘
                 ↓
┌────────────────────────────────────────────────────┐
│ Storage                                            │
│ ├─ Recordings: /var/jitsi/recordings (NFS/S3)    │
│ ├─ Transcripts: Oracle ADP_LIVE_TRANSCRIPT        │
│ └─ Metrics: Oracle ADP_LIVE_METRICS               │
└────────────────────────────────────────────────────┘
```

**Jitsi Integration with Spring Boot:**
```java
@RestController
@RequestMapping("/api/v1/live-session")
public class JitsiController {
    
    @PostMapping("/create-room")
    public ResponseEntity<JitsiRoomResponse> createRoom(
            @RequestBody CreateRoomRequest request) {
        // 1. Oracle'da ADP_LIVE_SESSION kaydı oluştur
        LiveSession session = liveSessions.create(
            request.getSubscriberAnswerId(),
            request.getSessionType()
        );
        
        // 2. Jitsi room token üret (JWT)
        String token = jitsiRoomService.generateToken(
            session.getId(),
            request.getUserName(),
            request.getUserRole() // aday / rol-oyuncu / gözlemci
        );
        
        // 3. Jitsi embed URL oluştur
        String jitsiUrl = jitsiRoomService.buildJitsiUrl(
            session.getSessionUuid(),
            request.getUserName(),
            token
        );
        
        return ResponseEntity.ok(
            new JitsiRoomResponse(jitsiUrl, session.getId())
        );
    }
    
    @PostMapping("/{session-id}/start-recording")
    public ResponseEntity<Void> startRecording(
            @PathVariable String sessionId) {
        // Jitsi'ye recording başlatması için signal gönder
        jitsiRoomService.triggerRecording(sessionId);
        
        // Oracle'da recording_status = PENDING markla
        liveSessions.updateRecordingStatus(
            sessionId, 
            RecordingStatus.PENDING
        );
        
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{session-id}/stop-recording")
    public ResponseEntity<Void> stopRecording(
            @PathVariable String sessionId) {
        // Jitsi'ye recording bitirme sinyali
        jitsiRoomService.stopRecording(sessionId);
        
        // WebSocket üzerinden async işle
        // Jibri kaydı bitirince callback'i dinle
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/{session-id}/recording-status")
    public ResponseEntity<RecordingStatusResponse> getRecordingStatus(
            @PathVariable String sessionId) {
        LiveSession session = liveSessions.findById(sessionId);
        return ResponseEntity.ok(
            new RecordingStatusResponse(
                session.getRecordingStatus(),
                session.getTranscriptionStatus()
            )
        );
    }
}

@Service
@RequiredArgsConstructor
public class JitsiRoomService {
    
    private final JitsiConfig jitsiConfig; // Host, API key, secret
    private final JwtProvider jwtProvider;
    
    public String generateToken(String roomId, String userName, String userRole) {
        // Jitsi-propietrary JWT:
        // Header: {alg: "HS256", typ: "JWT"}
        // Claims: 
        //   - iss: "Jitsi"
        //   - sub: domain
        //   - room: roomId
        //   - context: {user: {name: userName, role: userRole}}
        
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "my-jitsi");
        claims.put("sub", jitsiConfig.getDomain());
        claims.put("room", roomId);
        claims.put("exp", System.currentTimeMillis() + 3600000); // 1 hour
        claims.put("context", Map.of(
            "user", Map.of(
                "name", userName,
                "role", userRole
            )
        ));
        
        return jwtProvider.generateToken(
            claims,
            jitsiConfig.getSecret()
        );
    }
    
    public String buildJitsiUrl(String roomId, String displayName, String token) {
        return String.format(
            "https://%s/%s?jwt=%s&displayName=%s",
            jitsiConfig.getHost(),
            roomId,
            token,
            URLEncoder.encode(displayName, StandardCharsets.UTF_8)
        );
    }
    
    public void triggerRecording(String roomId) {
        // Jitsi REST API çağrısı (Jibri recording endpoint)
        // POST /api/recording/sessions/roomId/start
        httpClient.post(
            jitsiConfig.getHost() + "/api/recording/sessions/" + roomId + "/start",
            new RecordingRequest(jitsiConfig.getSecret())
        );
    }
}

// Jibri Recording Callback Webhook
@RestController
@RequestMapping("/api/v1/webhooks/jitsi")
public class JitsiWebhookController {
    
    @PostMapping("/recording-completed")
    public ResponseEntity<Void> onRecordingCompleted(
            @RequestBody RecordingCompleteEvent event) {
        
        // event:
        //   - recording_id
        //   - status: "completed" / "failed"
        //   - file_url
        //   - duration
        
        LiveSession session = liveSessions.findByJitsiRecordingId(
            event.getRecordingId()
        );
        
        if ("completed".equals(event.getStatus())) {
            // 1. Dosyayı Oracle LOB'a kopyala (S3'ten indirerek)
            byte[] videoBytes = downloadFromStorage(event.getFileUrl());
            
            session.getRecording().setVideoData(videoBytes);
            session.getRecording().setFileSize(videoBytes.length);
            
            // 2. Recording status güncellemesi
            session.updateRecordingStatus(RecordingStatus.COMPLETED);
            
            // 3. Transkripsiyon işlemini başlat
            startTranscriptionJob(session.getId());
        } else {
            session.updateRecordingStatus(RecordingStatus.FAILED);
        }
        
        liveSessions.save(session);
        
        return ResponseEntity.ok().build();
    }
    
    private void startTranscriptionJob(String sessionId) {
        // Quartz scheduler ile async job
        // GeminiTranscriptionJob başlat
        // Transkript bitince ADP_LIVE_TRANSCRIPT'e kaydet
    }
}
```

**Avantajlar:**
- ✅ Open-source, full kontrol
- ✅ On-premise (KVKK/GDPR uyumlu)
- ✅ Built-in recording (Jibri)
- ✅ Spring Boot integrasyonu kolay
- ✅ Scaling mümkün (K8s)
- ✅ Maliyet-etkin (sunucu altyapısıyla pay etme)

**Dezavantajlar:**
- ⚠️ Jitsi kurulum/yönetim kompleks
- ⚠️ Jibri (recorder) stabilite sorunları olabiliyor
- ⚠️ TURN server konfigürasyonu kritik
- ⚠️ Transkripsiyon dış servise bağlı (Gemini/OpenAI)

**Tahmini Maliyet:** 18-24 adam-gün

---

### 2.2.3 Seçenek B: LiveKit (Premium alternative)

**Açıklama:** Ticari SaaS, managed service, built-in recording + transcription

**Mimarisi:**
```
Frontend (Vue 3) → LiveKit Web SDK → LiveKit Cloud
                                    ├─ Automatic recording
                                    ├─ Built-in transcription
                                    ├─ Egress (export)
                                    └─ Analytics API
```

**Avantajlar:**
- ✅ Turnkey solution
- ✅ Otomatik recording + transkripsiyon
- ✅ Built-in analytics
- ✅ Minimal ops overhead

**Dezavantajlar:**
- ❌ SaaS (data privacy endişesi)
- ❌ Per-minute pricing (variable maliyet)
- ❌ EU data center seçeneği sınırlı

**Tahmini Maliyet:** 12-16 adam-gün (Seçenek B) + SaaS subscription

---

### 2.2.4 Seçenek C: Custom WebRTC (Self-Hosted, Kod Bizim)

**Açıklama:** Kurum içi ekip tarafından full custom WebRTC implementasyonu. Kurento / GStreamer / Pion (Go) gibi low-level kütüphanelerle sıfırdan yazılır.

**Kurumsal Argüman:**
- ✅ "Kod bizim, güvenlik açığını biz yaparız" → Kurum onay veriyor
- ✅ Dış bağımlılık yok (vendor lock-in yok)
- ✅ Tam kontrol, özelleştirme

**Gerçekçi Değerlendirme:**

| Aspekt | Detay | Risk |
|--------|-------|------|
| **Uzmanlık** | WebRTC protokolü (ICE, DTLS, SRTP, SDP), codec yönetimi (VP8/VP9/H264/Opus), NAT traversal (STUN/TURN) derin bilgisi gerekir | ⚠️ Yüksek — ekip bu alanda deneyimli mi? |
| **TURN Server** | Coturn veya özel TURN sunucu kurulumu, SSL sertifikası, bant genişliği yönetimi | ⚠️ Kritik — NAT traversal olmazsa görüşme kurulmaz |
| **Recording** | Server-side media recording (FFmpeg ile), dosya yönetimi, depolama | ⚠️ Orta — 1 saat HD video = 2-5 GB |
| **Transkripsiyon** | Gemini API ile entegre edilebilir (mevcut altyapı) | ✅ Düşük — mevcut Gemini altyapısı kullanılır |
| **Scaling** | Medya sunucusu (Kurento/Pion) yatay ölçekleme, load balancing | ⚠️ Yüksek — 50+ concurrent session için ciddi altyapı |
| **Browser Uyumluluğu** | Chrome, Firefox, Edge, Safari farklı davranışlar | ⚠️ Orta — sürekli test gerekir |
| **Güvenlik** | DTLS-SRTP zorunlu, token-based auth, rate limiting | ⚠️ Yüksek — WebRTC güvenlik modelini doğru uygulamak kritik |
| **Bakım Yükü** | WebRTC spesifikasyonu sürekli güncelleniyor, yeni browser versiyonları breaking change yapabiliyor | ⚠️ Yüksek — sürekli takip ve yama gerekir |

**Mimari:**
```
┌────────────────────────────────────────────────────┐
│ Frontend (Vue 3)                                   │
│ ├─ WebRTC native API (RTCPeerConnection)          │
│ ├─ MediaRecorder API (client-side fallback)        │
│ ├─ Signaling: WebSocket (Spring Boot)              │
│ └─ UI: Video elements, controls, chat              │
└────────────────┬─────────────────────────────────┘
                 ↓ WebSocket (Signaling)
┌────────────────────────────────────────────────────┐
│ Spring Boot Backend                                │
│ ├─ SignalingService (WebSocket handler)           │
│ ├─ SessionService (room management)               │
│ ├─ RecordingService (server-side capture)         │
│ ├─ TranscriptionService (Gemini API)              │
│ └─ ProctoringService (mevcut altyapı)             │
└────────────────┬─────────────────────────────────┘
                 ↓
┌────────────────────────────────────────────────────┐
│ Mediasoup / Kurento / Pion (Go) Media Server      │
│ ├─ SFU (Selective Forwarding Unit)                │
│ ├─ VP8/VP9/H264 codec support                     │
│ ├─ Opus audio codec                               │
│ ├─ Recording pipeline (FFmpeg)                    │
│ └─ TURN server (Coturn)                           │
└────────────────┬─────────────────────────────────┘
                 ↓
┌────────────────────────────────────────────────────┐
│ Storage                                            │
│ ├─ Recordings: S3 / NFS (video dosyaları)        │
│ ├─ Transcripts: Oracle ADP_LIVE_TRANSCRIPT        │
│ └─ Metrics: Oracle ADP_LIVE_METRICS               │
└────────────────────────────────────────────────────┘
```

**Stack:**

| Bileşen | Teknoloji | Not |
|---------|-----------|-----|
| **Media Server** | **Mediasoup** (Node.js/C++) veya **Pion** (Go) | Kurento artık bakımda, önerilmez |
| **TURN Server** | Coturn | Standart, güvenilir |
| **Signaling** | Spring Boot WebSocket | Mevcut altyapı |
| **Recording** | FFmpeg pipeline | Server-side |
| **Transkripsiyon** | Gemini API | Mevcut altyapı |
| **Frontend** | Vue 3 + native WebRTC API | Jitsi/LiveKit bağımlılığı yok |

**Geliştirme Aşamaları:**

| Kalem | Task | Adam-Gün | Açıklama |
|-------|------|----------|----------|
| **Infrastructure** | Mediasoup/Pion kurulum | 3 gün | Media server, TURN, SSL |
| | Coturn TURN server | 1,5 gün | NAT traversal |
| | FFmpeg recording pipeline | 2 gün | Server-side capture |
| **Backend** | SignalingService (WebSocket) | 3 gün | SDP offer/answer, ICE |
| | SessionService (room mgmt) | 2 gün | Room lifecycle |
| | RecordingService | 2 gün | Start/stop/storage |
| | TranscriptionService (Gemini) | 2 gün | Async job |
| | ProctoringService (mevcut) | 1,5 gün | Reuse |
| **Frontend** | WebRTC peer connection | 4 gün | RTCPeerConnection, media |
| | Video UI components | 3 gün | Layout, controls |
| | Chat + screen share | 2 gün | DataChannel, getDisplayMedia |
| | Pre/post call screens | 1,5 gün | Device check, summary |
| **Testing** | Cross-browser testing | 3 gün | Chrome, Firefox, Edge, Safari |
| | Load testing (concurrent) | 2 gün | 20+ concurrent sessions |
| | E2E scenarios | 2 gün | Multi-participant |
| **Documentation** | API + deployment | 1 gün | |
| | | **TOPLAM: 35-42 gün** | |

**Tahmini Maliyet:**
- In-house: 38 × 8.000 = **304.000 TL**
- Dış kaynak (WebRTC uzmanı): 38 × 20.000 = **760.000 TL**

**Avantajlar:**
- ✅ Full kontrol, özelleştirme
- ✅ Dış bağımlılık yok
- ✅ Kurum kodu = güvenlik sorumluğu bizde
- ✅ Jitsi/LiveKit maliyeti yok

**Dezavantajlar:**
- ⚠️ **WebRTC uzmanlığı şart** — ekip bu alanda deneyimli değilse risk çok yüksek
- ⚠️ **Bakım yükü** — WebRTC spec güncelleniyor, browser breaking change'leri
- ⚠️ **TURN server** — kurumsal firewall/NAT senaryolarında sorun çıkabilir
- ⚠️ **Scaling** — 50+ concurrent session için medya sunucusu ölçekleme gerekir
- ⚠️ **Zaman** — Jitsi'ye göre 2x, LiveKit'e göre 3x uzun

**🎯 KURUMSAL DEĞERLENDİRME:**

> "Kod bizim, güvenlik açığını biz yazarız" argümanı kurumu ikna etse de, **sorun şu:** WebRTC, Jitsi gibi bir projenin altında yatan **10+ yıllık protokol birikimi** var. Bu protokolü sıfırdan doğru uymak, doğru test etmek ve doğru scale etmek **ayrı bir uzmanlık alanı**. Jitsi'nin 200+ contributor'ı ve 10+ yıllık codebase'i var. Bizim ekibimiz bu derinliğe sahip mi? Değilse, **Jitsi kullanıp bakımını üstlenmek** daha mantıklı olabilir.

**Öneri:** Eğer ekip WebRTC deneyimli değilse, **Seçenek A (Jitsi)** tercih edilmeli. Jitsi'nin bakım yükü, custom WebRTC'nin bakım yükünün çok altında.

---

### 2.3 Geliştirme Yaklaşımları (A/B/C/D Seçenekleri)

#### 2.3.1 Seçenek A: Jitsi + Self-Hosted

**Stack:**
```
Frontend: Vue 3 + Jitsi Embed Library
Backend: Spring Boot 2.7.18 + WebSocket
Jitsi: Docker (prosody, jicofo, jvb, jibri)
Storage: Oracle 19.30 (LOB) + S3 (backup)
Transkripsiyon: Gemini API (mevcut altyapı)
```

**Geliştirme Aşamaları:**

| Kalem | Task | Adam-Gün | Açıklama |
|--------|------|----------|----------|
| **Infrastructure** | Jitsi Docker setup | 3 gün | Docker compose, TURN server, SSL |
| | Jibri recording konfigürasyonu | 2 gün | FFmpeg, layout templates |
| | Oracle LOB bağlantısı (large files) | 1,5 gün | Chunked upload, streaming |
| **Backend** | JitsiRoomService | 3 gün | Token generation, room management |
| | LiveSessionService (JPA) | 2 gün | Entity mapping, lifecycle |
| | Recording webhook handler | 2 gün | Jibri callback endpoint |
| | Transcription integration (Gemini) | 3 gün | Async job, streaming |
| | WebSocket real-time monitoring | 2 gün | Connection quality, violations |
| **Frontend** | Live call UI Component | 4 gün | Jitsi embed, timer, controls |
| | Pre-call coaching screen | 2 gün | Device check, scenario preview |
| | Recording status indicator | 1 gün | Status polling, progress bar |
| | Transcript viewer | 2 gün | Read-only, highlight search |
| **Metrics & AI** | Speaking analysis service | 3 gün | Sentiment, pace, confidence |
| | Yetkinlik eşleştirmesi (AI) | 2 gün | Prompt engineering, scoring |
| **Testing** | E2E tests (Selenium/Cypress) | 3 gün | Multi-participant scenarios |
| | Performance testing (load) | 2 gün | Concurrent sessions, bandwidth |
| **Documentation** | API docs, deployment guide | 1 gün | OpenAPI, troubleshooting |
| | | **TOPLAM: 42-50 gün** | |

**Tahmini Maliyet:**
- In-house: 46 × 8.000 = **368.000 TL**
- Dış kaynak: 46 × 15.000 = **690.000 TL**

**Timeline:** 8-10 hafta (2-3 kişi parallel)

---

#### 2.3.2 Seçenek B: LiveKit SaaS + Spring Boot Integration

**Stack:**
```
Frontend: Vue 3 + LiveKit Web SDK
Backend: Spring Boot 2.7.18 + LiveKit API client
LiveKit Cloud: Managed service
Video storage: LiveKit egress → S3
Transkripsiyon: LiveKit built-in / Gemini fallback
```

**Geliştirme Adetleri:**

| Kalem | Task | Adam-Gün | Açıklama |
|--------|------|----------|----------|
| **Backend** | LiveKit SDK integration | 2 gün | Room create, token gen, API client |
| | SessionService (LiveKit schema) | 1,5 gün | Entity mapping (minimal — SaaS handles) |
| | Webhook handler (room lifecycle) | 1,5 gün | Recording completed callback |
| | Transcript polling service | 1 gün | LiveKit egress API polling |
| | Yetkinlik eşleştirmesi | 2 gün | Transcript → AI scoring |
| **Frontend** | LiveKit Web SDK integration | 2,5 gün | Component wrapper |
| | Pre-call + Post-call screens | 2 gün | Simple, LiveKit handles most |
| | Transcript viewer | 1 gün | Display egress output |
| **DevOps** | LiveKit account setup | 0,5 gün | Billing, keys, room management |
| | CI/CD pipeline (minimal) | 0,5 gün | No infrastructure to manage |
| **Testing** | API testing (LiveKit endpoints) | 1 gün | Room creation, metrics |
| **Documentation** | Integration guide | 0,5 gün | LiveKit + Spring Boot |
| | | **TOPLAM: 16-20 gün** | |

**Tahmini Maliyet:**
- In-house: 18 × 8.000 = **144.000 TL**
- Dış kaynak: 18 × 15.000 = **270.000 TL**
- **+** SaaS subscription: ~$500-1.500/ay (kullanıma göre)

**Timeline:** 3-4 hafta

---

#### 2.3.3 Seçenek C: Custom WebRTC (Self-Hosted, Kod Bizim)

> Ayrıntılı analiz için bkz. [2.2.4 Seçenek C](#224-seçenek-c-custom-webrtc-self-hosted-kod-bizim)

**Not:** 35-42 adam-gün, ekip WebRTC deneyimli değilse **önerilmez**.

---

#### 2.3.4 Seçenek D: LiveKit Enterprise (On-Premise, Ticari)

**Açıklama:** LiveKit'in kurumsal on-premise sürümü. SaaS bağımlılığı olmaz, ticari destek SLA'sı ile.

**Neden kurum onay verir:**
- ✅ Ticari destek SLA'sı (bakım/güvenlik yaması firma tarafından)
- ✅ On-premise deployment (veri dışarı çıkmaz)
- ✅ Modern Go tabanlı mimari (Jitsi'ye göre daha az güvenlik açığı yüzeyi)
- ✅ Recording, transcription built-in

**Stack:**
```
Frontend: Vue 3 + LiveKit Web SDK
Backend: Spring Boot 2.7.18 + LiveKit API client
LiveKit Enterprise: On-premise media server
Storage: Oracle 19.30 + S3
Transkripsiyon: LiveKit built-in / Gemini fallback
```

| Kalem | Task | Adam-Gün |
|-------|------|----------|
| **Infrastructure** | LiveKit Enterprise kurulum | 2 gün |
| | TURN server | 1 gün |
| **Backend** | LiveKit SDK integration | 2 gün |
| | SessionService | 1,5 gün |
| | Webhook handler | 1 gün |
| | Yetkinlik eşleştirmesi | 2 gün |
| **Frontend** | LiveKit Web SDK integration | 2,5 gün |
| | Pre/post call screens | 1,5 gün |
| **Testing** | E2E + load | 2 gün |
| **Documentation** | Integration guide | 0,5 gün |
| | | **TOPLAM: 16-20 gün** |

**Tahmini Maliyet:**
- In-house: 18 × 8.000 = **144.000 TL**
- Dış kaynak: 18 × 15.000 = **270.000 TL**
- **+** Enterprise lisans: ~$20-50K/yıl

**Timeline:** 3-4 hafta

---

#### 2.3.5 Seçenek E: Pexip / Cisco Webex (Kurumsal Enterprise)

**Açıklama:** Tam kurumsal video conferencing platformu. SLA, destek, güvenlik yaması firma sorumluluğunda.

| Kriter | Pexip | Cisco Webex |
|--------|-------|-------------|
| **Deployment** | On-premise | Hybrid (bulut + on-prem gateway) |
| **SLA** | Kurumsal | Kurumsal |
| **WebRTC** | ✅ Native | ✅ SDK |
| **Recording** | Built-in | Built-in |
| **Transkripsiyon** | API entegrasyonu | Built-in |
| **SIP/H.323** | ✅ (mevcut telefon sistemiyle) | ✅ |
| **Spring Boot Ent.** | REST API | REST API / SDK |
| **KVKK** | ✅ On-prem | ✅ Hybrid |
| **Maliyet** | €50-100K/yıl lisans | $30-50K/yıl lisans |
| **Kurumsal kabul** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ |

**Geliştirme:** 10-15 adam-gün (SDK/REST API entegrasyonu, altyapı kurum BT tarafından)

**Avantajlar:**
- ✅ "Bakım kim yapacak?" sorusuna cevap: **Firma SLA'sı ile**
- ✅ Güvenlik yaması firma sorumluluğunda
- ✅ Kurumların güvendiği markalar
- ✅ SIP entegrasyonu (mevcut görüntülü konferans sistemiyle)

**Dezavantajlar:**
- ❌ Yüksek lisans maliyeti
- ❌ Vendor lock-in
- ❌ Özelleştirme sınırlı

---

### 2.3.6 Tavsiye & Tüm Seçenekler Karşılaştırması

| Kriter | A (Jitsi OSS) | B (LiveKit SaaS) | C (Custom WebRTC) | D (LiveKit Ent.) | E (Pexip/Webex) |
|--------|---------------|------------------|-------------------|------------------|-----------------|
| **Hız** | ⭐⭐⭐ (8-10w) | ⭐⭐⭐⭐⭐ (3-4w) | ⭐⭐ (7-9w) | ⭐⭐⭐⭐ (3-4w) | ⭐⭐⭐ (4-5w) |
| **Maliyet (dev)** | 368-690K TL | 144-270K TL | 304-760K TL | 144-270K TL | 80-120K TL |
| **Lisans/ay** | ❌ | ~$500-1.5K | ❌ | ~$2-4K/yıl | ~$3-8K/ay |
| **Privacy** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ |
| **Ticari Destek** | ❌ | ✅ SLA | ❌ | ✅ SLA | ✅ Kurumsal SLA |
| **Güvenlik Yaması** | Manuel | Firma | Manuel | Firma | Firma |
| **Bakım Yükü** | Yüksek | Düşük | Çok yüksek | Düşük | Düşük |
| **Uzmanlık Gereksinimi** | Orta | Düşük | Çok yüksek | Düşük | Düşük |
| **Özelleştirme** | Orta | Yüksek | Tam | Yüksek | Düşük |
| **Vendor Lock-in** | Yok | Orta | Yok | Orta | Yüksek |
| **Kurumsal Kabul** | ⚠️ | ⚠️ | ✅ "Kod bizim" | ✅ "Paralı+on-prem" | ✅ "Kurumsal SLA" |

**🎯 KARAR MATRİSİ:**

Kurumun bütçe ve politika durumuna göre seçim:

| Bütçe / Politika | Seçenek | Açıklama |
|------------------|---------|----------|
| **Parasız / açık kaynak istiyorlar** | **A — Jitsi** | Open-source, on-premise, topluluk desteği. Bakım ekibe düşer. |
| **Paralı + on-premise istiyorlar** | **D — LiveKit Enterprise** | Ticari destek SLA'sı, on-premise, kurumsal onay kolay. |
| **Paralı + SLA zorunlu** | **E — Pexip / Cisco Webex** | Kurumsal SLA, tanınmış marka, SIP entegrasyonu. |
| **Hızlı MVP / POC** | **B — LiveKit SaaS** | En hızlı kurulum, SaaS (veri gizliliği onayı gerekir). |
| **Kod bizim olsun** | **C — Custom WebRTC** | Ekip WebRTC deneyimliyse. Bakım yükü çok yüksek. |

> ⚠️ **Seçenek C Uyarısı:** "Kod bizim, güvenlik açığını biz yazarız" argümanı kurumu ikna etse de, WebRTC **10+ yıllık protokol birimini** sıfırdan doğru uygulamak ayrı bir uzmanlık. Jitsi'nin 200+ contributor'ı ve 10+ yıllık codebase'i var. Ekip bu derinliğe sahip değilse, Jitsi tercih edilmeli.

---

### 2.4 Mevcut SPACE & Proctoring Altyapısının Yeniden Kullanımı

#### 2.4.1 Mevcut Proctoring Bileşenleri

Kodda bulunan proctoring/monitoring bileşenleri:

| Dosya/Sınıf | Amaç | Canlı Görüşme'de Reuse |
|-------------|------|------------------------|
| `useNoPersonDetector` (Vue composable) | Yüz tespiti (TensorFlow.js + MediaPipe) | ✅ Evet — kamera OFF tespiti |
| `useViolationManager` | İhlal tracking ve reporting | ✅ Evet — rule engine |
| `useDetectApps` | Background app monitoring | ✅ Kısmen — screen-sharing OFF'da gerek |
| `ProctoringService` (backend) | İhlal DB kayıt | ✅ Evet — same pattern |
| `GoogleVisionService` | Görüntü analiz | ✅ Kısmen — emotion detection için |

#### 2.4.2 Integration Strategy

```java
// Mevcut Proctoring → Canlı Görüşme Entegrasyon

@Service
public class LiveSessionProctoringService {
    
    private final ViolationManager violationManager;
    private final GoogleVisionService visionService;
    
    public void monitorLiveSession(LiveSession session) {
        // Her 500ms'de video frame analiz et
        
        // 1. Yüz tespiti (TensorFlow.js — frontend'de)
        // Frontend ML composable'dan signal al
        
        // 2. Google Vision ile emotion detector
        if (shouldAnalyzeEmotion(session)) {
            List<Emotion> emotions = visionService.detectEmotions(
                videoFrame
            );
            logEmotions(session.id, emotions);
        }
        
        // 3. İhlal kuralları uygulanması
        if (frame.faceCount == 0) {
            violationManager.recordViolation(
                session.id,
                ViolationType.NO_FACE,
                frame.timestamp
            );
        }
        
        if (frame.multiplePersonDetected) {
            violationManager.recordViolation(
                session.id,
                ViolationType.MULTIPLE_PERSONS,
                frame.timestamp
            );
        }
    }
    
    // AI Emotion Analysis (post-session)
    public void analyzeSessionEmotion(LiveSession session) {
        String transcript = transcriptRepository.findBySessionId(
            session.getId()
        );
        
        // Gemini ile duygusal analiz
        String emotionAnalysis = geminiService.analyzeEmotion(
            transcript,
            session.id
        );
        
        session.setEmotionAnalysis(emotionAnalysis);
    }
}
```

---

### 2.5 Teknik Detaylar & Kod Yapısı

#### 2.5.1 Backend Paketi Yapısı (ortak modülü)

```
ortak/src/main/java/com/thy/adp/common/
├─ live-session/                        [YENİ]
│  ├─ entity/
│  │  ├─ AdpLiveSession.java            [Görüşme oturum bilgisi]
│  │  ├─ AdpLiveRecording.java          [Video/ses kaydı]
│  │  ├─ AdpLiveTranscript.java         [Otomatik transkript]
│  │  ├─ AdpLiveMetrics.java            [Bağlantı metrikleri]
│  │  └─ AdpLiveEvaluation.java         [AI değerlendirmesi]
│  │
│  ├─ dto/
│  │  ├─ CreateLiveSessionRequest.java
│  │  ├─ LiveSessionResponse.java
│  │  ├─ TranscriptSegment.java
│  │  └─ LiveMetricsUpdate.java
│  │
│  ├─ service/
│  │  ├─ LiveSessionService.java        [Yaşam döngüsü]
│  │  ├─ JitsiRoomService.java          [Jitsi integration]
│  │  ├─ LiveKitService.java            [LiveKit integration]
│  │  ├─ RecordingService.java          [Recording & storage]
│  │  ├─ TranscriptionService.java      [Gemini transcription]
│  │  ├─ LiveProctoringService.java     [Monitoring & violations]
│  │  └─ EmotionAnalysisService.java    [AI emotion scoring]
│  │
│  ├─ repository/
│  │  ├─ LiveSessionRepository.java
│  │  ├─ LiveRecordingRepository.java
│  │  ├─ LiveTranscriptRepository.java
│  │  └─ LiveMetricsRepository.java
│  │
│  ├─ config/
│  │  ├─ JitsiConfig.java               [Jitsi properties]
│  │  ├─ LiveKitConfig.java             [LiveKit properties]
│  │  └─ WebSocketConfig.java           [Real-time monitoring]
│  │
│  └─ websocket/
│     ├─ LiveSessionWebSocketHandler.java [Room events]
│     └─ MetricsWebSocketHandler.java     [Live metrics broadcast]
```

#### 2.5.2 Frontend Paketi Yapısı (aday-frontend-v2)

```
aday-frontend-v2/src/
├─ components/
│  └─ live-session/                  [YENİ]
│     ├─ LiveSessionContainer.vue      [Ana container (Jitsi embed)]
│     ├─ PreCallCoaching.vue           [Hazırlık ekranı]
│     ├─ CallControls.vue              [Start/stop/share buttons]
│     ├─ TranscriptViewer.vue          [Live transkript]
│     ├─ MetricsDisplay.vue            [Connection quality]
│     ├─ ProctoringWarning.vue         [İhlal bildirimleri]
│     └─ PostCallSummary.vue           [Rating, feedback]
│
├─ composables/
│  ├─ useLiveSession.js                [Session lifecycle]
│  ├─ useProctoringMonitor.js          [Violation tracking]
│  └─ useTranscriptPolling.js          [Transcript updates]
│
├─ pages/
│  └─ exam/
│     ├─ RolePlayVaka.vue              [Rol oyunu sayfası]
│     └─ GroupStudyVaka.vue            [Grup çalışması sayfası]
```

#### 2.5.3 API Endpoint'leri (aday-backend)

```
POST   /api/v1/live-session/create
       Body: {case_id, participant_type: "aday|role-actor|observer", ...}
       Response: {session_id, jitsi_url / livekit_url, token}

POST   /api/v1/live-session/{id}/start-recording
       Response: {status: "started"}

POST   /api/v1/live-session/{id}/stop-recording
       Response: {status: "stopped"}

GET    /api/v1/live-session/{id}/status
       Response: {status, duration, recording_status, transcript_status}

GET    /api/v1/live-session/{id}/transcript
       Response: [{timestamp, speaker, text_tr, text_en, emotion}, ...]

GET    /api/v1/live-session/{id}/metrics
       Response: {latency, packet_loss, bandwidth, frame_rate, ...}

GET    /api/v1/live-session/{id}/evaluation
       Response: {scores_by_capability, ai_summary, evaluator_notes}

POST   /webhooks/jitsi/recording-completed
       (Jibri → Backend callback)

POST   /webhooks/livekit/egress-completed  
       (LiveKit → Backend callback)
```

#### 2.5.4 WebSocket (Real-time metrics & monitoring)

```javascript
// Frontend
const ws = new WebSocket('ws://localhost:8080/ws/live-session/123');

ws.onmessage = (event) => {
    const metric = JSON.parse(event.data);
    // {latency: 45, packet_loss: 0.2, bandwidth: 2.5, frame_rate: 30}
    updateMetricsDisplay(metric);
    
    if (metric.violation_detected) {
        showWarning(metric.violation_type);
    }
};
```

---

### 2.6 Riskler & Belirsizlikler

| Risk | İmpakt | Açıklama | Çözüm |
|------|--------|----------|--------|
| **Jitsi stability** | YÜKSEK | Jibri recorder çökmesi, session drop | Failover mechanism, monitoring alerts |
| **Network conditions** | YÜKSEK | Poor WiFi → video freezing, packet loss | Adaptive bitrate, fallback audio-only |
| **TURN server NAT traversal** | ORTA | IPv6 / corporate firewall blokajı | Multiple TURN provider, fallback |
| **Recording file size** | ORTA | 1 saatlik HD video → 5-10 GB | Compression (VP9), S3 tiering |
| **Oracle LOB limits** | DÜŞÜK | Oracle BLOB max size 4GB * partition sayısı | Partition strategy, S3 primary |
| **Transkripsiyon latency** | ORTA | Gemini API rate limiting | Batch processing, queueing |
| **Emotion detection accuracy** | ORTA | Google Vision false positives | Human review, confidence thresholds |
| **KVKK — Recording retention** | YÜKSEK | Video silme, anonymization requirements | Automated purge jobs, encrypted storage |
| **Concurrent sessions scaling** | ORTA | 100+ aday simultaneously | K8s auto-scale, load testing |
| **Audio codec compatibility** | DÜŞÜK | Browser compatibility (Opus/AAC) | Fallback video-only |

---

### 2.7 Maliyet & Süre Tahmini

#### 2.7.1 Seçenek A: Jitsi Self-Hosted

**Tahmini Maliyet:**
- In-house: 46 × 8.000 = **368.000 TL**
- Dış kaynak: 46 × 15.000 = **690.000 TL**

**Infrastructure:**
- Jitsi sunucu (2x alta spec): ~5.000 TL/ay
- Storage (30 concurrent recordings): ~2.000 TL/ay
- Bandwidth (egress): ~3.000 TL/ay
- **Toplam altyapı:** ~10.000 TL/ay

**Timeline:** 8-10 hafta

---

#### 2.7.2 Seçenek B: LiveKit SaaS (Hızlı MVP)

**Tahmini Maliyet:**
- In-house: 18 × 8.000 = **144.000 TL**
- Dış kaynak: 18 × 15.000 = **270.000 TL**

**SaaS Subscription:**
- LiveKit: ~500-1.500 TL/ay (usage: 100-500 concurrent mins/ay)

**Timeline:** 3-4 hafta (MVP) + 2 hafta production hardening

---

## Sonuç

Bu dokümantasyon, **Dijital Vaka Aracı**'nın **Canlı Görüşme Bileşeni** açısından:

✅ **İki ana seçenek** (Jitsi self-hosted vs. LiveKit SaaS)  
✅ **Mevcut SPACE proctoring altyapısının reuse sağlayan** tasarım  
✅ **Oracle 19.30 entegrasyonu** (recording storage, session tracking)  
✅ **Real-time monitoring & AI evaluation** (Gemini transkripsiyon)  
✅ **Riskler, maliyetler, timeline** (seçenek başına)

---

## 🎯 Tavsiye

**MVP (3-4 hafta):** Seçenek B (LiveKit) — hızlı validate, SaaS ops overhead minimal  
**Production (8-10 hafta):** Seçenek A (Jitsi) — kontrol, KVKK compliance, uzun dönem

---

**Hazırlayanlar:** DVA Proje Ekibi  
**Son Güncelleme:** 2026-06-10  
**Sürüm:** 1.0 (Initial Planning)

✅ **Hazır!** Seçim yapıp development başlayabilirsiniz.

