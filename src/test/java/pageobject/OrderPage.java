package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPage {

    private WebDriver driver;

    private By nameInput = By.xpath(".//input[@placeholder='* Имя']");
    private By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");
    private By addressInput = By.xpath(".//input[contains(@placeholder,'* Адрес')]");
    private By subwayInput = By.xpath(".//input[@placeholder='* Станция метро']");
    private By phoneNumberInput = By.xpath(".//input[contains(@placeholder,'* Телефон')]");
    private By nextButton = By.xpath(".//button[text()='Далее']");
    private By stationButton = By.xpath(".//li[@data-index='4']//button");
    private By dateInput = By.xpath(".//input[contains(@placeholder,'* Когда')]");
    private By nextMonthButton = By.xpath(".//button[@aria-label='Next Month']");
    private By dayButton = By.xpath(".//div[text()='17']");
    private By leaseInput = By.xpath(".//div[text()='* Срок аренды']");
    private By daysSelector = By.xpath(".//div[text()='двое суток']");
    private By colorBlackCheckbox = By.id("black");
    private By colorGreyCheckbox = By.id("grey");
    private By commentInput = By.xpath(".//input[contains(@placeholder,'Комментарий')]");
    private By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']//button[text()='Заказать']");
    private By yesButton = By.xpath(".//div[@class='Order_Modal__YZ-d3']//button[text()='Да']");
    private By modal = By.className("Order_ModalHeader__3FDaJ");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void setName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void setSurname(String surname) {
        driver.findElement(surnameInput).sendKeys(surname);
    }

    public void sendAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void setSubwayStation() {
        driver.findElement(subwayInput).click();
        driver.findElement(stationButton).click();
    }

    public void setPhoneNumber(String number) {
        driver.findElement(phoneNumberInput).sendKeys(number);
    }

    public void nextButtonClick() {
        driver.findElement(nextButton).click();
    }

    public void setDate(String date) {
        if (date != null) {
            WebElement element = driver.findElement(dateInput);
            element.sendKeys(date);
            element.sendKeys(Keys.ENTER);
        } else {
            driver.findElement(dateInput).click();
            driver.findElement(nextMonthButton).click();
            driver.findElement(dayButton).click();
        }

    }

    public void setLeaseInput() {
        driver.findElement(leaseInput).click();
        driver.findElement(daysSelector).click();
    }

    public void setColor(String color) {
        switch(color) {
            case "чёрный":
                driver.findElement(colorBlackCheckbox).click();
                break;
            case "серый":
                driver.findElement(colorGreyCheckbox).click();
                break;
            case "оба":
                driver.findElement(colorBlackCheckbox).click();
                driver.findElement(colorGreyCheckbox).click();
                break;
            default:
                driver.findElement(colorGreyCheckbox);
        }

    }

    public void setComment(String comment) {
        if (comment != null) {
            driver.findElement(commentInput).sendKeys(comment);
        } else {
            driver.findElement(commentInput);
        }

    }

    public void orderButtonClick() {
        driver.findElement(orderButton).click();
    }

    public void yesButtonClick() {
        driver.findElement(yesButton).click();
    }

    public String getModalText() {
        return driver.findElement(modal).getText();
    }





}

