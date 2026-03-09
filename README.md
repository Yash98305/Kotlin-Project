# Product Manager App

**Kotlin + Jetpack Compose Mini Project**

## Overview

The **Product Manager App** is a simple Android application built using **Kotlin** and **Jetpack Compose** that demonstrates modern Android development concepts such as **MVVM architecture, REST API integration, state management, navigation, and UI design using Compose**.

The application allows users to **view a list of products, add new products, view product details, and fetch products from a remote API**. It is designed as a learning project to practice **Android fundamentals and modern development practices**.

---

# Features

### Product Management

* View a list of products
* Add a new product using a form
* View detailed product information
* Delete or manage products locally

### API Integration

* Fetch product data from a REST API
* Parse JSON response into Kotlin objects
* Display API data in Jetpack Compose UI

### Navigation

The app contains multiple screens:

* **Product List Screen**
* **Add Product Screen**
* **Product Detail Screen**

Navigation between screens is implemented using **Jetpack Compose Navigation**.

### UI Design

The UI is built entirely using **Jetpack Compose** with:

* `Column`
* `Row`
* `Box`
* `LazyColumn`

Modifiers used:

* `padding`
* `fillMaxWidth`
* `size`
* `clickable`

Images are loaded from the internet using **Coil**.

### State Management

The app uses:

* `remember`
* `mutableStateOf`
* `mutableStateListOf`

for managing UI state and updating the interface dynamically.

### Background Processing

Network requests are handled using **Kotlin Coroutines** with:

```
viewModelScope.launch
```

This ensures that API calls run in the background without blocking the UI.

---

# Technologies Used

* **Kotlin**
* **Jetpack Compose**
* **MVVM Architecture**
* **Retrofit (REST API)**
* **Coil (Image Loading)**
* **Kotlin Coroutines**
* **Navigation Compose**

---

# Project Architecture

The project follows a **clean MVVM architecture**:

```
UI (Compose Screens)
        ↓
ViewModel
        ↓
Repository
        ↓
Retrofit API
```

This structure helps separate **UI logic, business logic, and data handling**.

---

# Project Structure

```
productapp
│
├── data
│   ├── api
│   │   ├── ApiService.kt
│   │   └── RetrofitInstance.kt
│   │
│   ├── model
│   │   └── Product.kt
│   │
│   └── repository
│       └── ProductRepository.kt
│
├── navigation
│   └── NavGraph.kt
│
├── ui
│   └── screens
│       ├── ProductListScreen.kt
│       ├── ProductDetailScreen.kt
│       └── AddProductScreen.kt
│
├── viewmodel
│   └── ProductViewModel.kt
│
└── MainActivity.kt
```

---

# API Used

The application fetches product data from:

```
https://fakestoreapi.com/products
```

This API provides sample product data including:

* product title
* price
* description
* image

---

# Dependencies

Main dependencies used in the project:

```
Jetpack Compose
Navigation Compose
Retrofit
Gson Converter
Coil
Kotlin Coroutines
Lifecycle ViewModel
```

Example Gradle dependencies:

```
implementation "androidx.navigation:navigation-compose:2.7.7"
implementation "io.coil-kt:coil-compose:2.5.0"
implementation "com.squareup.retrofit2:retrofit:2.9.0"
implementation "com.squareup.retrofit2:converter-gson:2.9.0"
implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3"
implementation "androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0"
```

---

# Application Flow

```
App Launch
   ↓
Fetch products from API
   ↓
Display products in LazyColumn
   ↓
User selects a product
   ↓
Navigate to Product Detail Screen
   ↓
User can add new products
```

---

# Future Improvements

Possible improvements to extend the application:

* Add **Room Database for offline storage**
* Implement **search functionality**
* Add **product categories**
* Implement **product editing and deletion**
* Add **favorite products**
* Improve UI with **Material Design components**

---

# Learning Outcomes

Through this project, the following Android concepts are practiced:

* Kotlin fundamentals
* Jetpack Compose UI development
* State management in Compose
* Navigation between screens
* REST API integration using Retrofit
* MVVM architecture
* Coroutines for asynchronous programming

---

# Author

**Yash Patel**

This project was developed as part of a **Kotlin + Jetpack Compose learning mini project** to understand modern Android development practices.

---
