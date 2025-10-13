# 📱 Roadmap Mobile - Shiftly Pro

## 🎯 Objetivo
Transformar o Shiftly em um **aplicativo mobile completo** com PWA, IA, reconhecimento facial, geolocalização e blockchain.

---

## 📊 Status Atual

### ✅ Backend Java (80% Completo)
- ✅ API REST com Spring Boot
- ✅ Autenticação (auth-service)
- ✅ Registro de ponto (timesheet-service)
- ✅ Blockchain (blockchain-service)
- ✅ IA e análise preditiva (ai-service)
- ✅ Geolocalização (geolocation-service)
- ✅ Notificações (notification-service)
- 🚧 Reconhecimento facial (facial-recognition-service) - 53 erros

### 🚧 Frontend Mobile (0% - A Implementar)
- ❌ PWA (Progressive Web App)
- ❌ Interface responsiva
- ❌ Service Workers
- ❌ Integração com câmera
- ❌ GPS tracking
- ❌ Notificações push

---

## 🗺️ Roadmap Completo

### 🔷 Fase 1: Frontend Base (2-3 semanas)

#### 📱 1.1 - Criar PWA com React/Vue
**Tecnologias Recomendadas:**
- **React Native Web** ou **Flutter Web** (multiplataforma)
- **React** + **Vite** (PWA pura)
- **Vue 3** + **Vite**
- **Ionic** + **Angular/React** (híbrido)

**Estrutura:**
```
shiftly-mobile/
├── public/
│   ├── manifest.json          # PWA manifest
│   ├── sw.js                   # Service Worker
│   └── icons/                  # Ícones do app
├── src/
│   ├── components/
│   │   ├── Login.tsx
│   │   ├── ClockIn.tsx
│   │   ├── Dashboard.tsx
│   │   └── Camera.tsx
│   ├── services/
│   │   ├── api.ts              # Integração com backend
│   │   ├── geolocation.ts
│   │   └── camera.ts
│   ├── workers/
│   │   └── service-worker.ts   # Offline sync
│   └── App.tsx
└── package.json
```

**Funcionalidades:**
- ✅ Login/Logout
- ✅ Dashboard com estatísticas
- ✅ Registro de ponto (clock-in/clock-out)
- ✅ Histórico de pontos
- ✅ Relatórios
- ✅ Perfil do usuário

**Comandos:**
```bash
# Criar projeto com Vite + React
npm create vite@latest shiftly-mobile -- --template react-ts
cd shiftly-mobile
npm install

# Adicionar PWA
npm install vite-plugin-pwa workbox-window
npm install axios react-router-dom
npm install @mui/material @emotion/react @emotion/styled
```

---

#### 🔌 1.2 - Integração com Backend
**APIs a integrar:**

```typescript
// src/services/api.ts
import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080', // Gateway
  timeout: 10000,
});

// Autenticação
export const login = (email: string, password: string) =>
  api.post('/api/v1/auth/login', { email, password });

// Timesheet
export const clockIn = (location: Coordinates) =>
  api.post('/api/v1/timesheets/clock-in', { location });

export const clockOut = (location: Coordinates) =>
  api.post('/api/v1/timesheets/clock-out', { location });

// Blockchain
export const recordToBlockchain = (data: any) =>
  api.post('/api/v1/blockchain/record', data);

// Geolocalização
export const verifyLocation = (coordinates: Coordinates) =>
  api.post('/api/v1/location/verify', coordinates);
```

---

#### 📴 1.3 - Service Workers (Offline First)
**Implementação:**

```javascript
// public/sw.js
const CACHE_NAME = 'shiftly-v1';
const urlsToCache = [
  '/',
  '/index.html',
  '/main.js',
  '/styles.css',
  '/manifest.json'
];

// Instalar SW
self.addEventListener('install', (event) => {
  event.waitUntil(
    caches.open(CACHE_NAME)
      .then(cache => cache.addAll(urlsToCache))
  );
});

// Interceptar requests
self.addEventListener('fetch', (event) => {
  event.respondWith(
    caches.match(event.request)
      .then(response => response || fetch(event.request))
  );
});

// Sincronização em background
self.addEventListener('sync', (event) => {
  if (event.tag === 'sync-timesheets') {
    event.waitUntil(syncTimesheets());
  }
});

async function syncTimesheets() {
  const pendingData = await getFromIndexedDB('pending-timesheets');
  for (const item of pendingData) {
    await fetch('/api/v1/timesheets/clock-in', {
      method: 'POST',
      body: JSON.stringify(item)
    });
  }
}
```

