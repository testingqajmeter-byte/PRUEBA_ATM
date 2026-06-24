package com.latam.qa.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LatamHomePage {
    private WebDriver driver;

    public LatamHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        driver.navigate().to("https://www.latamairlines.com/co/es");
    }

    public void closeLoginModal() {
        try {
            Thread.sleep(1000);
            // Intentar cerrar con botón X
            var closeButtons = driver.findElements(By.xpath("//button[@aria-label='close' or contains(@class, 'close')]"));
            if (!closeButtons.isEmpty()) {
                closeButtons.get(0).click();
                System.out.println("✓ Modal closed with button");
                return;
            }
            // Si no, usar util para esconder overlays
            UiUtils.removeOverlays(driver);
            System.out.println("✓ Modals/backdrops hidden via UiUtils");
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("! No modal to close");
        }
    }

    public void closeCookieBanner() {
        try {
            Thread.sleep(1000);
            var elements = driver.findElements(By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'acept') or contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'accept') or contains(@aria-label,'cookie') or contains(@id,'cookie')]") );
            if (!elements.isEmpty()) {
                elements.get(0).click();
                Thread.sleep(1000);
                System.out.println("✓ Cookie banner closed");
            }
        } catch (Exception e) {
            System.out.println("! Cookie banner not found");
        }
    }

    public void setOrigin(String origin) throws InterruptedException {
        Thread.sleep(500);
        closeLoginModal();
        Thread.sleep(500);
        
        try {
            var originInput = driver.findElements(By.xpath("//input[@data-testid='fsb-origin--text-field' or contains(@placeholder, 'origen')]") );
            if (!originInput.isEmpty()) {
                WebElement input = originInput.get(0);
                input.click();
                Thread.sleep(300);
                input.clear();
                UiUtils.removeOverlays(driver);
                try { input.click(); } catch (Exception ex) { UiUtils.jsClick(driver, input); }
                Thread.sleep(300);
                UiUtils.jsSendKeys(driver, input, origin);
                Thread.sleep(500);
                System.out.println("✓ Origin set to: " + origin);
            }
        } catch (Exception e) {
            System.out.println("! Could not set origin: " + e.getMessage());
        }
    }

    public void setDestination(String destination) throws InterruptedException {
        Thread.sleep(500);
        closeLoginModal();
        Thread.sleep(500);
        
        try {
            var destInput = driver.findElements(By.xpath("//input[@data-testid='fsb-destination--text-field' or contains(@placeholder, 'destino')]") );
            if (!destInput.isEmpty()) {
                WebElement input = destInput.get(0);
                input.click();
                Thread.sleep(300);
                input.clear();
                UiUtils.removeOverlays(driver);
                try { input.click(); } catch (Exception ex) { UiUtils.jsClick(driver, input); }
                Thread.sleep(300);
                UiUtils.jsSendKeys(driver, input, destination);
                Thread.sleep(500);
                System.out.println("✓ Destination set to: " + destination);
            }
        } catch (Exception e) {
            System.out.println("! Could not set destination: " + e.getMessage());
        }
    }

    public void clickSearchButton() throws InterruptedException {
        Thread.sleep(500);
        closeLoginModal();
        Thread.sleep(500);
        
        try {
            var buttons = driver.findElements(By.xpath("//button[@data-testid='fsb-submit-cross-packages--button' or contains(@aria-label,'buscar') or contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'buscar')]") );
            if (!buttons.isEmpty()) {
                UiUtils.removeOverlays(driver);
                UiUtils.jsClick(driver, buttons.get(0));
                System.out.println("✓ Search button clicked");
            }
        } catch (Exception e) {
            System.out.println("! Could not click search button: " + e.getMessage());
        }
    }
}
