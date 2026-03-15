package com.example.weatherapp

import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.weatherapp.api.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var cityInput: EditText
    private lateinit var searchButton: Button
    private lateinit var cityText: TextView
    private lateinit var tempText: TextView
    private lateinit var humidityText: TextView
    private lateinit var weatherDesc: TextView
    private lateinit var weatherSummary: TextView
    private lateinit var mainLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cityInput = findViewById(R.id.cityInput)
        searchButton = findViewById(R.id.searchButton)
        cityText = findViewById(R.id.cityText)
        tempText = findViewById(R.id.tempText)
        humidityText = findViewById(R.id.humidityText)
        weatherDesc = findViewById(R.id.weatherDesc)
        weatherSummary = findViewById(R.id.weatherSummary)
        mainLayout = findViewById(R.id.mainLayout)

        searchButton.setOnClickListener {

            val city = cityInput.text.toString().trim()

            if (city.isNotEmpty()) {
                getWeather(city)
            } else {

                Toast.makeText(
                    this,
                    getString(R.string.please_enter_city),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun getWeather(city: String) {

        lifecycleScope.launch {

            try {

                val response = RetrofitClient.api.getWeather(
                    city,
                    BuildConfig.WEATHER_API_KEY
                )

                if (response.isSuccessful) {

                    val data = response.body()

                    if (data != null) {

                        cityText.text = data.name

                        tempText.text =
                            getString(
                                R.string.temp_format,
                                data.main.temp
                            )

                        humidityText.text =
                            getString(
                                R.string.humidity_format,
                                data.main.humidity
                            )

                        val description =
                            data.weather[0].description

                        weatherDesc.text = description

                        weatherSummary.text =
                            buildWeatherSummary(
                                data.name,
                                description,
                                data.main.temp,
                                data.main.humidity
                            )

                        updateWeatherBackground(description)
                    }

                } else {

                    Toast.makeText(
                        this@MainActivity,
                        getString(R.string.weather_not_found),
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {

                Log.e("WeatherApp", "Error", e)

                Toast.makeText(
                    this@MainActivity,
                    getString(R.string.error_fetching_weather),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun buildWeatherSummary(
        city: String,
        description: String,
        temp: Double,
        humidity: Int
    ): String {

        return "As of now, $city is experiencing $description conditions. " +
                "The temperature is around ${temp}°C with humidity near $humidity%. " +
                "These conditions are typical for the region and indicate stable weather patterns today."
    }

    private fun updateWeatherBackground(description: String) {

        val colorRes = when {

            description.contains("clear", true) ->
                R.color.weather_clear

            description.contains("cloud", true) ->
                R.color.weather_clouds

            description.contains("rain", true) ->
                R.color.weather_rain

            description.contains("snow", true) ->
                R.color.weather_snow

            description.contains("mist", true) ->
                R.color.weather_mist

            else ->
                R.color.weather_clear
        }

        mainLayout.setBackgroundColor(
            resources.getColor(colorRes, theme)
        )
    }
}