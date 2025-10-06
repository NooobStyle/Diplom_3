import ApiUtils.BasicActions;
import ApiUtils.CreateUserData;
import ApiUtils.LoginData;
import PageObject.AccountPage;
import PageObject.HomePage;
import PageObject.LoginPage;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountPageTests {

    private WebDriver driver;

    String token;

    @BeforeEach
    @Step("Prepare test data")
    public void setUp() {
        CreateUserData userData = new CreateUserData("Test1998", "123888", "test1998@gmail.com");
        LoginData loginData = new LoginData("test1998@gmail.com", "123888");
        BasicActions action = new BasicActions();
        action.createUser(userData);
        token = action.getToken(loginData);
        driver = new ChromeDriver();
        driver.get("https://stellarburgers.nomoreparties.site/");
        driver.manage().window().maximize();
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        homePage.waitForLoadPage();
        homePage.openAccountPage("AccountButton");
        loginPage.waitForLoadPage();
        loginPage.fillInFields("test1998@gmail.com", "123888");
        loginPage.clickLoginButton();
        homePage.waitForLoadPage();
        homePage.clickAccountButton();
        accountPage.waitForLoadPage();
    }

    @Test
    public void checkOpenConstructor(){
        String expectedResult = "Соберите бургер";
        HomePage homePage = new HomePage(driver);
        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickConstructorButton();
        homePage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/section[1]/h1[text()='Соберите бургер']")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void checkOpenConstructorWithLogo(){
        String expectedResult = "Соберите бургер";
        HomePage homePage = new HomePage(driver);
        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickLogo();
        homePage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/section[1]/h1[text()='Соберите бургер']")).getText();
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void checkLogout(){
        String expectedResult = "Вход";
        LoginPage loginPage = new LoginPage(driver);
        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickLogoutButton();
        loginPage.waitForLoadPage();
        String actualResult = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/div/h2")).getText();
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
