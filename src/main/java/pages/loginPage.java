package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	WebDriver driver;

	public loginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="input-email")
	private WebElement emailTextField;
	
	@FindBy(id="input-password")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//input[@value=\"Login\"]")
	private WebElement loginButton;
	
	@FindBy(xpath="//div[contains(@class,'alert alert-danger alert-dismissible')]")
	private WebElement warningMessage;
	
	
	public void enterEmailAddress(String EmailAddress) {
		emailTextField.sendKeys(EmailAddress);
	}
	
	public void enterPassword(String Password) {
		passwordTextField.sendKeys(Password);
	}
	
	public AccountPage clickOnLoginButton() {
		loginButton.click();
		return new AccountPage(driver);
	}
	
	public String getWarningMessageText() {
		return warningMessage.getText();
	}
}
