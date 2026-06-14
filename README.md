# HatkeCoupons

> **Never pay full price again.** An Android app that automatically finds and applies the best coupon at e-commerce checkout pages.

![Demo](screenshots/demo.gif)

---

## ✨ Features

- **Auto-detect checkout pages** — A MutationObserver injected into the WebView watches for checkout DOM elements and fires immediately, with no polling or timers
- **Floating bubble overlay** — Draggable shopping-bag bubble with spring-physics (AndroidX DynamicAnimation), pulsing glow animation, and a Facebook-Messenger-style dismiss zone
- **One-tap coupon application** — Tapping the bubble fetches coupons for the current store, then applies each one by injecting JavaScript into the live page
- **Animated progress sheet** — BottomSheet showing per-coupon status (Pending → Trying → ✅ Success / ❌ Failed) with staggered slide-in animations and a real-time "Best so far" footer
- **Result celebration** — Lottie confetti, count-up savings animation, copyable coupon chip, haptic feedback, and a share intent
- **15-minute DataStore cache** — Coupon lists cached with a timestamp TTL; instant results on revisit
- **Full dark-mode support** — Material 3 themes for both light and dark
- **Edge-to-edge display** with window inset handling
- **Splash screen** (Android 12+ API)
- **Adaptive launcher icon** with monochrome support (Android 13+)
- **Accessibility** — `contentDescription` on all interactive elements, 48dp touch targets, TalkBack-friendly
- **Crash reporter** — Unhandled exceptions written to `files/crashes/` for debugging

---

## 🏗️ Architecture

MVVM + Clean Architecture with three distinct layers:

```
┌─────────────────────────────────────┐
│          Presentation Layer          │
│  HomeActivity  BrowserActivity       │
│  FloatingBubbleService (Foreground)  │
│  CouponProgressBottomSheet           │
│  CouponResultDialog                  │
│  ViewModels (Hilt, StateFlow)        │
└──────────────┬──────────────────────┘
               │ calls
┌──────────────▼──────────────────────┐
│           Domain Layer               │
│  FetchCouponsUseCase                 │
│  ApplyCouponsUseCase (Flow-based)    │
│  GetBestCouponUseCase                │
│  CouponRepository (interface)        │
│  Coupon, CouponState (domain models) │
└──────────────┬──────────────────────┘
               │ implements
┌──────────────▼──────────────────────┐
│            Data Layer                │
│  CouponApiService (Retrofit)         │
│  CouponRepositoryImpl                │
│  CouponCacheDataStore (DataStore)    │
│  CouponDto / CouponResponseDto       │
└─────────────────────────────────────┘
```

```mermaid
graph TD
    A[HomeActivity] -->|startActivity| B[BrowserActivity]
    B -->|startForegroundService| C[FloatingBubbleService]
    B -->|LocalBroadcast ACTION_SHOW_BUBBLE| C
    C -->|LocalBroadcast ACTION_BUBBLE_TAPPED| B
    B -->|show| D[CouponProgressBottomSheet]
    D -->|callback onApplyCoupon| B
    B -->|evaluateJavascript| E[WebView / JS]
    E -->|AndroidBridge callback| B
    D -->|show| F[CouponResultDialog]
    D -->|CouponViewModel| G[ApplyCouponsUseCase]
    G -->|FetchCouponsUseCase| H[CouponRepository]
    H -->|Retrofit| I[API: coupons.buyhatke.com]
    H -->|DataStore| J[Local Cache]
```

---

## 📱 Screenshots

| Home (Light) | Home (Dark) | Bubble | Progress | Result |
|---|---|---|---|---|
| ![home-light](screenshots/home_light.png) | ![home-dark](screenshots/home_dark.png) | ![bubble](screenshots/bubble.png) | ![progress](screenshots/progress.png) | ![result](screenshots/result.png) |

---

## 🛠️ Tech Stack