**PWA Manifest:**
```json
// public/manifest.json
{
  "name": "Shiftly Pro",
  "short_name": "Shiftly",
  "description": "Sistema de Ponto Inteligente",
  "start_url": "/",
  "display": "standalone",
  "background_color": "#ffffff",
  "theme_color": "#2196f3",
  "icons": [
    {
      "src": "/icons/icon-192.png",
      "sizes": "192x192",
      "type": "image/png"
    },
    {
      "src": "/icons/icon-512.png",
      "sizes": "512x512",
      "type": "image/png"
    }
  ]
}
```

---

### 🔷 Fase 2: Reconhecimento Facial (2-3 semanas)

#### 📷 2.1 - Integração com Câmera
**Tecnologias:**
- **WebRTC** (getUserMedia)
- **face-api.js** (detecção no frontend)
- **TensorFlow.js** (ML no browser)

**Implementação:**

```typescript
// src/services/camera.ts
export async function startCamera(): Promise<MediaStream> {
  const stream = await navigator.mediaDevices.getUserMedia({
    video: {
      width: 1280,
      height: 720,
      facingMode: 'user'
    }
  });
  return stream;
}

export async function capturePhoto(video: HTMLVideoElement): Promise<Blob> {
  const canvas = document.createElement('canvas');
  canvas.width = video.videoWidth;
  canvas.height = video.videoHeight;
  
  const ctx = canvas.getContext('2d');
  ctx?.drawImage(video, 0, 0);
  
  return new Promise((resolve) => {
    canvas.toBlob((blob) => resolve(blob!), 'image/jpeg', 0.95);
  });
}
```

**Componente React:**
```tsx
// src/components/FacialRecognition.tsx
import React, { useRef, useEffect, useState } from 'react';
import * as faceapi from 'face-api.js';

export function FacialRecognition() {
  const videoRef = useRef<HTMLVideoElement>(null);
  const [detected, setDetected] = useState(false);

  useEffect(() => {
    async function loadModels() {
      await faceapi.nets.tinyFaceDetector.loadFromUri('/models');
      await faceapi.nets.faceLandmark68Net.loadFromUri('/models');
      await faceapi.nets.faceRecognitionNet.loadFromUri('/models');
    }
    loadModels();
  }, []);

  async function handleClockIn() {
    const video = videoRef.current;
    const detection = await faceapi
      .detectSingleFace(video!, new faceapi.TinyFaceDetectorOptions())
      .withFaceLandmarks()
      .withFaceDescriptor();

    if (detection) {
      const photo = await capturePhoto(video!);
      const formData = new FormData();
      formData.append('image', photo);
      
      // Enviar para backend
      const response = await fetch('http://localhost:8085/api/v1/face/verify', {
        method: 'POST',
        body: formData
      });
      
      const result = await response.json();
      if (result.verified) {
        // Registrar ponto
        await clockIn();
        setDetected(true);
      }
    }
  }

  return (
    <div>
      <video ref={videoRef} autoPlay />
      <button onClick={handleClockIn}>Registrar Ponto</button>
      {detected && <p>✅ Face verificada! Ponto registrado.</p>}
    </div>
  );
}
```

---

#### 🧠 2.2 - Completar Backend Facial Recognition
**Tarefas:**
1. Criar DTOs faltantes:
   - `FaceDetectionRequest.java`
   - `FaceDetectionResponse.java`
   - `FaceVerificationRequest.java`
   - `FaceVerificationResponse.java`
   - `FaceEnrollmentRequest.java`
   - `FaceEnrollmentResponse.java`

2. Implementar modelos:
   - `FaceTemplate.java`
   - `FaceTemplateRepository.java`

