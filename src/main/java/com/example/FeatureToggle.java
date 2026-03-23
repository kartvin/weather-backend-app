package com.example;

import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.Map;

public class FeatureToggle {
    private static final String TOGGLE_FILE = "/feature-toggle.yaml";
    private Map<String, Object> toggles;

    public FeatureToggle() {
        loadToggles();
    }

    @SuppressWarnings("unchecked")
    private void loadToggles() {
        try (InputStream in = getClass().getResourceAsStream(TOGGLE_FILE)) {
            if (in == null) return;
            Yaml yaml = new Yaml();
            toggles = yaml.load(in);
        } catch (Exception e) {
            toggles = null;
        }
    }

    /**
     * Checks if a feature toggle is enabled by name (e.g., "feature1Enabled").
     * @param toggleName the name of the toggle in YAML
     * @return true if enabled, false otherwise
     */
    public boolean isEnabled(String toggleName) {
        if (toggles == null) loadToggles();
        if (toggles == null) return false;
        Object feature = toggles.get(toggleName);
        if (feature instanceof Map) {
            Object enabled = ((Map<?, ?>) feature).get("enabled");
            if (enabled instanceof Boolean) {
                return (Boolean) enabled;
            }
        }
        return false;
    }
}
