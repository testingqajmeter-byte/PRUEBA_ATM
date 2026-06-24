package com.latam.qa.ui.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class UiUtils {
    private UiUtils() {}

    public static void removeOverlays(WebDriver driver) {
        try {
            String js = "(function(){" +
                    "var modals = document.querySelectorAll('[role\\\"dialog\\\"], .modal, [class*=\\\"Modal\\\"]');" +
                    "modals.forEach(function(m){ if(m && m.style) m.style.display='none'; });" +
                    "var backdrops = document.querySelectorAll('[class*=\\\"backdrop\\\"], [class*=\\\"overlay\\\"]');" +
                    "backdrops.forEach(function(b){ if(b && b.style) b.style.display='none'; });" +
                    "document.body.style.overflow = 'auto';" +
                    "})();";
            ((JavascriptExecutor) driver).executeScript(js);
            Thread.sleep(300);
        } catch (Exception ignored) {
        }
    }

    public static void jsClick(WebDriver driver, WebElement el) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);arguments[0].click();", el);
            Thread.sleep(200);
        } catch (Exception ignored) {
        }
    }

    public static void jsSendKeys(WebDriver driver, WebElement el, String keys) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input'));", el, keys);
            Thread.sleep(200);
        } catch (Exception ignored) {
        }
    }
}
