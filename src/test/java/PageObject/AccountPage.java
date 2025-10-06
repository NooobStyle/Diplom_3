package PageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static java.time.Duration.ofSeconds;

public class AccountPage {

    private WebDriver driver;

    private By constructorButton = By.xpath("//*[@id=\"root\"]/div/header/nav/ul/li[1]/a");
    private By logo = By.xpath("//*[@id=\"root\"]/div/header/nav/div");
    private By logoutButton = By.xpath("//*[@id=\"root\"]/div/main/div/nav/ul/li[3]/button");


    public AccountPage(WebDriver driver){
        this.driver = driver;
    }

    public void waitForLoadPage(){
        new WebDriverWait(driver, ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/main/div/nav/ul/li[1]/a[text()='Профиль']")));
    }

    @Step("Click constructor button")
    public void clickConstructorButton(){
        driver.findElement(constructorButton).click();
    }

    @Step("Click constructor button")
    public void clickLogo(){
        driver.findElement(logo).click();
    }

    @Step("Click logout button")
    public void clickLogoutButton(){
        driver.findElement(logoutButton).click();
    }

}
