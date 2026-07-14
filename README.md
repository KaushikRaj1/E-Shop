# 🛒 E-Shop

A modern Android E-Commerce application built using Kotlin, Jetpack Compose, Firebase, and Razorpay.

This project demonstrates modern Android development practices including authentication, product browsing, cart management, wishlist, and secure online payments.

## ✨ Features

- 🔐 User Authentication (Firebase Authentication)
- 🛍️ Browse Products by Categories
- 🔍 Search Products
- ❤️ Wishlist Management
- 🛒 Shopping Cart
- 💳 Secure Online Payments using Razorpay
- 👤 User Profile
- 📦 Product Details Screen
- 🚀 Modern UI built with Jetpack Compose


## 📸 Screenshots

| Splash | Login | Sign Up |
|:-------:|:-----:|:-------:|
| <img src="screenshots/splash.jpeg" width="220"/> | <img src="screenshots/login.jpeg" width="220"/> | <img src="screenshots/signup.jpeg" width="220"/> |

| Home | Search | Product |
|:----:|:------:|:-------:|
| <img src="screenshots/home.jpeg" width="220"/> | <img src="screenshots/search.jpeg" width="220"/> | <img src="screenshots/product.jpeg" width="220"/> |

| Product Details | Cart | Favorite |
|:---------------:|:----:|:---------:|
| <img src="screenshots/productdetails.jpeg" width="220"/> | <img src="screenshots/cart.jpeg" width="220"/> | <img src="screenshots/favorite.jpeg" width="220"/> |

| Checkout | Payment | Profile |
|:--------:|:-------:|:-------:|
| <img src="screenshots/checkout.jpeg" width="220"/> | <img src="screenshots/payment.jpeg" width="220"/> | <img src="screenshots/profile.jpeg" width="220"/> |
---

## 🛠 Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Architecture:** MVVM
- **Backend:** Firebase
- **Authentication:** Firebase Authentication
- **Database:** Cloud Firestore
- **Navigation:** Navigation Compose
- **Image Loading:** Coil
- **Payment Gateway:** Razorpay
- **State Management:** ViewModel & StateFlow

## 🏗️ Architecture

The application follows the **MVVM (Model–View–ViewModel)** architecture, ensuring a clear separation of concerns and making the codebase easier to maintain and scale.

```text
┌──────────────────────┐
│  UI (Jetpack Compose)│
└──────────┬───────────┘
           │
           ▼
┌──────────────────────┐
│      ViewModel       │
└──────────┬───────────┘
           │
           ▼
┌──────────────────────┐
│      Repository      │
└──────────┬───────────┘
           │
           ▼
┌────────────────────────────────────────┐
│ Firebase Authentication & Firestore    │
└────────────────────────────────────────┘
```

### Architecture Flow

- **UI (Jetpack Compose):** Displays the interface and handles user interactions.
- **ViewModel:** Holds UI state and contains business logic.
- **Repository:** Serves as the single source of truth by coordinating data operations.
- **Firebase Services:** Manages user authentication and stores application data using Cloud Firestore.

## 📂 Project Structure
```
app
│
├── data
├── model
├── repository
├── ui
│   ├── screens
│   ├── components
│   └── theme
├── navigation
├── viewmodel
└── utils
```


## 🚀 Getting Started
### Prerequisites

- Android Studio (Latest Version)
- JDK 17+
- Firebase Project
- Razorpay Test Keys

### Installation

1. Clone the repository

```bash
git clone https://github.com/KaushikRaj1/E-Shop.git
```

2. Open the project in Android Studio.

3. Add your Firebase configuration file:

```
app/google-services.json
```

4. Add your Razorpay Test Key.

5. Sync Gradle and run the application.

---

## 📦 Dependencies

- Jetpack Compose
- Firebase Authentication
- Cloud Firestore
- Navigation Compose
- Coil
- Razorpay SDK


## 🎯 Future Improvements

- ⭐ Product Ratings & Reviews
- 📦 Order History
- 🚚 Order Tracking
- 🔔 Push Notifications
- 🎟 Coupons & Offers
- 🌙 Dark Mode
- ❤️ Improved Wishlist Experience

## 👨‍💻 Author

**Kaushik Raj**

- GitHub: https://github.com/KaushikRaj1
- LinkedIn: https://linkedin.com/in/kaushik271