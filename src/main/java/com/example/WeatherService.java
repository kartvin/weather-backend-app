package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherService {
    private final FeatureToggle featureToggle;

    public WeatherService() {
        this.featureToggle = new FeatureToggle();
    }

    WeatherService(FeatureToggle featureToggle) {
        this.featureToggle = featureToggle;
    }

    public String getWeatherByZipcode(String zipcode) {
        if (!featureToggle.isEnabled("feature1Enabled")) {
            return "Weather feature1 is disabled";
        }
        try {
            String apiKey = "64b93e1ce1a20ecad43bae020858fe1f";
            String urlString = "https://api.openweathermap.org/data/2.5/weather?zip=" + zipcode + ",us&appid=" + apiKey + "&units=imperial";
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();
                return content.toString();
            } else {
                return "Weather API error: " + responseCode;
            }
        } catch (Exception e) {
            return "Weather API error: " + e.getMessage();
        }
    }
}
