package ru.testit.samples;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Creates an Appium Chromium session (real Chrome via Appium Server).
 * Requires: {@code appium} with {@code appium driver install chromium}.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        try {
            final String appiumUrl = System.getenv().getOrDefault("APPIUM_URL", "http://127.0.0.1:4723");
            final MutableCapabilities caps = new MutableCapabilities();
            caps.setCapability("platformName", detectPlatformName());
            caps.setCapability("browserName", "chrome");
            caps.setCapability("appium:automationName", "Chromium");
            caps.setCapability("goog:chromeOptions", chromeOptions());
            final String chromedriver = System.getenv("APPIUM_CHROMEDRIVER");
            if (chromedriver != null && !chromedriver.isBlank()) {
                caps.setCapability("appium:chromedriverExecutable", chromedriver.trim());
            }
            return new AppiumDriver(new URL(appiumUrl), caps);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Cannot start Appium Chromium session. Start Appium Server and install chromium driver. "
                            + "APPIUM_URL=" + System.getenv().getOrDefault("APPIUM_URL", "http://127.0.0.1:4723"),
                    e);
        }
    }

    static Map<String, Object> chromeOptions() {
        final List<String> args = new ArrayList<>();
        args.add("--proxy-auto-detect");
        final String proxy = firstNonBlank(System.getenv("HTTPS_PROXY"), System.getenv("HTTP_PROXY"));
        if (proxy != null) {
            args.add("--proxy-server=" + proxy);
        }
        final String extra = System.getenv("APPIUM_CHROME_ARGS");
        if (extra != null && !extra.isBlank()) {
            for (final String arg : extra.trim().split("\\s+")) {
                if (!arg.isEmpty()) {
                    args.add(arg);
                }
            }
        }
        final Map<String, Object> options = new HashMap<>();
        options.put("args", args);
        final String binary = System.getenv("APPIUM_CHROME_BINARY");
        if (binary != null && !binary.isBlank()) {
            options.put("binary", binary.trim());
        }
        return options;
    }

    private static String firstNonBlank(final String first, final String second) {
        if (first != null && !first.isBlank()) {
            return first.trim();
        }
        if (second != null && !second.isBlank()) {
            return second.trim();
        }
        return null;
    }

    private static String detectPlatformName() {
        final String override = System.getenv("APPIUM_PLATFORM");
        if (override != null && !override.isEmpty()) {
            return override;
        }
        final String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        if (os.contains("win")) {
            return "windows";
        }
        if (os.contains("mac")) {
            return "mac";
        }
        return "linux";
    }
}
