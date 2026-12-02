package com.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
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
        URL gridUrl = new URL("http://host.docker.internal:4444/wd/hub");
        switch (browser.toLowerCase()) {
            case "chrome": driver.set(new RemoteWebDriver(gridUrl, new ChromeOptions())); break;
            case "firefox": driver.set(new RemoteWebDriver(gridUrl, new FirefoxOptions())); break;
            case "edge": driver.set(new RemoteWebDriver(gridUrl, new EdgeOptions())); break;
            default: throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get().manage().window().maximize();
    }

    @Test
    @Parameters("browser")
    public void testAmazonSearch(String browser) {
        WebDriver webDriver = driver.get();
        webDriver.get("https://amazon.in");
        System.out.println("[" + browser.toUpperCase() + "] Home Title: " + webDriver.getTitle());
        WebElement searchBox = webDriver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("Wireless Mechanical Keyboard" + Keys.ENTER);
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
