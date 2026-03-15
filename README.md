# 🌦 Android Weather App

A simple **Android Weather Application** built using **Kotlin** and **Android Studio** that fetches real-time weather data from the :contentReference[oaicite:0]{index=0} API.

The app allows users to search for any city worldwide and instantly view the current weather conditions.

---

# 📱 Features

- 🌍 Search weather by **city name worldwide**
- 🌡 Display **current temperature**
- 💧 Show **humidity levels**
- ☁️ Display **weather condition description**
- 📰 Generate a **dynamic weather summary**
- 🎨 **Background changes based on weather condition**
- ⚡ Fast API requests using **Retrofit + Coroutines**

---

# 🛠 Technologies Used

- **Kotlin**
- **Android Studio**
- **Retrofit**
- **Coroutines**
- **REST API Integration**
- **Material UI Components**

---

# 📷 Demo

🎥 Watch the demo video on LinkedIn:
👉 ([Click Here!](https://www.linkedin.com/posts/manoj-rajan-1b9436338_androiddevelopment-kotlin-mobileappdevelopment-activity-7438932174726189056-VJSL?utm_source=share&utm_medium=member_desktop&rcm=ACoAAFTIDJ0BZLdn2JPcT_l9pY9fF3v82u-5yds))

---

## 📂 Project Structure


WeatherApp
- │
- ├── app
- │ ├── src
- │ │ ├── main
- │ │ │ ├── java/com/example/weatherapp
- │ │ │ │ ├── api
- │ │ │ │ │ ├── RetrofitClient.kt
- │ │ │ │ │ └── WeatherApiService.kt
- │ │ │ │ │
- │ │ │ │ ├── model
- │ │ │ │ │ └── WeatherResponse.kt
- │ │ │ │ │
- │ │ │ │ └── MainActivity.kt
- │ │ │ │
- │ │ │ ├── res
- │ │ │ │ ├── layout
- │ │ │ │ │ └── activity_main.xml
- │ │ │ │ │
- │ │ │ │ └── values
- │ │ │ │ ├── colors.xml
- │ │ │ │ └── strings.xml
- │ │ │ │
- │ │ │ └── AndroidManifest.xml
- │ │ │
- │ │ └── build.gradle.kts
- │ │
- │ └── proguard-rules.pro
- │
- ├── gradle
- ├── build.gradle.kts
- └── README.md


---