3. Criar engines:
   - `FaceDetectionEngine.java`
   - `FaceVerificationEngine.java`

**Exemplo de DTO:**
```java
// facial-recognition-service/src/main/java/com/shiftly/facial/dto/FaceDetectionRequest.java
package com.shiftly.facial.dto;

import lombok.Data;

@Data
public class FaceDetectionRequest {
    private String imageBase64;
    private Integer minFaceSize;
    private Double confidenceThreshold;
}
```

---

### 🔷 Fase 3: Geolocalização e GPS (1-2 semanas)

#### 📍 3.1 - GPS Tracking no Frontend
**Implementação:**

```typescript
// src/services/geolocation.ts
export async function getCurrentLocation(): Promise<Coordinates> {
  return new Promise((resolve, reject) => {
    if (!navigator.geolocation) {
      reject(new Error('Geolocalização não suportada'));
    }

    navigator.geolocation.getCurrentPosition(
      (position) => {
        resolve({
          latitude: position.coords.latitude,
          longitude: position.coords.longitude,
          accuracy: position.coords.accuracy,
          timestamp: Date.now()
        });
      },
      (error) => reject(error),
      {
        enableHighAccuracy: true,
        timeout: 10000,
        maximumAge: 0
      }
    );
  });
}

export async function trackLocation(callback: (coords: Coordinates) => void) {
  const watchId = navigator.geolocation.watchPosition(
    (position) => {
      callback({
        latitude: position.coords.latitude,
        longitude: position.coords.longitude,
        accuracy: position.coords.accuracy,
        timestamp: Date.now()
      });
    },
    (error) => console.error(error),
    {
      enableHighAccuracy: true,
      maximumAge: 30000,
      timeout: 27000
    }
  );
  
  return watchId;
}
```

**Componente com Mapa:**
```tsx
// src/components/LocationMap.tsx
import React, { useEffect, useState } from 'react';
import { MapContainer, TileLayer, Marker, Circle } from 'react-leaflet';

export function LocationMap() {
  const [position, setPosition] = useState<[number, number]>([0, 0]);
  const [geofence, setGeofence] = useState({ center: [0, 0], radius: 100 });

  useEffect(() => {
    async function loadLocation() {
      const coords = await getCurrentLocation();
      setPosition([coords.latitude, coords.longitude]);
      
      // Verificar geofence
      const response = await fetch('http://localhost:8086/api/v1/location/verify', {
        method: 'POST',
        body: JSON.stringify(coords)
      });
      const result = await response.json();
      
      if (!result.withinGeofence) {
        alert('⚠️ Você está fora da área permitida!');
      }
    }
    loadLocation();
  }, []);

  return (
    <MapContainer center={position} zoom={15} style={{ height: '400px' }}>
      <TileLayer url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png" />
      <Marker position={position} />
      <Circle center={geofence.center} radius={geofence.radius} />
    </MapContainer>
  );
}
```

---

### 🔷 Fase 4: Notificações Push (1 semana)

#### 🔔 4.1 - Push Notifications
**Service Worker:**

```javascript
// Push notification listener
self.addEventListener('push', (event) => {
  const data = event.data.json();
  
  const options = {
    body: data.message,
    icon: '/icons/icon-192.png',
    badge: '/icons/badge.png',
    vibrate: [200, 100, 200],
    data: {
      url: data.url
    }
  };
  
  event.waitUntil(
    self.registration.showNotification(data.title, options)
  );
});

// Click no notification
self.addEventListener('notificationclick', (event) => {
  event.notification.close();
  event.waitUntil(
    clients.openWindow(event.notification.data.url)
  );
});
```

**Subscrição:**
```typescript
// src/services/notifications.ts
export async function subscribeToNotifications() {
  const registration = await navigator.serviceWorker.ready;
  
  const subscription = await registration.pushManager.subscribe({
    userVisibleOnly: true,
    applicationServerKey: urlBase64ToUint8Array(VAPID_PUBLIC_KEY)
  });
  
  // Enviar para backend
  await fetch('http://localhost:8087/api/v1/notifications/subscribe', {
    method: 'POST',
    body: JSON.stringify(subscription)
  });
  
  return subscription;
}
```

