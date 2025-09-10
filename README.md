<h1 align="center" style="display: block; font-size: 1em; font-weight: bold; margin-block-start: 0.5em; margin-block-end: 1em;">
<picture>
<img src="images/weather-forecast.png" alt="weather-forecast">
</picture>
<br /><br /><strong>🌦️ WeatherApi Forecast 🌦️</strong>
</h1>

<div>

## **📌 Project Description**

---

This project retrieves the next-day weather forecast for 4 cities: Chișinău, Madrid, Kyiv, and Amsterdam, using
WeatherAPI.com.

The application includes logic to:
- Fetch forecast data including minimum/maximum temperature, humidity, wind speed and direction.
- Determine wind direction based on the hour with the highest wind speed.
- Print results to STDOUT in a formatted ASCII table after the application starts.

</div>

<div>

## 🚀 Features

---

- Java + Spring Boot application
- HTTP requests made via Retrofit
- Runs automatically on startup (ApplicationReadyEvent)
- Outputs a readable ASCII table to the console

</div>

<div>

## 🛠 Technologies and tools

---

- JAVA 21
- Spring Boot (v3.5.5)
- Gradle
- Retrofit
- Lombok
- Mockito
- JUnit 5
- GitHub
- IntelliJ IDEA 2025.1 (CE)

</div>

<div>

## ⚙️ Set up and starting project

---

### Steps

1. Clone the repository
   ```sh
    git clone https://github.com/ihor-sydorenko/weather-forecast.git
    ```
2. Navigate to the project directory
    ```sh
     cd weather-forecast
    ```
3. Configure Environment variables:

    Create a `.env` file in the project root directory. This file should contain the
    necessary environment variables, such as `WEATHER_API_KEY`.

    Get your free API key from [WeatherApi](https://www.weatherapi.com)

   ```sh
    WEATHER_API_KEY=<your_api_key>
   ```
Replace the placeholders <your_api_key> with actual value.

4. Start the application:

   ```sh
   sh gradlew bootRun
   ```

</div>

<div>

## 📧 Contacts

---

Feel free to reach out for feedback or questions:

- LinkedIn: [Ihor Sydorenko](https://www.linkedin.com/in/ihor-sydorenko/)
- Email: sydorenko.ihor.jv@gmail.com

</div>
