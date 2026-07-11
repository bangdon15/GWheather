# GWeather ⛅

**Developed by Brandon Jake A. Torres**

GWeather is a Android weather application built entirely with **Jetpack Compose**. 
It provides a personalized user experience by combining real-time location detection with dynamic UI elements that respond to the time of day and current weather conditions.

# 🚀 Key Features

* **Dynamic Dashboard:** A comprehensive overview displaying critical real-time details-including the selected city
  and current temperature—wrapped in an immersive UI with linear gradients that adjust dynamically based on your location and the time of day.
* **Intelligent Greeting:** Personalized "Good Morning/Afternoon/Evening" greetings using your registered name.  
* **Environmental Icons:**  
   * ☀️ Sun icon for clear days.  
   * 🌙 Moon icon automatically appears after 6:00 PM.  
   * ☔ Umbrella icon triggers during rain.  
* **Immersive UX:** Features a unique "Folder-Tab" navigation and a sleek Floating Action Button (FAB) Speed Dial for Logout and App Details.  

# 🛠️ Technical Stack

* **Language:** Kotlin  
* **UI Framework:** Jetpack Compose (Modern Declarative UI)  
* **Architecture:** MVVM (Model-View-ViewModel) + Clean Architecture  
* **Networking:** Retrofit 2 + Kotlinx Serialization  
* **Local Storage:** Jetpack DataStore (asynchronous storage)  
* **Navigation:** Compose Navigation (Type-safe routes)  
* **Location:** Google Play Services (Fused Location Provider)  
* **Concurrency:** Kotlin Coroutines & Flow

# 🧪 Quality Assurance
This project implements rigorous Unit Testing using **JUnit 4** and **MockK**.  
  * **Coverage:** Business logic, Greeting state-triggers, Day/Night toggles, and Tab-navigation consistency.  
  * **Deterministic Testing:** Leverages a custom TimeProvider interface to ensure time-based logic is 100% testable regardless of when the tests are run.  
  * **Unit Testing Files:**  
     * app/src/test/java/com/example/gweather/ui/auth/AuthViewModelTest.kt  
     * app/src/test/java/com/example/gweather/ui/dashboard/DashboardViewModelTest.kt

# ⚙️ Setup Instructions
1. Clone the Repository: `git clone https://github.com/[Your-Username]/GWheather.git`
2. API Key:
   * Obtain a free API key from OpenWeatherMap.
   * Paste your key into `WeatherRepository.kt`- (YOUR_API_KEY_HERE).
3. Permissions: Ensure location services are enabled on your device/emulator.
