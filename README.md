# 📻 Point Radio

A beautiful, lightweight Android app for streaming Greek internet radio from Point-Radio — Thessaloniki's best internet radio station.

<p align="center">
Sponsored an supported from <a href="https://www.green-solar.net/">GREEN SOLAR</a>  —  <a href="https://www.green-solar.gr/">eShop</a>
</p>

<p align="center">
<img width="640" height="640" alt="point-radio" src="https://github.com/user-attachments/assets/2acce535-c434-4e6e-aeb9-c39c81b87078" />
</p>

<p align="center">
Website :  <a href="https://www.green-solar.net/">https://www.green-solar.net/</a></br>
eShop : <a href="https://www.green-solar.gr/">https://www.green-solar.gr/</a>
</p>

---

## ✨ Features

- 🎵 **3 Live Radio Streams** — Switch between streams with a single tap
- 🎨 **Immersive UI** — Full-screen background with dark gradient overlay and Material 3 design
- 🔊 **Background Playback** — Music keeps playing when you leave the app, with notification controls
- 🎬 **Smooth Animations** — Staggered entrance effects, button press feedback, and a pulsing "now playing" indicator
- 🔄 **Auto-Reconnect** — Automatically reconnects if the stream drops
- 🎧 **Audio Focus** — Pauses for phone calls, navigation, and other audio interruptions
- ⚡ **Lightweight** — Only ~9 MB APK size, fast startup

---

## 📲 How to Install

### From APK
1. Download `point-radio.apk` from the [APK folder](apk/)
2. Transfer it to your Android device
3. Open the file and tap **Install** (you may need to enable "Install from unknown sources")

### Build from Source
1. Clone this repository
2. Open the project in **Android Studio**
3. Click **Run ▶** to build and install on your device

---

## 🎯 How to Use

1. **Open the app** — You'll see the welcome screen with the background image
2. **Tap a stream button** — Choose from **Stream 1** (green), **Stream 2** (purple), or **Stream 3** (red)
3. **Enjoy the music!** — The status indicator will show "▶ Αναπαραγωγή…" when playing
4. **Switch streams** — Tap a different button to change streams
5. **Stop playback** — Tap the **Stop** button below the status indicator
6. **Background listening** — Press the Home button; music continues with a notification

---

## 🛠 Tech Stack

| Technology | Purpose |
|---|---|
| **Kotlin** | Primary language |
| **Media3 ExoPlayer** | Audio streaming engine |
| **MediaSessionService** | Background playback + notification |
| **Material 3** | Modern UI components |
| **Android API 24+** | Minimum supported version |

---

## 📂 Project Structure

```
point-radio/
├── app/src/main/
│   ├── java/com/pointradio/app/
│   │   ├── MainActivity.kt      # UI + stream controls
│   │   └── RadioService.kt      # Background playback service
│   ├── res/
│   │   ├── layout/              # XML layouts
│   │   ├── drawable/            # Icons, buttons, animations
│   │   ├── drawable-nodpi/      # Background image
│   │   └── values/              # Strings, colors, themes
│   └── AndroidManifest.xml
├── build.gradle.kts
├── settings.gradle.kts
└── gradle/
```

---

## 📡 Stream URLs

| Stream | URL |
|---|---|
| Stream 1 | `https://radio.streamings.gr/proxy/radioepafi?mp=/stream` |
| Stream 2 | `https://radio.streamings.gr/proxy/radioepafi?mp=/stream2` |
| Stream 3 | `https://radio.streamings.gr/proxy/radioepafi?mp=/stream3` |

---

## 📄 License

This project is proprietary software. © 2026 [GREEN SOLAR](https://www.green-solar.gr/). All rights reserved.

---

---

# 📻 Point Radio (Ελληνικά)

Μια όμορφη, ελαφριά εφαρμογή Android για streaming ελληνικού ίντερνετ ραδιοφώνου από το Point-Radio — Το καλύτερο ιντερνετικό ραδιόφωνο Θεσσαλονίκης.

<p align="center">
Χορηγός και υποστηρικτής <a href="https://www.green-solar.net/">GREEN SOLAR</a>  —  <a href="https://www.green-solar.gr/">eShop</a>
</p>

---

## ✨ Χαρακτηριστικά

- 🎵 **3 Ζωντανά Ραδιοφωνικά Κανάλια** — Αλλαγή καναλιού με ένα πάτημα
- 🎨 **Πλήρης οθόνη** — Εντυπωσιακό σχεδιαστικό με Material 3
- 🔊 **Αναπαραγωγή στο παρασκήνιο** — Η μουσική συνεχίζει όταν κλείσετε την εφαρμογή, με ειδοποίηση
- 🎬 **Ομαλές κινήσεις** — Εφέ εισόδου, ανάδραση κουμπιών και ένδειξη "τώρα παίζει"
- 🔄 **Αυτόματη επανασύνδεση** — Επανασυνδέεται αυτόματα αν χαθεί το σήμα
- 🎧 **Διαχείριση ήχου** — Παύση για κλήσεις, πλοήγηση κ.λπ.
- ⚡ **Ελαφριά** — Μόλις ~9 MB, γρήγορη εκκίνηση

---

## 📲 Πώς να εγκαταστήσετε

1. Κατεβάστε το `point-radio.apk` από τον [φάκελο APK](apk/)
2. Μεταφέρετέ το στο Android κινητό σας
3. Ανοίξτε το αρχείο και πατήστε **Εγκατάσταση**

---

## 🎯 Πώς να χρησιμοποιήσετε

1. **Ανοίξτε την εφαρμογή** — Θα δείτε την οθόνη καλωσορίσματος
2. **Πατήστε ένα κανάλι** — Επιλέξτε **Stream 1** (πράσινο), **Stream 2** (μωβ) ή **Stream 3** (κόκκινο)
3. **Απολαύστε τη μουσική!** — Η ένδειξη θα δείξει "▶ Αναπαραγωγή…"
4. **Αλλαγή καναλιού** — Πατήστε διαφορετικό κουμπί
5. **Σταμάτημα** — Πατήστε το κουμπί **Σταμάτημα**
6. **Ακρόαση στο παρασκήνιο** — Πατήστε Home· η μουσική συνεχίζει με ειδοποίηση

---

<p align="center">
  Made with ❤️ in Thessaloniki, Greece<br/>
  <a href="https://www.green-solar.gr/">GREEN SOLAR</a>
</p>

Download and unzip it to your mobile then install the .apk file : [point-radio.apk.zip](https://github.com/user-attachments/files/26288266/point-radio.apk.zip)
