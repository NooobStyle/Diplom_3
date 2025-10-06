import ApiUtils.BasicActions;
import ApiUtils.LoginData;
import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.RegistrationPage;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationPageTests {

    private WebDriver driver;
    String token;

    @BeforeEach
    @Step("Prepare test data")
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://stellarburgers.nomoreparties.site/");
        driver.manage().window().maximize();
    }

    @Test
    public void checkRegistrationWithShortPassword(){
        String expectedResult = "Некорректный пароль";
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);
        homePage.openAccountPage("AccountButton");
        loginPage.clickRegistrationButton();
        registrationPage.fillInFields("Test1993", "test1993@gmail.com", "12345");
        registrationPage.clickRegistrationButton();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/div/form/fieldset[3]/div/p")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void checkSuccessfulRegistration(){
        String expectedResult = "Войти";
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);
        homePage.openAccountPage("AccountButton");
        loginPage.clickRegistrationButton();
        registrationPage.fillInFields("Test1998", "test1998@gmail.com", "123456");
        registrationPage.clickRegistrationButton();
        loginPage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/div/form/button")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @AfterEach
    @Step("Remove test data")
    public void tearDown() {
        LoginData loginData = new LoginData("test1998@gmail.com", "123456");
        BasicActions action = new BasicActions();
        token = action.getToken(loginData);
        if (token != null) {
            action.deleteUser(token);
            token = null;
        }
        driver.quit();
    }

}
