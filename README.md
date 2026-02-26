# مياه RO - تطبيق توصيل الماء 💧

تطبيق عراقي لتوصيل الماء النقي يربط بين الزبائن وبائعي الماء المتجولين وشركات التوصيل.

## هيكل المشروع

```
RO/
├── ro-backend/          # Spring Boot REST API (JDK 21)
└── ro-android/          # Kotlin Android App (Jetpack Compose)
```

## المتطلبات

### Backend
- **JDK 21**
- **Maven 3.9+**
- **PostgreSQL 15+**
- **Firebase Service Account** (ملف JSON)

### Android
- **Android Studio Hedgehog+**
- **JDK 17**
- **Firebase Project** (google-services.json)

## إعداد Backend

1. **إنشاء قاعدة البيانات:**
```sql
CREATE DATABASE ro_water;
```

2. **إعداد Firebase:**
   - أنشئ مشروع Firebase من [Firebase Console](https://console.firebase.google.com)
   - فعّل Phone Authentication
   - فعّل Realtime Database
   - فعّل Cloud Messaging
   - حمّل ملف Service Account JSON وضعه في:
     `ro-backend/src/main/resources/firebase-service-account.json`

3. **تعديل الإعدادات:**
   - عدّل `ro-backend/src/main/resources/application.yml`
   - غيّر إعدادات PostgreSQL (username, password)
   - غيّر Firebase Database URL

4. **تشغيل السيرفر:**
```bash
cd ro-backend
mvn spring-boot:run
```

## إعداد Android

1. **Firebase:**
   - حمّل `google-services.json` من Firebase Console
   - ضعه في: `ro-android/app/google-services.json`

2. **تعديل عنوان السيرفر:**
   - عدّل `BASE_URL` في `di/AppModule.kt`
   - للمحاكي: `http://10.0.2.2:8080/`
   - للجهاز الحقيقي: `http://YOUR_SERVER_IP:8080/`

3. **بناء وتشغيل:**
   - افتح المشروع في Android Studio
   - File → Sync Project with Gradle Files
   - Run → Run 'app'

## الواجهات البرمجية (REST API)

### المصادقة
| Method | Endpoint | الوصف |
|--------|----------|-------|
| POST | `/api/auth/register` | تسجيل مستخدم جديد |
| GET | `/api/auth/check-phone/{phone}` | التحقق من رقم الهاتف |
| GET | `/api/auth/login/{firebaseUid}` | تسجيل الدخول |

### المستخدمين
| Method | Endpoint | الوصف |
|--------|----------|-------|
| GET | `/api/users/me` | الملف الشخصي |
| PUT | `/api/users/me` | تحديث الملف الشخصي |
| PUT | `/api/users/me/location` | تحديث الموقع |

### البائعين
| Method | Endpoint | الوصف |
|--------|----------|-------|
| POST | `/api/vendors/register` | تسجيل كبائع |
| GET | `/api/vendors/online` | البائعون المتصلون |
| GET | `/api/vendors/nearby` | البائعون القريبون |
| PUT | `/api/vendors/toggle-online` | تبديل الاتصال |
| PUT | `/api/vendors/location` | تحديث موقع البائع |

### الطلبات
| Method | Endpoint | الوصف |
|--------|----------|-------|
| POST | `/api/orders` | إنشاء طلب |
| PUT | `/api/orders/{id}/accept` | قبول طلب |
| PUT | `/api/orders/{id}/status` | تحديث حالة الطلب |
| PUT | `/api/orders/{id}/cancel` | إلغاء طلب |
| GET | `/api/orders/my-orders` | طلباتي |
| GET | `/api/orders/vendor-orders` | طلبات البائع |

### التقييمات
| Method | Endpoint | الوصف |
|--------|----------|-------|
| POST | `/api/ratings` | إضافة تقييم |
| GET | `/api/ratings/user/{userId}` | تقييمات المستخدم |

## التقنيات المستخدمة

| المكون | التقنية |
|--------|---------|
| Backend | Spring Boot 3.2, JDK 21, PostgreSQL |
| Android | Kotlin, Jetpack Compose, Material 3 |
| Auth | Firebase Phone Authentication |
| Maps | OpenStreetMap (osmdroid) - خرائط عربية |
| Notifications | Firebase Cloud Messaging |
| Real-time | Firebase Realtime Database |
| DI | Hilt (Android), Spring DI (Backend) |
| API Client | Retrofit + OkHttp |
| Architecture | MVVM + Clean Architecture |
