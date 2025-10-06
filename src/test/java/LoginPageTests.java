import ApiUtils.BasicActions;
import ApiUtils.CreateUserData;
import ApiUtils.LoginData;
import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.RegistrationPage;
import PageObject.RestorePasswordPage;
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

public class LoginPageTests {

    private WebDriver driver;

    String token;

    static Stream<Arguments> providedDataForCheckSuccessfulLoginFromHomePage() {
        return Stream.of(
                Arguments.of("AccountButton"),
                Arguments.of("LoginButton")
        );
    }

    @BeforeEach
    @Step("Prepare test data")
    public void setUp() {
        CreateUserData userData = new CreateUserData("Test1998", "123456", "test1998@gmail.com");
        LoginData loginData = new LoginData("test1998@gmail.com", "123456");
        BasicActions action = new BasicActions();
        action.createUser(userData);
        token = action.getToken(loginData);
        driver = new ChromeDriver();
        driver.get("https://stellarburgers.nomoreparties.site/");
        driver.manage().window().maximize();
    }

    @ParameterizedTest
    @MethodSource("providedDataForCheckSuccessfulLoginFromHomePage")
    public void checkSuccessfulLoginFromHomePage(String button){
        String expectedResult = "Соберите бургер";
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        homePage.openAccountPage(button);
        loginPage.waitForLoadPage();
        loginPage.fillInFields("test1998@gmail.com", "123456");
        loginPage.clickLoginButton();
        homePage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/section[1]/h1")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void checkSuccessfulLoginFromRegistrationPage(){
        String expectedResult = "Соберите бургер";
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);
        homePage.openAccountPage("LoginButton");
        loginPage.clickRegistrationButton();
        registrationPage.clickLoginButton();
        loginPage.waitForLoadPage();
        loginPage.fillInFields("test1998@gmail.com", "123456");
        loginPage.clickLoginButton();
        homePage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/section[1]/h1")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void checkSuccessfulLoginFromRestorePasswordPage(){
        String expectedResult = "Соберите бургер";
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RestorePasswordPage restorePasswordPage = new RestorePasswordPage(driver);
        homePage.openAccountPage("LoginButton");
        loginPage.clickRestorePasswordButton();
        restorePasswordPage.clickLoginButton();
        loginPage.waitForLoadPage();
        loginPage.fillInFields("test1998@gmail.com", "123456");
        loginPage.clickLoginButton();
        homePage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/section[1]/h1")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @AfterEach
    @Step("Remove test data")
    public void tearDown() {
        BasicActions action = new BasicActions();
        if (token != null) {
            action.deleteUser(token);
            token = null;
        }
        driver.quit();
    }
}