---

### 🔷 Fase 5: Integração Blockchain (1 semana)

#### 🔗 5.1 - Frontend Blockchain
**Implementação:**

```typescript
// src/services/blockchain.ts
export async function registerToBlockchain(data: TimesheetRecord) {
  const response = await fetch('http://localhost:8082/api/v1/blockchain/record', {
    method: 'POST',
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
    body: new URLSearchParams({
      recordType: 'TIMESHEET',
      data: JSON.stringify(data),
      userId: data.userId.toString()
    })
  });
  
  const result = await response.json();
  return {
    recordId: result.recordId,
    transactionId: result.transactionId,
    hash: result.hash,
    status: result.status
  };
}

export async function verifyBlockchainRecord(recordId: string) {
  const response = await fetch(`http://localhost:8082/api/v1/blockchain/verify/${recordId}`);
  return response.json();
}
```

**Componente de Auditoria:**
```tsx
// src/components/BlockchainAudit.tsx
export function BlockchainAudit({ recordId }: { recordId: string }) {
  const [verification, setVerification] = useState<any>(null);

  useEffect(() => {
    async function verify() {
      const result = await verifyBlockchainRecord(recordId);
      setVerification(result);
    }
    verify();
  }, [recordId]);

  return (
    <div className="audit-card">
      <h3>🔗 Verificação Blockchain</h3>
      {verification && (
        <>
          <p>✅ Status: {verification.verificationResult}</p>
          <p>🔒 Hash: {verification.hash}</p>
          <p>📅 Timestamp: {verification.timestamp}</p>
          <p>🆔 Record ID: {verification.recordId}</p>
        </>
      )}
    </div>
  );
}
```

---

## 🛠️ Stack Tecnológico Recomendado

### Frontend Mobile:
```json
{
  "dependencies": {
    "react": "^18.2.0",
    "react-dom": "^18.2.0",
    "react-router-dom": "^6.20.0",
    "axios": "^1.6.0",
    "face-api.js": "^0.22.2",
    "@tensorflow/tfjs": "^4.13.0",
    "leaflet": "^1.9.4",
    "react-leaflet": "^4.2.1",
    "workbox-window": "^7.0.0",
    "@mui/material": "^5.14.0",
    "pwa-asset-generator": "^6.3.0"
  },
  "devDependencies": {
    "vite": "^5.0.0",
    "vite-plugin-pwa": "^0.17.0",
    "@vitejs/plugin-react": "^4.2.0",
    "typescript": "^5.3.0"
  }
}
```

### Backend (Já implementado):
- ✅ Java 17
- ✅ Spring Boot 3.2.0
- ✅ PostgreSQL 15
- ✅ Redis 7
- ✅ Docker

---

## 📋 Checklist de Implementação

### Frontend Base:
- [ ] Criar projeto React/Vite
- [ ] Configurar PWA (manifest + SW)
- [ ] Implementar telas principais
- [ ] Integrar com APIs backend
- [ ] Adicionar offline support
- [ ] Implementar sincronização

### Reconhecimento Facial:
- [ ] Completar backend (53 erros)
- [ ] Integrar WebRTC
- [ ] Adicionar face-api.js
- [ ] Implementar captura de foto
- [ ] Criar fluxo de verificação
- [ ] Testar detecção de vida

### Geolocalização:
- [ ] Integrar GPS do dispositivo
- [ ] Adicionar mapa (Leaflet)
- [ ] Implementar geofencing
- [ ] Validar localização no clock-in
- [ ] Tracking contínuo (opcional)

### Notificações:
- [ ] Configurar Service Worker
- [ ] Implementar Push API
- [ ] Integrar com Firebase (opcional)
- [ ] Subscrição do usuário
- [ ] Envio de notificações

### Blockchain:
- [ ] Integrar frontend com API
- [ ] Exibir hash do registro
- [ ] Tela de auditoria
- [ ] Verificação de integridade

---

## 🎯 Cronograma Estimado

| Fase | Duração | Prioridade |
|------|---------|-----------|
| Frontend Base (PWA) | 2-3 semanas | 🔴 Alta |
| Integração APIs | 1 semana | 🔴 Alta |
| Reconhecimento Facial | 2-3 semanas | 🟡 Média |
| Geolocalização | 1-2 semanas | 🟡 Média |
| Notificações Push | 1 semana | 🟢 Baixa |
| Blockchain Frontend | 1 semana | 🟢 Baixa |
| **TOTAL** | **8-11 semanas** | |

---

## 📱 Estrutura de Diretórios Final

```
SHIFTLY/
├── backend/                    # ✅ Já implementado
│   ├── auth-service/
│   ├── blockchain-service/
│   ├── timesheet-service/
│   ├── ai-service/
│   ├── geolocation-service/
│   ├── facial-recognition-service/
│   ├── notification-service/
│   └── reports-service/
│
├── mobile/                     # 🆕 A criar
│   ├── public/
│   │   ├── manifest.json
│   │   ├── sw.js
│   │   └── icons/
│   ├── src/
│   │   ├── components/
│   │   │   ├── Login/
│   │   │   ├── Dashboard/
│   │   │   ├── ClockIn/
│   │   │   ├── FacialRecognition/
│   │   │   ├── LocationMap/
│   │   │   └── BlockchainAudit/
│   │   ├── services/
│   │   │   ├── api.ts
│   │   │   ├── camera.ts
│   │   │   ├── geolocation.ts
│   │   │   ├── blockchain.ts
│   │   │   └── notifications.ts
│   │   ├── hooks/
│   │   ├── pages/
│   │   └── App.tsx
│   ├── package.json
│   └── vite.config.ts
│
└── docs/                       # ✅ Já criados
    ├── README.md
    ├── QUICK_START.md
    ├── GUIA_EXECUCAO.md
    ├── COMO_TESTAR_API.md
    └── ROADMAP_MOBILE.md       # Este arquivo
