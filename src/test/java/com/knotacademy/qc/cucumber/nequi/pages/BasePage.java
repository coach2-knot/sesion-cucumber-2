package com.knotacademy.qc.cucumber.nequi.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    protected void navigateTo(String url) {
        driver.get(url);
    }

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected String getTitle() {
        return driver.getTitle();
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected boolean isPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean waitUntilVisible(By locator, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(d -> d.findElement(locator).isDisplayed());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean waitUntilAnyVisible(Duration timeout, By... locators) {
        try {
            new WebDriverWait(driver, timeout)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    for (By locator : locators) {
                        try {
                            if (d.findElement(locator).isDisplayed()) {
                                return true;
                            }
                        } catch (NoSuchElementException | StaleElementReferenceException ignored) {
                        }
                    }
                    return false;
                });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(
            d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete")
        );
    }

    protected void click(By locator) {
        clickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected WebElement setInputValue(By locator, String value) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].focus();" +
            "arguments[0].value = '';" +
            "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));" +
            "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
            element
        );

        if (value != null && !value.isEmpty()) {
            try {
                element.sendKeys(value);
            } catch (InvalidElementStateException e) {
                ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].focus();" +
                    "arguments[0].value = arguments[1];" +
                    "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));" +
                    "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                    element, value
                );
            }
        }

        return element;
    }

    protected void typeSlowly(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
        }
    }

    protected String text(By locator) {
        return visible(locator).getText();
    }

    protected String attribute(By locator, String attr) {
        return visible(locator).getAttribute(attr);
    }

    protected void jsClick(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void jsScrollTo(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element
        );
    }

    protected void jsSetValue(By locator, String value) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', {bubbles: true}));",
            element, value
        );
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected int count(By locator) {
        return driver.findElements(locator).size();
    }

    protected void dismissPopupIfPresent(By closeButton) {
        try {
            WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(closeButton));
            btn.click();
            System.out.println("  ↳ Popup cerrado automáticamente");
        } catch (TimeoutException ignored) {
        }
    }

    protected void acceptCookiesIfPresent(By acceptButton) {
        dismissPopupIfPresent(acceptButton);
    }
}
