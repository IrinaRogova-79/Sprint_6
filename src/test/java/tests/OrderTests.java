package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pages.HomePage;
import pages.OrderPage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTests {
    private WebDriver driver;
    private HomePage homePage;
    private OrderPage orderPage;

    private String name;
    private String surname;
    private String address;
    private String metroStation;
    private String phone;
    private String deliveryDate;
    private String rentalPeriod;
    private List<String> colors;
    private String comment;
    private int orderButtonIndex;

    @Parameterized.Parameters(name = "Заказ {0} {1}")
    public static Object[][] getOrderData() {
        return new Object[][] {
            {"Иван", "Петров", "ул. Пушкина, 1", "Парк культуры", 
             "+79001234567", "23.06.2026", "сутки", 
             Arrays.asList("чёрный жемчуг"), "Позвонить за час", 0},
            {"Мария", "Иванова", "ул. Ленина, 2", "Киевская", 
             "+79109876543", "24.06.2026", "двое суток", 
             Arrays.asList("серая безысходность"), "Домофон 123", 1}
        };
    }

    public OrderTests(String name, String surname, String address, String metroStation, 
                     String phone, String deliveryDate, String rentalPeriod, 
                     List<String> colors, String comment, int orderButtonIndex) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.deliveryDate = deliveryDate;
        this.rentalPeriod = rentalPeriod;
        this.colors = colors;
        this.comment = comment;
        this.orderButtonIndex = orderButtonIndex;
    }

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
        driver.get("https://qa-scooter.praktikum-services.ru/");
        
        homePage = new HomePage(driver);
        homePage.acceptCookies();
        orderPage = new OrderPage(driver);
    }

    @Test
    @Description("Позитивный сценарий оформления заказа самоката")
    @Severity(SeverityLevel.CRITICAL)
    public void testOrderScooter() throws InterruptedException {
        System.out.println("=== Начало теста заказа ===");
        System.out.println("Клиент: " + name + " " + surname);
        System.out.println("Кнопка заказа: " + (orderButtonIndex == 0 ? "верхняя" : "нижняя"));
        
        homePage.clickOrderButton(orderButtonIndex);
        Thread.sleep(1000);

        orderPage.fillClientInfo(name, surname, address, metroStation, phone);
        orderPage.clickNextButton();
        Thread.sleep(1000);

        orderPage.fillRentalInfo(deliveryDate, rentalPeriod, colors, comment);
        orderPage.clickOrderButton();
        Thread.sleep(1000);
        
        orderPage.confirmOrder();
        Thread.sleep(2000);

        boolean success = orderPage.isOrderSuccessfullyCreated();
        System.out.println("Заказ успешно создан: " + success);
        assertTrue("Заказ не был успешно создан", success);
        
        System.out.println("=== Тест завершен успешно ===");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}