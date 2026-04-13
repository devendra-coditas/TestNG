package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "My account")
    WebElement myAccount;

    @FindBy(linkText = "Login")
    WebElement login;

    @FindBy(linkText = "Register")
    WebElement register;

    public void clickMyAccounts() {
        myAccount.click();
    }

    public void clickLogin() {
        login.click();
    }

    public void clickRegister() {
        register.click();
    }
}
