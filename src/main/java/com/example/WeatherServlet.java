package com.example;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class WeatherServlet extends HttpServlet {
    private final WeatherService weatherService;

    public WeatherServlet() {
        this.weatherService = new WeatherService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String zipcode = request.getParameter("zipcode");

        String weatherData = weatherService.getWeatherByZipcode(zipcode);
        if (weatherData != null) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(weatherData);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("Weather data not found");
        }
    }
}
