package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	WebDriver driver;
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="input-firstname")
	private WebElement firstNameField;
	
	@FindBy(id="input-lastname")
	private WebElement lastNameField;
	
	@FindBy(id="input-email")
	private WebElement emailField;
	
	@FindBy(id="input-telephone")
	private WebElement telephoneField;
	
	@FindBy(id="input-password")
	private WebElement passwordField;
	
	@FindBy(id="input-confirm")
	private WebElement confirmPasswordField;
	
	@FindBy(name="agree")
	private WebElement selectPrivacyPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement clickOnContinueButton;
	
	@FindBy(xpath="//input[@name='newsletter'][@value='1']")
	private WebElement YesToNewsLetter;
	
	@FindBy(xpath="//div[contains(@class,'alert alert-danger alert-dismissible')]")
	private WebElement warningMessage;
	
	@FindBy(xpath="//div[contains(text(),'First Name must be between 1 and 32 characters!')]")
	private WebElement firstNameWarning;
	
	@FindBy(xpath="//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")
	private WebElement lastNameWarning;
	
	@FindBy(xpath="//div[contains(text(),'E-Mail Address does not appear to be valid!')]")
	private WebElement emailWarning;
	
	@FindBy(xpath="//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")
	private WebElement telephoneWarning;
	
	@FindBy(xpath="//div[contains(text(),'Password must be between 4 and 20 characters!')]")
	private WebElement passwordWarning;
	
	public void enterFirstName(String firstName) {
		firstNameField.sendKeys(firstName);
	}
	
	public void enterLastName(String lastName) {
		lastNameField.sendKeys(lastName);
	}
	
	public void enterEmail(String eMail) {
		emailField.sendKeys(eMail);
	}
	
	public void enterTelephone(String telephone) {
		telephoneField.sendKeys(telephone);
	}

	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}
	
	public void enterConfirmPassword(String confirmPassword) {
		confirmPasswordField.sendKeys(confirmPassword);
	}
	
	public void selectPrivacyPolicy() {
		selectPrivacyPolicy.click();
	}
	
	public AccountAccessPage continueButton() {
		clickOnContinueButton.click();
		return new AccountAccessPage(driver);
	}
	
	public void selectNewsLetter() {
		YesToNewsLetter.click();
	}
	
	public String getWarningMessage() {
		return warningMessage.getText();
	}
	
	public String getFirstNameWarningMessage() {
		return firstNameWarning.getText();
	}
	
	public String getLastNameWarningMessage() {
		return lastNameWarning.getText();
	}
	
	public String getEmailWarningMessage() {
		return emailWarning.getText();
	}
	
	public String getTelephoneWarning() {
		return telephoneWarning.getText();
	}
	
	public String getPasswordWarning() {
		return passwordWarning.getText();
	}
}