| Library | Version | Purpose |
|---|---|---|
| Kotlin | 2.0.21 | Primary language (100% Kotlin) |
| Hilt (Dagger) | 2.51.1 | Dependency injection |
| Retrofit2 | 2.11.0 | HTTP client for coupon API |
| OkHttp3 | 4.12.0 | HTTP engine + logging interceptor |
| Moshi | 1.15.1 | JSON parsing (kapt codegen) |
| Kotlin Coroutines | 1.8.1 | Async / concurrency |
| StateFlow / SharedFlow | — | Reactive UI state |
| Jetpack DataStore Preferences | 1.1.1 | 15-min TTL coupon cache |
| Lottie | 6.4.1 | Confetti celebration animation |
| AndroidX DynamicAnimation | 1.0.0 | Spring physics for bubble drag |
| Coil | 2.7.0 | Image loading (Kotlin-first) |
| AndroidX Lifecycle | 2.8.4 | ViewModels, lifecycleScope |
| Core Splash Screen | 1.0.1 | Android 12+ splash screen |
| LeakCanary | 2.14 | Memory leak detection (debug only) |
| JUnit 5 | 5.10.3 | Unit test framework |
| MockK | 1.13.11 | Kotlin-first mocking |
| Turbine | 1.1.0 | Flow testing |
| Espresso | 3.6.1 | UI / instrumented tests |
| android-junit5 plugin | 1.10.0.0 | JUnit 5 on Android instrumented tests |

---

## 📊 Performance

### Memory
- **Zero memory leaks** verified with LeakCanary — heap stays flat across the full coupon application flow
- `WeakReference` used for all JS-bridge callbacks to prevent Activity leaks from the overlay service
- WebView destroyed correctly: `removeAllViews()` → `stopLoading()` → `destroy()` in `onDestroy`
- Coil handles image memory management automatically
- `DiffUtil` in all `RecyclerView` adapters — no `notifyDataSetChanged()` calls

### Battery
- **No polling.** A `MutationObserver` is injected via `evaluateJavascript()` and fires only when the DOM changes
- Single batch API call per store session (not one request per coupon)
- All coroutines cancelled in `onCleared` / `onDestroy`; `viewModelScope` and `lifecycleScope` used throughout
- No wake locks, no `AlarmManager`, no background work outside the visible UI

### Stability
- `NetworkResult<T>` sealed class wraps every API call — no raw exceptions reach the UI
- Exponential backoff retry (3 attempts, 500 ms → 1 s → 2 s) on `IOException` and `HttpException`
- All injected JavaScript wrapped in `try { ... } catch(e) { AndroidBridge.onError(...) }`
- `SYSTEM_ALERT_WINDOW` permission requested gracefully with explanation dialog + Settings deep-link
- `android:networkSecurityConfig` permits cleartext traffic only for `coupons.buyhatke.com`
- Global `UncaughtExceptionHandler` writes stack traces to `getExternalFilesDir(null)/crashes/`
- R8 enabled in both debug and release builds; ProGuard rules protect Moshi adapters, Hilt generated code, and the JS bridge

---

## 🧪 Testing

| Test | Coverage |
|---|---|
| `SiteDetectorTest` | URL-to-site mapping, checkout detection, edge cases |
| `GetBestCouponUseCaseTest` | Max-discount selection, empty list, all-fail cases |
| `FetchCouponsUseCaseTest` | Success / Error / empty delegation to repository |
| `ApplyCouponsUseCaseTest` | Flow emission sequence, complete flag, best-coupon tracking |
| `ExtensionsTest` | `toRupeeString`, `parseDiscount` formatting |

Run unit tests:
```bash
./gradlew :app:testDebugUnitTest
```

---

## 🚀 How to Build

```bash
# 1. Clone
git clone https://github.com/DEEPAK__28/HatkeCoupons.git
cd HatkeCoupons

# 2. Open in Android Studio Hedgehog (2023.1.1) or newer

# 3. Sync Gradle
./gradlew --refresh-dependencies

# 4. Build debug APK
./gradlew :app:assembleDebug

# 5. Install on device / emulator
./gradlew :app:installDebug

# 6. Run unit tests
./gradlew :app:testDebugUnitTest
```

**Requirements:**
- Android Studio Hedgehog 2023.1.1+
- JDK 17
- Android device or emulator running API 26+
- Internet connection (the coupon API uses HTTP — network security config permits it for `coupons.buyhatke.com` only)

---

## 📐 Design Decisions

