package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FeatureToggleTest {

    private FeatureToggle featureToggle;

    @BeforeEach
    public void setUp() {
        featureToggle = new FeatureToggle();
    }

    @Test
    public void testFeature1Enabled() {
        assertTrue(featureToggle.isEnabled("feature1Enabled"));
    }

    @Test
    public void testFeature2Enabled() {
        assertTrue(featureToggle.isEnabled("feature2Enabled"));
    }

    @Test
    public void testFeature3Enabled() {
        assertTrue(featureToggle.isEnabled("feature3Enabled"));
    }

    @Test
    public void testUnknownToggleReturnsFalse() {
        assertFalse(featureToggle.isEnabled("nonExistentToggle"));
    }

    @Test
    public void testNullToggleNameReturnsFalse() {
        assertFalse(featureToggle.isEnabled(null));
    }

    @Test
    public void testEmptyToggleNameReturnsFalse() {
        assertFalse(featureToggle.isEnabled(""));
    }
}
