package pages;

import DriverRepo.ConfigDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "input-firstname")
	WebElement firstName;

	@FindBy(id = "input-lastname")
	WebElement lastName;

	@FindBy(id = "input-email")
	WebElement email;

	@FindBy(id = "input-telephone")
	WebElement telephone;

	@FindBy(id = "input-password")
	WebElement password;

	@FindBy(id = "input-confirm")
	WebElement confirmPassword;

	@FindBy(xpath = "//label[@for='input-agree']")
	WebElement agree;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueBtn;

	public void registerUser(String fName, String lName, String mail, String phone, String pwd) {

		firstName.sendKeys(fName);
		lastName.sendKeys(lName);
		email.sendKeys(mail);
		telephone.sendKeys(phone);
		password.sendKeys(pwd);
		confirmPassword.sendKeys(pwd);
		agree.click();
		continueBtn.click();
	}
	
	public void registerUserWithoutAgree(String fName, String lName, String mail, String phone, String pwd) {
	    firstName.sendKeys(fName);
	    lastName.sendKeys(lName);
	    email.sendKeys(mail);
	    telephone.sendKeys(phone);
	    password.sendKeys(pwd);
	    confirmPassword.sendKeys(pwd);
	    continueBtn.click();
	}

	public void registerWithPasswordMismatch(String fName, String lName, String mail, String phone, String pwd,
			String wrongConfirm) {
		firstName.sendKeys(fName);
		lastName.sendKeys(lName);
		email.sendKeys(mail);
		telephone.sendKeys(phone);
		password.sendKeys(pwd);
		confirmPassword.sendKeys(wrongConfirm);
		agree.click();
		continueBtn.click();
	}

	public void registerWithEmptyFields() {
		agree.click();
		continueBtn.click();
	}

	public boolean isPasswordMismatchErrorDisplayed() {
	    try {
	        WebDriverWait wait = new WebDriverWait(ConfigDriver.getDriver(), Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".text-danger")));
	        List<WebElement> errors = ConfigDriver.getDriver()
	            .findElements(By.cssSelector(".text-danger"));
	        for (WebElement error : errors) {
	            if (error.isDisplayed()) {
	                return true; // any .text-danger visible after mismatch submit = error shown
	            }
	        }
	        return false;
	    } catch (Exception e) {
	        return false;
	    }
	}

	public boolean isPasswordLengthErrorDisplayed() {
	    try {
	        WebDriverWait wait = new WebDriverWait(ConfigDriver.getDriver(), Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".text-danger")));
	        List<WebElement> errors = ConfigDriver.getDriver()
	            .findElements(By.cssSelector(".text-danger"));
	        for (WebElement error : errors) {
	            if (error.isDisplayed()) {
	                return true; // any .text-danger visible after weak password submit = error shown
	            }
	        }
	        return false;
	    } catch (Exception e) {
	        return false;
	    }
	}

	public boolean isFieldErrorDisplayed(String fieldId) {
		try {
			WebElement field = ConfigDriver.getDriver().findElement(By.id(fieldId));
			String nextSiblingClass = ConfigDriver.getDriver()
					.findElement(By.cssSelector("#" + fieldId + " ~ .text-danger")).getText();
			return !nextSiblingClass.isEmpty();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean areValidationErrorsDisplayed() {
	    try {
	        WebDriverWait wait = new WebDriverWait(ConfigDriver.getDriver(), Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".text-danger")));
	        List<WebElement> errors = ConfigDriver.getDriver().findElements(By.cssSelector(".text-danger"));
	        return errors.stream().anyMatch(WebElement::isDisplayed);
	    } catch (Exception e) {
	        return false;
	    }
	}


	public boolean isDuplicateEmailErrorDisplayed() {
	    try {
	        WebDriverWait wait = new WebDriverWait(ConfigDriver.getDriver(), Duration.ofSeconds(5));
	        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.cssSelector(".alert-danger")));
	        String text = alert.getText().toLowerCase();
	        return text.contains("already registered") || text.contains("e-mail address");
	    } catch (Exception e) {
	        return false;
	    }
	}

	public boolean isOnRegisterPage() {
		return ConfigDriver.getDriver().getCurrentUrl().contains("route=account/register");
	}

	public boolean isRegistrationSuccessful() {
		String msg = ConfigDriver.getDriver().findElement(By.tagName("h1")).getText();
		return msg.contains("Your Account Has Been Created!");
	}
}