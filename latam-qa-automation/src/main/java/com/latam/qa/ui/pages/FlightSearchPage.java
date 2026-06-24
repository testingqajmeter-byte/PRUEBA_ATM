package com.latam.qa.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;

public class FlightSearchPage {
    private WebDriver driver;

    public FlightSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectOutboundFlight() throws InterruptedException {
        Thread.sleep(1000);
        try {
            UiUtils.removeOverlays(driver);
            var buttons = driver.findElements(org.openqa.selenium.By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'seleccionar') or contains(@data-testid,'select') or contains(@aria-label,'Seleccionar')]") );
            if (!buttons.isEmpty()) {
                Thread.sleep(500);
                UiUtils.jsClick(driver, buttons.get(0));
            }
        } catch (Exception e) {
            System.out.println("Could not select flight: " + e.getMessage());
        }
    }

    public void selectBasicCategory() throws InterruptedException {
        Thread.sleep(500);
        try {
            UiUtils.removeOverlays(driver);
            var basicBtn = driver.findElements(org.openqa.selenium.By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'basic') or contains(@aria-label,'Basic')]") );
            if (!basicBtn.isEmpty()) {
                UiUtils.jsClick(driver, basicBtn.get(0));
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.out.println("Could not select Basic: " + e.getMessage());
        }
    }

    public void continueProcess() throws InterruptedException {
        Thread.sleep(500);
        try {
            UiUtils.removeOverlays(driver);
            var continueBtn = driver.findElements(org.openqa.selenium.By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'continuar') or @data-testid='continue' or contains(@aria-label,'Continuar')]") );
            if (!continueBtn.isEmpty()) {
                UiUtils.jsClick(driver, continueBtn.get(0));
            }
        } catch (Exception e) {
            System.out.println("Could not continue: " + e.getMessage());
        }
    }

    public boolean searchResultsVisible() throws InterruptedException {
        Thread.sleep(3000);
        return !driver.findElements(By.xpath("//div[contains(@class, 'flight')]")).isEmpty();
    }
}
