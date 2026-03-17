package com.knotacademy.qc.cucumber.nequi.context;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScenarioContext {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    private static final ThreadLocal<WebDriverWait> waitThread = new ThreadLocal<>();

    public void setDriver(WebDriver driver) {
        driverThread.set(driver);
        waitThread.set(new WebDriverWait(driver, Duration.ofSeconds(15)));
    }

    public WebDriver getDriver() {
        return driverThread.get();
    }

    public WebDriverWait getWait() {
        return waitThread.get();
    }

    public void quit() {
        WebDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
            waitThread.remove();
        }
    }
}