```

---

## 🚀 Como Começar

### 1. Criar projeto mobile:
```bash
# Na raiz do SHIFTLY
npm create vite@latest mobile -- --template react-ts
cd mobile
npm install

# Adicionar dependências PWA
npm install vite-plugin-pwa workbox-window
npm install axios react-router-dom @mui/material @emotion/react
npm install face-api.js leaflet react-leaflet
```

### 2. Configurar PWA:
```typescript
// mobile/vite.config.ts
import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import { VitePWA } from 'vite-plugin-pwa'

export default defineConfig({
  plugins: [
    react(),
    VitePWA({
      registerType: 'autoUpdate',
      manifest: {
        name: 'Shiftly Pro',
        short_name: 'Shiftly',
        theme_color: '#2196f3',
        icons: [
          {
            src: '/icons/icon-192.png',
            sizes: '192x192',
            type: 'image/png'
          }
        ]
      }
    })
  ]
})
```

### 3. Executar:
```bash
npm run dev
```

---

## 📚 Recursos Úteis

### Documentação:
- **PWA**: https://web.dev/progressive-web-apps/
- **face-api.js**: https://github.com/justadudewhohacks/face-api.js
- **Geolocation API**: https://developer.mozilla.org/en-US/docs/Web/API/Geolocation_API
- **Push API**: https://developer.mozilla.org/en-US/docs/Web/API/Push_API
- **Service Workers**: https://developer.mozilla.org/en-US/docs/Web/API/Service_Worker_API

### Tutoriais:
- **React PWA**: https://vite-pwa-org.netlify.app/
- **WebRTC Camera**: https://developer.mozilla.org/en-US/docs/Web/API/MediaDevices/getUserMedia
- **Leaflet Maps**: https://react-leaflet.js.org/

---

## 🎉 Conclusão

O **backend está 80% pronto**! Agora precisamos criar o **frontend mobile** com todas as funcionalidades listadas.

### Próximos Passos Imediatos:
1. ✅ Criar projeto mobile (React + Vite)
2. ✅ Configurar PWA básico
3. ✅ Implementar tela de login
4. ✅ Integrar com auth-service
5. ✅ Criar tela de clock-in
6. ✅ Adicionar câmera e GPS

**Quer que eu crie o projeto mobile agora? Posso gerar a estrutura inicial com os componentes principais!**







