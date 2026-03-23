package com.example;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class WeatherServiceTest {

    @Test
    public void testGetWeatherByZipcode_featureEnabled() {
        FeatureToggle toggle = mock(FeatureToggle.class);
        when(toggle.isEnabled("feature1Enabled")).thenReturn(true);
        WeatherService weatherService = new WeatherService(toggle);

        String result = weatherService.getWeatherByZipcode("10001");

        assertNotNull(result);
        assertNotEquals("Weather feature1 is disabled", result);
    }

    @Test
    public void testGetWeatherByZipcode_featureDisabled() {
        FeatureToggle toggle = mock(FeatureToggle.class);
        when(toggle.isEnabled("feature1Enabled")).thenReturn(false);
        WeatherService weatherService = new WeatherService(toggle);

        String result = weatherService.getWeatherByZipcode("10001");

        assertEquals("Weather feature1 is disabled", result);
    }

    @Test
    public void testFeatureToggle_isEnabled_readsYaml() {
        FeatureToggle toggle = new FeatureToggle();

        assertTrue(toggle.isEnabled("feature1Enabled"));
        assertTrue(toggle.isEnabled("feature2Enabled"));
        assertTrue(toggle.isEnabled("feature3Enabled"));
    }

    @Test
    public void testFeatureToggle_unknownToggle_returnsFalse() {
        FeatureToggle toggle = new FeatureToggle();

        assertFalse(toggle.isEnabled("nonExistentToggle"));
    }
}
