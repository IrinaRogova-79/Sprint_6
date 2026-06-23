package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage extends BasePage {
    @FindBy(className = "accordion__button")
    private List<WebElement> accordionButtons;

    @FindBy(className = "accordion__panel")
    private List<WebElement> accordionPanels;

    @FindBy(xpath = "//button[contains(@class, 'Button_Button') and text()='Заказать']")
    private List<WebElement> orderButtons;

    @FindBy(className = "Header_LogoScooter__3lsAR")
    private WebElement scooterLogo;

    @FindBy(className = "Header_LogoYandex__3TSOI")
    private WebElement yandexLogo;

    @FindBy(id = "rcc-confirm-button")
    private WebElement cookieAcceptButton;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void acceptCookies() {
        try {
            if (cookieAcceptButton.isDisplayed()) {
                clickElement(cookieAcceptButton);
            }
        } catch (Exception e) {
            // Cookies already accepted
        }
    }

    public void clickAccordionButton(int index) {
        WebElement button = accordionButtons.get(index);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
        clickElement(button);
    }

    public String getAccordionText(int index) {
        WebElement panel = accordionPanels.get(index);
        waitForElementVisibility(panel);
        return panel.getText();
    }

    public void clickOrderButton(int buttonIndex) {
        WebElement button = orderButtons.get(buttonIndex);
        if (buttonIndex == 1) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
        }
        clickElement(button);
    }

    public void clickScooterLogo() {
        clickElement(scooterLogo);
    }

    public void clickYandexLogo() {
        clickElement(yandexLogo);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}