package ru.testit.samples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.testit.annotations.Step;
import ru.testit.annotations.Title;
import ru.testit.appium.AppiumListener;

import java.time.Duration;

public class Steps {

    private static final Duration WAIT_TIMEOUT = Duration.ofSeconds(20);

    private final WebDriver driver;
    private final AppiumListener listener;

    public Steps(final WebDriver driver, final AppiumListener listener) {
        this.driver = driver;
        this.listener = listener;
    }

    @Step
    public void openPage() {
        listener.beforeCommand("openPage");
        try {
            driver.get("https://testit.software/");
            final WebElement title = new WebDriverWait(driver, WAIT_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1")));
            assertPageLoaded(title);
            listener.afterCommand(true, null);
        } catch (final RuntimeException error) {
            listener.afterCommand(false, error);
            throw error;
        } catch (final Error error) {
            listener.afterCommand(false, error);
            throw error;
        }
    }

    private void assertPageLoaded(final WebElement title) {
        final String url = driver.getCurrentUrl();
        final String text = title.getText();
        if (url != null && url.startsWith("chrome-error://")
                || text != null && text.contains("Не удается получить доступ")) {
            throw new IllegalStateException(
                    "Appium Chrome could not open https://testit.software/ (chrome error page). "
                            + "Unlike Selenide (local ChromeDriver), Appium uses a clean Chromium profile. "
                            + "Set HTTPS_PROXY/HTTP_PROXY or APPIUM_CHROME_ARGS, then retry. "
                            + "url=" + url + ", h1=" + text);
        }
    }

    @Step
    @Title("Search element by xpath")
    public WebElement getElementByXpath(final String xpath) {
        listener.beforeCommand("Search element by xpath");
        try {
            final WebElement element = new WebDriverWait(driver, WAIT_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            listener.afterCommand(true, null);
            return element;
        } catch (final RuntimeException error) {
            listener.afterCommand(false, error);
            throw error;
        } catch (final Error error) {
            listener.afterCommand(false, error);
            throw error;
        }
    }
}
