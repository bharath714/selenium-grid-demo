package com.grid.SeleniumGridDemo;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GridTest {

    WebDriver driver;

    @Test
    @Parameters("browser")
    public void googleTest(String browser) throws Exception {

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();
            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    options);

        } else if (browser.equalsIgnoreCase("firefox")) {

            FirefoxOptions options = new FirefoxOptions();
            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    options);
        }

        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}