import PageObject.HomePage;
import PageObject.LoginPage;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HomePageTests {

    private WebDriver driver;

    static Stream<Arguments> providedDataForSelectionMenuTest() {
        return Stream.of(
                Arguments.of("Булки", "Buns"),
                Arguments.of("Соусы", "Sauces"),
                Arguments.of("Начинки", "Fillings")
        );
    }

    @BeforeEach
    @Step("Prepare test data")
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://stellarburgers.nomoreparties.site/");
        driver.manage().window().maximize();
    }

    @Test
    public void checkOpenAccountPage(){
        String expectedResult = "Вход";
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        homePage.openAccountPage("AccountButton");
        loginPage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id='root']/div/main/div/h2[text()='Вход']")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @ParameterizedTest
    @MethodSource("providedDataForSelectionMenuTest")
    public void checkMenuSelection(String expectedResult, String menu) throws InterruptedException {
        HomePage homePage = new HomePage(driver);

        if (menu.equals("Buns")){
            homePage.selectMenu("Sauces");
        }

        homePage.selectMenu(menu);
        Thread.sleep(1000);
        String actualResult = driver.findElement(By.cssSelector(".tab_tab__1SPyG.tab_tab_type_current__2BEPc")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @AfterEach
    @Step("Remove test data")
    public void tearDown() {
        // Закрой браузер
        driver.quit();
    }

}
