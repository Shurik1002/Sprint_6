import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pageobject.HomePage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FAQTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
//      driver = new FirefoxDriver();
    }

    @ParameterizedTest
    @CsvFileSource(
            resources = "/select_test.csv",
            numLinesToSkip = 1,
            delimiter = ','
    )
    public void allQuestionsClickAndCheckAnswersTest(String string, String expected) {
        driver.get("https://qa-scooter.education-services.ru");

        HomePage homePage = new HomePage(driver, string);

        String actual = homePage.questionClickAndGetAnswer();

        assertEquals(expected, actual);

    }


    @AfterEach
    void tearDown() {
        driver.quit();
    }


}
