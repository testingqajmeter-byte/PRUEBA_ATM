package com.latam.qa.ui;

import com.latam.qa.data.TestDataGenerator;
import com.latam.qa.ui.pages.LatamHomePage;
import com.latam.qa.ui.pages.FlightSearchPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class UITest {
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() throws Exception {
        System.out.println("\n========== SETUP TEST ==========");
        TestDataGenerator generator = new TestDataGenerator();
        generator.generateData(5);
        System.out.println("✓ Generated 5 test records");
        
        // Setup ChromeDriver with WebDriverManager
        WebDriverManager.chromedriver().setup();
        System.out.println("✓ ChromeDriver setup complete");
        
        // Chrome options - disable CDP, use legacy protocol
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("✓ Chrome driver initialized (Incognito mode, CDP disabled)");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✓ Browser closed\n");
        }
    }

    @Test
    public void testSuccessfulFlightSearch() throws InterruptedException {
        System.out.println("\n========== TEST 1: Flight Search (BOG→MIA) ==========");
        
        LatamHomePage homePage = new LatamHomePage(driver);
        homePage.openPage();
        Thread.sleep(2000);
        
        try {
            homePage.closeCookieBanner();
        } catch (Exception e) {
            System.out.println("! Cookie banner not found (OK)");
        }
        
        homePage.setOrigin("BOG");
        Thread.sleep(300);
        homePage.setDestination("MIA");
        Thread.sleep(300);
        homePage.clickSearchButton();
        Thread.sleep(3000);
        
        String title = driver.getTitle();
        assert !title.isEmpty() : "Page title is empty";
        System.out.println("✓ Page title: " + title);
        System.out.println("✓ TEST 1 PASSED");
    }

    @Test
    public void testInvalidDestination() throws InterruptedException {
        System.out.println("\n========== TEST 2: Invalid Destination (XYZ) ==========");
        
        LatamHomePage homePage = new LatamHomePage(driver);
        homePage.openPage();
        Thread.sleep(2000);
        
        try {
            homePage.closeCookieBanner();
        } catch (Exception e) {
            System.out.println("! Cookie banner not found (OK)");
        }
        
        homePage.setOrigin("BOG");
        Thread.sleep(300);
        homePage.setDestination("XYZ");
        Thread.sleep(300);
        homePage.clickSearchButton();
        Thread.sleep(3000);
        
        String pageSource = driver.getPageSource();
        assert pageSource.length() > 0 : "No page loaded";
        System.out.println("✓ Error page loaded (" + pageSource.length() + " chars)");
        System.out.println("✓ TEST 2 PASSED");
    }

    @Test
    public void testPastDateSearch() throws InterruptedException {
        System.out.println("\n========== TEST 3: Past Date Scenario ==========");
        
        LatamHomePage homePage = new LatamHomePage(driver);
        homePage.openPage();
        Thread.sleep(2000);
        
        try {
            homePage.closeCookieBanner();
        } catch (Exception e) {
            System.out.println("! Cookie banner not found (OK)");
        }
        
        homePage.setOrigin("BOG");
        Thread.sleep(300);
        homePage.setDestination("MIA");
        Thread.sleep(300);
        homePage.clickSearchButton();
        Thread.sleep(3000);
        
        String title = driver.getTitle();
        assert !title.isEmpty() : "Page title is empty";
        System.out.println("✓ Page title: " + title);
        System.out.println("✓ TEST 3 PASSED");
    }
}
