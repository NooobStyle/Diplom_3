package PageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static java.time.Duration.ofSeconds;

public class RestorePasswordPage {

    private WebDriver driver;

    private By emailInput = By.xpath("//*[@id=\"root\"]/div/main/div/form/fieldset/div/div/input");
    private By restoreButton = By.xpath("//*[@id=\"root\"]/div/main/div/form/button");
    private By loginButton = By.xpath("//*[@id=\"root\"]/div/main/div/div/p/a");

    public RestorePasswordPage(WebDriver driver){
        this.driver = driver;
    }

    public void waitForLoadPage(){
        new WebDriverWait(driver, ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/main/div/form/button[text()='Восстановить']")));
    }

    @Step("Fill email field")
    public void fillEmailField(String email){
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Click login button")
    public void clickLoginButton(){
        driver.findElement(loginButton).click();
    }

    @Step("Click restore button")
    public void clickRestoreButton(){
        driver.findElement(restoreButton).click();
    }
}
