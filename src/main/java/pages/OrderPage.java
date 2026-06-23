package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderPage extends BasePage {
    // Первая форма
    @FindBy(xpath = "//input[@placeholder='* Имя']")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@placeholder='* Фамилия']")
    private WebElement surnameInput;

    @FindBy(xpath = "//input[@placeholder='* Адрес: куда привезти заказ']")
    private WebElement addressInput;

    @FindBy(xpath = "//input[@placeholder='* Станция метро']")
    private WebElement metroStationInput;

    @FindBy(xpath = "//input[@placeholder='* Телефон: на него позвонит курьер']")
    private WebElement phoneInput;

    @FindBy(xpath = "//button[contains(@class, 'Button_Middle') and text()='Далее']")
    private WebElement nextButton;

    // Вторая форма
    @FindBy(xpath = "//input[@placeholder='* Когда привезти самокат']")
    private WebElement deliveryDateInput;

    @FindBy(className = "Dropdown-control")
    private WebElement rentalPeriodDropdown;

    @FindBy(className = "Dropdown-option")
    private List<WebElement> rentalPeriodOptions;

    @FindBy(xpath = "//input[@placeholder='Комментарий для курьера']")
    private WebElement commentInput;

    @FindBy(xpath = "//button[contains(@class, 'Button_Middle') and text()='Заказать']")
    private WebElement orderButton;

    // Модальное окно - исправленные локаторы
    @FindBy(xpath = "//div[contains(@class, 'Order_Modal')]")
    private WebElement orderModal;

    @FindBy(xpath = "//div[contains(@class, 'Order_ModalHeader')]")
    private WebElement orderModalHeader;

    @FindBy(xpath = "//button[contains(@class, 'Button_Middle') and text()='Да']")
    private WebElement confirmButton;

    public OrderPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void fillClientInfo(String name, String surname, String address, 
                              String metroStation, String phone) {
        sendKeysToElement(nameInput, name);
        sendKeysToElement(surnameInput, surname);
        sendKeysToElement(addressInput, address);
        
        clickElement(metroStationInput);
        WebElement stationOption = driver.findElement(
            By.xpath("//div[contains(@class, 'Order_Text__') and text()='" + metroStation + "']"));
        waitForElementClickable(stationOption);
        stationOption.click();
        
        sendKeysToElement(phoneInput, phone);
    }

    public void clickNextButton() {
        clickElement(nextButton);
    }

    public void fillRentalInfo(String deliveryDate, String rentalPeriod, 
                              List<String> colors, String comment) {
        sendKeysToElement(deliveryDateInput, deliveryDate);
        deliveryDateInput.sendKeys(Keys.ENTER);

        clickElement(rentalPeriodDropdown);
        for (WebElement option : rentalPeriodOptions) {
            if (option.getText().equals(rentalPeriod)) {
                clickElement(option);
                break;
            }
        }

        for (String color : colors) {
            WebElement checkbox = driver.findElement(
                By.xpath("//label[contains(text(), '" + color + "')]//input"));
            if (!checkbox.isSelected()) {
                clickElement(checkbox);
            }
        }

        if (comment != null && !comment.isEmpty()) {
            sendKeysToElement(commentInput, comment);
        }
    }

    public void clickOrderButton() {
        clickElement(orderButton);
    }

    public void confirmOrder() {
        try {
            wait.until(driver -> {
                WebElement modal = driver.findElement(By.xpath("//div[contains(@class, 'Order_Modal')]"));
                return modal.isDisplayed();
            });
            clickElement(confirmButton);
        } catch (Exception e) {
            System.out.println("Confirm order error: " + e.getMessage());
        }
    }

    public boolean isOrderSuccessfullyCreated() {
        try {
            Thread.sleep(1000);
            
            // Ищем модальное окно
            List<WebElement> modals = driver.findElements(By.xpath("//div[contains(@class, 'Modal') or contains(@class, 'Order_Modal')]"));
            System.out.println("Found modals: " + modals.size());
            
            for (WebElement modal : modals) {
                String text = modal.getText();
                System.out.println("Modal text: " + text);
                if (text.contains("Заказ оформлен")) {
                    return true;
                }
            }
            
            // Ищем по тексту
            List<WebElement> headers = driver.findElements(By.xpath("//*[contains(text(), 'Заказ оформлен')]"));
            return !headers.isEmpty();
            
        } catch (Exception e) {
            System.out.println("Check order error: " + e.getMessage());
            return false;
        }
    }
}