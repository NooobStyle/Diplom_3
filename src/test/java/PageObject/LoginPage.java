package PageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static java.time.Duration.ofSeconds;

public class LoginPage {

    private WebDriver driver;

    private By emailInput = By.xpath("//*[@id=\"root\"]/div/main/div/form/fieldset[1]/div/div/input");
    private By passwordInput = By.xpath("//*[@id=\"root\"]/div/main/div/form/fieldset[2]/div/div/input");
    private By loginButton = By.xpath("//*[@id=\"root\"]/div/main/div/form/button");
    private By registrationButton = By.xpath("//*[@id=\"root\"]/div/main/div/div/p[1]/a");
    private By restorePasswordButton = By.xpath("//*[@id=\"root\"]/div/main/div/div/p[2]/a");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void waitForLoadPage(){
        new WebDriverWait(driver, ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='root']/div/main/div/h2[text()='Вход']")));
    }

    @Step("Fill login fields")
    public void fillInFields(String email, String password){
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Click login button")
    public void clickLoginButton(){
        driver.findElement(loginButton).click();
    }

    @Step("Click registration button")
    public void clickRegistrationButton(){
        driver.findElement(registrationButton).click();
    }

    @Step("Click restore password button")
    public void clickRestorePasswordButton(){
        driver.findElement(restorePasswordButton).click();
    }

}
