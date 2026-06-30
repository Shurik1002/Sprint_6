import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pageobject.HomePage;
import pageobject.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateOrderTest {
    private WebDriver driver;

    private static Stream<Arguments> orderProvider() {
        return Stream.of(
                Arguments.of("хедер", "05.08.2026", "чёрный", "коммент"),
                Arguments.of("средняя", "05.08.2026", "серый", null),
                Arguments.of("хедер", null, "оба", "коммент"),
                Arguments.of("средняя", null, "никакой", null)
        );
    }

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
//      driver = new FirefoxDriver();
    }

    @ParameterizedTest
    @MethodSource("orderProvider")
    public void createOrderTest(String button, String date, String color, String comment) {
        driver.get("https://qa-scooter.education-services.ru");

        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);

        homePage.orderButtonClick(button);
        orderPage.setName("Иванов");
        orderPage.setSurname("Иван");
        orderPage.sendAddress("Москва");
        orderPage.setSubwayStation();
        orderPage.setPhoneNumber("89000000000");
        orderPage.nextButtonClick();
        orderPage.setDate(date);
        orderPage.setLeaseInput();
        orderPage.setColor(color);
        orderPage.setComment(comment);
        orderPage.orderButtonClick();
        orderPage.yesButtonClick();
        assertTrue(orderPage.getModalText().startsWith("Заказ оформлен"));


    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

}
