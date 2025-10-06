package PageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import static java.time.Duration.ofSeconds;

public class HomePage {

    private WebDriver driver;

    private By accountButton = By.xpath("//*[@id=\"root\"]/div/header/nav/a");
    private By loginButton = By.xpath("//*[@id=\"root\"]/div/main/section[2]/div/button");
    private By selectionMenuBuns = By.xpath("//*[@id=\"root\"]/div/main/section[1]/div[1]/div[1]");
    private By selectionMenuSauces = By.xpath("//*[@id=\"root\"]/div/main/section[1]/div[1]/div[2]");
    private By selectionMenuFillings = By.xpath("//*[@id=\"root\"]/div/main/section[1]/div[1]/div[3]");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public void waitForLoadPage(){
        new WebDriverWait(driver, ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/main/section[1]/h1[text()='Соберите бургер']")));
    }

    @Step("Open account page")
    public void openAccountPage(String button){
        if(button.equals("AccountButton")) {
            driver.findElement(accountButton).click();
        } else if (button.equals("LoginButton")) {
            driver.findElement(loginButton).click();
        }
    }

    @Step("Click account button")
    public void clickAccountButton(){
        driver.findElement(accountButton).click();
    }

    @Step("Open account page")
    public void selectMenu(String menu){
        if(menu.equals("Buns")) {
            driver.findElement(selectionMenuBuns).click();
        } else if (menu.equals("Sauces")) {
            driver.findElement(selectionMenuSauces).click();
        } else if (menu.equals("Fillings")) {
            driver.findElement(selectionMenuFillings).click();
        }
    }
}
