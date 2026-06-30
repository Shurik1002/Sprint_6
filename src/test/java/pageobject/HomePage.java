package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class HomePage {

    private WebDriver driver;
    private String text;

    private By headerOrderButton = By.xpath(".//button[@class='Button_Button__ra12g']");
    private By middleOrderButton = By.xpath(".//button[contains(@class, 'Button_Middle__1CSJM')]");
    private By question;
    private By answer = By.xpath(".//div[@data-accordion-component='AccordionItemPanel']//p");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public HomePage(WebDriver driver, String text) {
        this.driver = driver;
        this.text = text;
    }

    private By getQuestion() {
        question =  By.xpath(".//div[text()='" + text + "']");
        return question;
    }

    public void orderButtonClick(String button) {
        switch (button){
            case "хедер":
                driver.findElement(headerOrderButton).click();
                break;
            case "средняя":
                WebElement element = driver.findElement(middleOrderButton);
                ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
                driver.findElement(middleOrderButton).click();
                break;


        }
    }

    public String questionClickAndGetAnswer() {

        WebElement select = driver.findElement(getQuestion());
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", select);

        select.click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(select));

        WebElement text = driver.findElement(with(answer).below(select));

        return text.getText();
    }



}
