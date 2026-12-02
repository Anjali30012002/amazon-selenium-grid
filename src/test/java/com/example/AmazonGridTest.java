package com.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AmazonGridTest {
    private ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser) throws MalformedURLException {
        URL gridUrl = new URL("http://127.0.0.1:4444");
        switch (browser.toLowerCase()) {
            case "chrome": driver.set(new RemoteWebDriver(gridUrl, new ChromeOptions())); break;
            case "firefox": driver.set(new RemoteWebDriver(gridUrl, new FirefoxOptions())); break;
            case "edge": driver.set(new RemoteWebDriver(gridUrl, new EdgeOptions())); break;
            default: throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get().manage().window().maximize();
    }

    @Test
    @Parameters("browser")
    public void testAmazonSearch(String browser) {
        WebDriver webDriver = driver.get();
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(15));
        webDriver.get("https://amazon.in");
        System.out.println("[" + browser.toUpperCase() + "] Home Title: " + webDriver.getTitle());
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")));
        searchBox.sendKeys("Wireless Mechanical Keyboard");
        searchBox.submit();
        wait.until(ExpectedConditions.titleContains("Wireless Mechanical Keyboard"));
        String searchTitle = webDriver.getTitle();
        System.out.println("[" + browser.toUpperCase() + "] Search Title: " + searchTitle);
        Assert.assertTrue(searchTitle.contains("Wireless Mechanical Keyboard"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
