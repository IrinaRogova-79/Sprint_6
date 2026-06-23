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

import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class HomePageTests {
    private WebDriver driver;
    private HomePage homePage;

    private int questionIndex;
    private String expectedText;

    @Parameterized.Parameters(name = "Вопрос {0}")
    public static Object[][] getQuestionsData() {
        return new Object[][] {
            {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
            {1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
            {2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
            {3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
            {4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
            {5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
            {6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
            {7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."}
        };
    }

    public HomePageTests(int questionIndex, String expectedText) {
        this.questionIndex = questionIndex;
        this.expectedText = expectedText;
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
    }

    @Test
    @Description("Проверка раскрытия текста в разделе 'Вопросы о важном'")
    @Severity(SeverityLevel.NORMAL)
    public void testAccordionText() throws InterruptedException {
        homePage.clickAccordionButton(questionIndex);
        Thread.sleep(300);
        String actualText = homePage.getAccordionText(questionIndex);
        assertEquals(expectedText, actualText);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}