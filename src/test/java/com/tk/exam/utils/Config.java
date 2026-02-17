package com.tk.exam.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Loads src/test/resources/config.properties by default.
 *
 * Override file:
 *   -Dconfig.file=/absolute/path/to/config.properties
 *
 * Override any key:
 *   -Dweb.headless=true
 *   -Dweb.baseUrl=https://the-internet.herokuapp.com
 *   -Dappium.serverUrl=http://127.0.0.1:4723
 */
public final class Config {
    private static final Properties PROPS = new Properties();
    private static boolean loaded = false;

    private Config() {}

    public static synchronized void loadOnce() {
        if (loaded) return;

        String overridePath = System.getProperty("config.file");
        try (InputStream in = openStream(overridePath)) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found. overridePath=" + overridePath);
            }
            PROPS.load(in);
            loaded = true;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config", e);
        }
    }

    private static InputStream openStream(String overridePath) throws IOException {
        // 1) Explicit override file
        if (overridePath != null && !overridePath.isBlank()) {
            Path p = Path.of(overridePath);
            if (!Files.exists(p)) {
                throw new IllegalStateException("config.file points to missing file: " + p.toAbsolutePath());
            }
            return Files.newInputStream(p);
        }

        // 2) Classpath (works in Maven/CI; sometimes IntelliJ/TestNG needs context classloader)
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        InputStream in = (cl != null) ? cl.getResourceAsStream("config.properties") : null;
        if (in != null) return in;

        // 3) Fallback: direct path in project (covers rare IDE classpath glitches)
        Path fallback = Path.of("src", "test", "resources", "config.properties");
        if (Files.exists(fallback)) {
            return Files.newInputStream(fallback);
        }

        return null;
    }

    public static String get(String key) {
        loadOnce();

        String sys = System.getProperty(key);
        if (sys != null) return sys.trim();

        String val = PROPS.getProperty(key);
        if (val == null) throw new IllegalArgumentException("Missing config key: " + key);
        return val.trim();
    }

    public static String getOptional(String key, String def) {
        loadOnce();

        String sys = System.getProperty(key);
        if (sys != null) return sys.trim();

        String val = PROPS.getProperty(key);
        return (val == null || val.isBlank()) ? def : val.trim();
    }

    public static int getInt(String key, int def) {
        return Integer.parseInt(getOptional(key, String.valueOf(def)));
    }

    public static boolean getBool(String key, boolean def) {
        return Boolean.parseBoolean(getOptional(key, String.valueOf(def)));
    }
}