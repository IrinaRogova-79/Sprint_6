package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pages.HomePage;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertTrue;

public class LogoNavigationTests {
    private WebDriver driver;
    private HomePage homePage;
    private String originalUrl = "https://qa-scooter.praktikum-services.ru/";

    @Before
    public void setUp() {
        System.setProperty("webdriver.gecko.driver", "D:\\VS code\\My\\Sprint_6\\geckodriver.exe");
        System.setProperty("selenium.manager.enabled", "false");
        
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.startup.homepage", "about:blank");
        options.addPreference("browser.privatebrowsing.autostart", true);
        options.addPreference("app.update.auto", false);
        options.addPreference("app.update.enabled", false);
        
        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get(originalUrl);
        homePage = new HomePage(driver);
        homePage.acceptCookies();
    }

    @Test
    @Description("Проверка перехода на главную страницу при клике на логотип Самоката")
    @Severity(SeverityLevel.NORMAL)
    public void testScooterLogoNavigation() throws InterruptedException {
        homePage.clickScooterLogo();
        Thread.sleep(1000);
        String currentUrl = homePage.getCurrentUrl();
        assertTrue("Не перешли на главную страницу Самоката",
                  currentUrl.equals(originalUrl) || 
                  currentUrl.equals(originalUrl + "/"));
    }

    @Test
    @Description("Проверка перехода на Дзен при клике на логотип Яндекса")
    @Severity(SeverityLevel.NORMAL)
    public void testYandexLogoNavigation() throws InterruptedException {
        String originalWindow = driver.getWindowHandle();

        homePage.clickYandexLogo();
        Thread.sleep(3000);

        Set<String> allWindows = driver.getWindowHandles();
        
        if (allWindows.size() > 1) {
            String newWindow = null;
            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    newWindow = window;
                    break;
                }
            }
            
            if (newWindow != null) {
                driver.switchTo().window(newWindow);
                String currentUrl = driver.getCurrentUrl();
                System.out.println("New window URL: " + currentUrl);
                assertTrue("Не перешли на страницу Дзена",
                          currentUrl.contains("dzen.ru") || 
                          currentUrl.contains("yandex.ru"));
                driver.close();
                driver.switchTo().window(originalWindow);
            }
        } else {
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);
            assertTrue("Не перешли на страницу Дзена",
                      currentUrl.contains("dzen.ru") || 
                      currentUrl.contains("yandex.ru"));
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}