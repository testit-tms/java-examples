package ru.testit.samples;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ru.testit.annotations.Description;
import ru.testit.annotations.DisplayName;
import ru.testit.annotations.ExternalId;
import ru.testit.annotations.Labels;
import ru.testit.annotations.Link;
import ru.testit.annotations.Links;
import ru.testit.annotations.Title;
import ru.testit.annotations.WorkItemIds;
import ru.testit.appium.AppiumListener;
import ru.testit.models.LinkType;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(ExampleTests.AppiumFailureExtension.class)
public class ExampleTests {

    static AppiumListener listener;
    static WebDriver driver;

    private Steps steps;

    @BeforeEach
    public void setUp() {
        listener = new AppiumListener()
                .saveScreenshots(true)
                .savePageSource(true)
                .includeAppiumSteps(true);
        driver = DriverFactory.create();
        listener.setDriver(driver);
        steps = new Steps(driver, listener);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    @Test
    @ExternalId("appium_withAllAnnotations_failed")
    @DisplayName("appium_withAllAnnotations_failed DisplayName")
    @Title("appium_withAllAnnotations_failed Title")
    @Description("appium_withAllAnnotations_failed")
    @Labels({"Label1", "Label2"})
    @WorkItemIds({"26449", "321"})
    @Links(links = {
            @Link(url = "https://test01.example", title = "Example01", description = "Example01 description", type = LinkType.ISSUE),
            @Link(url = "https://test02.example", title = "Example02", description = "Example01 description", type = LinkType.ISSUE)}
    )
    public void TestFailed() {
        steps.openPage();
        final WebElement title = steps.getElementByXpath("//h1");
        // Intentional fail: constant never present on the page.
        assertTrue(title.getText().contains("INTENTIONAL_FAIL"));
    }

    @Test
    @ExternalId("appium_withAllAnnotations_success")
    @DisplayName("appium_withAllAnnotations_success DisplayName")
    @Title("appium_withAllAnnotations_success Title")
    @Description("appium_withAllAnnotations_success")
    @Labels({"Label1", "Label2"})
    @WorkItemIds({"26449", "26450"})
    @Links(links = {
            @Link(url = "https://test01.example", title = "Example01", description = "Example01 description", type = LinkType.ISSUE),
            @Link(url = "https://test02.example", title = "Example02", description = "Example01 description", type = LinkType.ISSUE)}
    )
    public void TestSuccess() {
        steps.openPage();
        final WebElement title = steps.getElementByXpath("//h1");
        assertTrue(title.getText().contains("платформа управления тестированием"));
    }

    /**
     * Runs before {@code @AfterEach}, so screenshots / page source are taken while the session is alive.
     */
    public static class AppiumFailureExtension implements AfterTestExecutionCallback {
        @Override
        public void afterTestExecution(final ExtensionContext context) {
            if (context.getExecutionException().isPresent() && listener != null) {
                listener.onFail();
            }
        }
    }
}
