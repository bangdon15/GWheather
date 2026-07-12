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

## 📱 Preview & UI Showcase  

<table>
  <tr>
    <td>
      <img width="300" alt="GWeather logo" src="https://github.com/user-attachments/assets/7409167d-aed5-4e40-9f1d-ff9bf0d6ade2" />
    </td>
    <td>
      <h3>🎨 Custom Branding & Visual Theme</h3>
      <p>
        The official <b>GWeather</b> app logo was AI Generated in Canva. 
        To ensure strict visual consistency, the entire application's color palette, material design system, and dynamic linear gradients were built around this exact asset. 
        The logo was then directly reused, sliced, and integrated as core UI components throughout the app.  
      </p>
    </td>
  </tr>
  <tr>
    <td>
      <img width="300" alt="2" src="https://github.com/user-attachments/assets/78e39f5c-af0e-40bf-9f5d-8b06db9cf3de" />
    </td>
    <td>
      <h3>🛡️ App Permission </h3>
      <p>Requests explicit runtime access to the device's precise location. This ensures the app can dynamically fetch localized weather tracking data while providing a transparent and user-friendly system permission dialog.</p>
    </td>
  </tr>
  <tr>
    <td>
      <img width="300" alt="3" src="https://github.com/user-attachments/assets/38e46b65-b339-4889-9a3b-cc1e1e3bd352" />
    </td>
    <td>
      <h3>🔑 Login Interface</h3>
      <p>
        Provides a clean and minimalist login gateway. Built entirely with Jetpack Compose OutlinedTextFields.
      </p
    </td>
  </tr>
  <tr>
    <td>
       <img width="300"alt="4" src="https://github.com/user-attachments/assets/1cb4842f-02a0-4a0d-a561-8f64120ff130" />
    </td>
    <td>
      <h3>⚠️ Missing Input Message</h3>
      <p>Ensures a robust user experience by blocking empty form submissions. If a user attempts to sign in without typing their credentials, the interface displays an inline error reminding them to input their details.
      </p>
    </td>
  </tr>
  <tr>
    <td>
      <img width="300"  alt="5" src="https://github.com/user-attachments/assets/fe7b9118-df31-402d-b173-32a48ab4047e" />
    </td>
    <td>
      <h3>🔒 Invalid Credentials State</h3>
      <p>
        Demonstrates dynamic error handling synced directly from the <code>AuthViewModel</code>. When incorrect authentication data is passed, the UI safely updates to signal a failed login attempt, highlighting fields or triggering a distinct visual alert.
      </p>
    </td>
  </tr>
  <tr>
    <td>
      <img width="300" alt="7" src="https://github.com/user-attachments/assets/585bd287-e3e8-4b15-96f4-7e12d2641bf7"  />
    </td>
    <td>
      <h3>🔑 User Registration Portal</h3>
      <p>
        Features a dedicated account creation interface matching the app's visual identity. It guides new users through setting up their profile credentials using clean, stylized input form fields built with Jetpack Compose.
      </p>
    </td>
  </tr>
   <tr>
    <td>
      <img width="300" alt="6" src="https://github.com/user-attachments/assets/90088806-c929-4d83-86b8-c0fe2d20bf9d" />
    </td>
    <td>
      <h3>⚠️ Form Validation Enforcement</h3>
      <p>
        Prevents incomplete registration submissions by parsing user input in real-time. If any required fields are left blank, the UI immediately blocks the submission and displays an explicit warning alert prompting the user to complete the form.
      </p>
    </td>
  </tr>
  <tr>
    <td>
      <img width="300" alt="8" src="https://github.com/user-attachments/assets/5a5b4921-d473-4c3d-9412-ff89e948b674" />
    </td>
    <td>
      <h3>🌙 Context-Aware Themes & Intelligent Greetings</h3>
      <p>
        Features dynamic UI shifting driven by real-time tracking. When the app detects it is 6:00 PM onwards, the interface automatically swaps the primary weather status indicator to a stylized Moon asset. Simultaneously, the system updates to display a personalized evening greeting utilizing the user's registered name.
      </p>
    </td>
  </tr>
   <tr>
    <td>
      <img width="300" alt="9" src="https://github.com/user-attachments/assets/190a6b2c-2117-438f-91cb-34ea5e3a4cbd" />
    </td>
    <td>
      <h3>☔ Adaptive Weather Condition Mapping</h3>
      <p>
        Implements an automated asset-swapping engine handled directly within <code>DashboardScreen.kt</code> (Line 319). The UI reads the active OpenWeatherMap condition code to instantly change the central header asset—displaying a crisp Sun logo for clear skies or dynamically substituting it with an Umbrella icon when rain is detected.
      </p>
    </td>
  </tr>
  <tr>
    <td>
      <img width="300" alt="10" src="https://github.com/user-attachments/assets/4cdcb32d-69cf-43ce-941a-044518aba47a" />
    </td>
    <td>
      <h3>⏱️ Persistent Weather History Logging</h3>
      <p>
        Provides a chronological session ledger tracking each time a user launches the app. It records the city, timestamp, and corresponding weather status, feeding them into a clean, scrollable lazy column layout for quick review.
      </p>
    </td>
  </tr>
</table>

