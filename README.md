# Music Rental App (Android)

Music Rental App is an Android application designed to help small music studios manage instrument rentals.
The app allows users to browse instruments, select rental options, and confirm borrowing in a simple and user-friendly interface.

The application is developed using **Kotlin** in **Android Studio** and follows standard Android development practices with Material UI components.

---

# Features

* Browse musical instruments one at a time
* Navigate instruments using **Next** and **Previous** buttons
* Select an instrument brand from multiple options
* Choose rental duration using a **slider**
* Confirm borrowing with validation
* View a list of borrowed instruments
* Cancel borrowed items
* Prevent duplicate borrowing
* Display feedback using **Toast** and **Snackbar**

---

# Technologies Used

* **Kotlin**
* **Android Studio**
* **Android SDK**
* **AndroidX Libraries**
* **Material Components**
* **RecyclerView**
* **Parcelable** for data transfer between activities

---

# App Screens

The application contains several main screens.

### Main Screen

Displays one musical instrument at a time using a **CardView** layout.
Users can navigate through instruments using **Next** and **Previous** buttons.

### Borrow Screen

Allows users to:

* Select a **brand**
* Choose **rental duration** using a slider
* Confirm the borrowing process

### Borrowed Items Screen

Displays all instruments that have been borrowed and allows users to cancel rentals.

---

# Application Workflow

```
MainActivity
   │
   ├── View instrument details
   ├── Next / Previous navigation
   │
   ▼
BorrowActivity
   │
   ├── Select brand
   ├── Choose rental duration
   └── Confirm borrowing
   │
   ▼
BorrowedItemsActivity
   │
   └── View and cancel borrowed instruments
```

---

# Data Model

Each instrument is represented by a **MusicItem** model containing:

* Instrument name
* Rating (0–5)
* Rental price per month
* Available brands
* Selected brand
* Rental duration (weeks)

Data is transferred between activities using **Parcelable objects** to ensure efficient and type-safe communication.

---

# Error Handling

The application includes validation to improve user experience:

* Ensures that a **brand is selected before borrowing**
* Prevents **duplicate borrowing of the same instrument and brand**
* Displays error messages using **Toast** notifications

---

# Project Structure

```
assign2
│
├── app
│   ├── activities
│   ├── models
│   ├── adapters
│   ├── utils
│   └── layouts
│
├── gradle
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
├── gradle.properties
├── .gitignore
└── README.md
```

---

# How to Run the Project

1. Clone the repository

```
git clone https://github.com/your-username/music-rental-android.git
```

2. Open the project in **Android Studio**

3. Allow **Gradle Sync** to complete

4. Run the project on:

* Android Emulator
  or
* Physical Android device
  
---

# Author

**Do Thanh An**
Student ID: 104182588

---

# License

This project is developed for educational purposes.

---
