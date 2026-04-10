# 🐦 TweetX

**TweetX** is a modern Twitter/X-style Android app built using **Jetpack Compose** and **Firebase Firestore**.
It allows users to post tweets, view a live feed, and like/unlike tweets with a clean and responsive UI.

---

## 🚀 Features

* ✍️ Post tweets in real-time
* 📰 View tweet feed
* ❤️ Like / Unlike tweets
* ⚡ Instant UI updates with Jetpack Compose
* ☁️ Firebase Firestore backend

---

## 🛠️ Tech Stack

* **Language:** Kotlin
* **UI:** Jetpack Compose
* **Backend:** Firebase Firestore
* **Architecture:** State-driven UI

---

## 📂 Project Structure

```bash
app/
├── manifests/
├── kotlin+java/com.example.twitterclone/
│   ├── ui.theme/
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   │
│   ├── FirebaseUtils.kt      # Firebase operations (CRUD)
│   ├── HomeScreen.kt        # Main screen (Login + Feed)
│   ├── MainActivity.kt      # Entry point
│   ├── Tweet.kt             # Data model
│   └── TweetCard.kt         # UI for each tweet
│
├── res/                     # Resources (colors, drawables, etc.)
└── Gradle Scripts/
```

---

## ⚙️ How It Works

* Tweets are stored in **Firebase Firestore**
* Each tweet contains:

  * `username`
  * `content`
  * `likeCount`
* Likes are handled using:

```kotlin
FieldValue.increment(1)
```

---

## ▶️ Getting Started

1. Clone the repository:

```bash
git clone https://github.com/your-username/tweetx.git
```

2. Open in Android Studio

3. Connect Firebase:

* Add `google-services.json`
* Enable Firestore database

4. Run the app 🚀

---

## 🧠 Key Concepts Used

* Jetpack Compose State Management (`remember`, `mutableStateOf`)
* Side Effects (`LaunchedEffect`)
* Firebase Firestore Integration
* LazyColumn for dynamic lists

---

## 🔥 Future Improvements

* 🔐 Firebase Authentication
* 💬 Comments & replies
* 🔔 Notifications
* 🖼️ Media upload
* ❤️ Like animations

---

## 💡 Author

**Jitesh Maurya**
Computer Science Student | Android Developer

---

⭐ If you like this project, give it a star!