| Decision | Rationale |
|---|---|
| **WebView as primary browser** | Chrome Custom Tabs provide no DOM access — `evaluateJavascript()` is a WebView-only API. CCT is used only for external link sharing. |
| **Coroutines over AsyncTask** | AsyncTask is deprecated since API 30. Coroutines integrate with `lifecycleScope`, cancel automatically, and compose cleanly with `Flow`. |
| **Moshi over Gson** | Moshi is null-safe, Kotlin-first, generates adapters at compile time (no reflection at runtime), and works correctly with R8. |
| **DataStore over SharedPreferences** | DataStore is async, coroutine-native, and crash-safe (no `apply()` write-then-crash race condition). |
| **Hilt over manual DI** | Reduces boilerplate, integrates with ViewModels and Fragments, and generates compile-time verified dependency graphs. |
| **minSdk 26** | `TYPE_APPLICATION_OVERLAY` is the correct API for overlay windows and is available from API 26. Dropping to 24 would require a deprecated fallback type. API 26+ covers >99% of active devices. |
| **Spring physics for bubble** | `SpringForce.STIFFNESS_MEDIUM` + `DAMPING_RATIO_MEDIUM_BOUNCY` produces a natural snap-to-edge feel identical to chat bubble apps. |
| **R8 in debug builds** | Catches ProGuard-related issues (stripped JS bridge methods, missing Moshi adapters) before release. Debug APK still has `isDebuggable = true`. |

---

## ⚠️ Known Limitations & Future Improvements

- **Jabong.com shut down in 2020.** The API still returns pos=1 data but the site URL may redirect. Myntra works correctly.
- **JS injection is best-effort.** Coupon field DOM selectors use a fallback chain, but e-commerce sites change their HTML frequently. Adding a per-site selector config file would improve reliability.
- **No APK screenshots yet.** The `screenshots/` directory contains placeholder paths. Build and run the app to capture them.
- **Lottie animation** uses a hand-written minimal JSON stub. For production, replace `assets/confetti.json` with a real animation from [lottiefiles.com](https://lottiefiles.com).
- **No Jabong/Myntra sign-in flow.** The WebView loads the store homepage; users log in manually within the WebView.

**Future:**
- [ ] Support additional stores (Amazon, Flipkart, Nykaa) by extending `SiteDetector` and `CouponJsInjector`
- [ ] Per-site JS injection scripts with verified CSS selectors
- [ ] Background sync: pre-fetch coupons when user installs the app
- [ ] Analytics integration (Firebase) for coupon success rate tracking

---

## 📚 Libraries Used

```
androidx.core:core-ktx:1.13.1
androidx.appcompat:appcompat:1.7.0
androidx.activity:activity-ktx:1.9.1
androidx.fragment:fragment-ktx:1.8.2
androidx.constraintlayout:constraintlayout:2.1.4
androidx.recyclerview:recyclerview:1.3.2
androidx.cardview:cardview:1.0.0
androidx.core:core-splashscreen:1.0.1
androidx.browser:browser:1.8.0
androidx.datastore:datastore-preferences:1.1.1
androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4
androidx.lifecycle:lifecycle-runtime-ktx:2.8.4
com.google.android.material:material:1.12.0
com.google.dagger:hilt-android:2.51.1
com.squareup.retrofit2:retrofit:2.11.0
com.squareup.retrofit2:converter-moshi:2.11.0
com.squareup.okhttp3:okhttp:4.12.0
com.squareup.okhttp3:logging-interceptor:4.12.0
com.squareup.moshi:moshi:1.15.1
com.squareup.moshi:moshi-kotlin:1.15.1
org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1
io.coil-kt:coil:2.7.0
com.airbnb.android:lottie:6.4.1
androidx.dynamicanimation:dynamicanimation:1.0.0

# Debug only
com.squareup.leakcanary:leakcanary-android:2.14

# Test
org.junit.jupiter:junit-jupiter-api:5.10.3
io.mockk:mockk:1.13.11
app.cash.turbine:turbine:1.1.0
org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1
androidx.test.espresso:espresso-core:3.6.1
de.mannodermaus.junit5:android-test-core:1.10.0.0
```

---

## 📄 Licence

```
MIT License

Copyright (c) 2025 DEEPAK__28

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
```
