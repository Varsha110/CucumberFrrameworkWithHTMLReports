package stepDefinitions;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.driverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pages.AccountPage;
import pages.homePage;
import pages.loginPage;
import utils.commonUtils;

public class Login {

	WebDriver driver;
	private loginPage LoginPage;
	private AccountPage accountPage;
	private commonUtils CommonUtils;

	@Given("User navigates to login page")
	public void user_navigates_to_login_page() {

		driver = driverFactory.getDriver();
		homePage HomePage = new homePage(driver);
		HomePage.clickOnMyAccount();
		LoginPage = HomePage.clickOnLogin();
	}

	@When("User  enters valid email address {string} in email field")
	public void user_enters_valid_email_address_in_email_field(String emailText) {
		
		LoginPage.enterEmailAddress(emailText);

	}

	@When("User enters valid password {string} in password field")
	public void user_enters_valid_password_in_password_field(String passwordText) {

		LoginPage.enterPassword(passwordText);
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
		accountPage = LoginPage.clickOnLoginButton();
	}

	@Then("User should be successfully logged in")
	public void user_should_be_successfully_logged_in() {

		Assert.assertTrue(accountPage.displayStatusOfEditYouurAccountInformation());
	}

	@When("User  enters invalid email address in email field")
	public void user_enters_invalid_email_address_in_email_field() {
		CommonUtils=new commonUtils();
		LoginPage.enterEmailAddress(CommonUtils.getEmailwithTimeStamp());

	}

	@When("User enters invalid password {string} in password field")
	public void user_enters_invalid_password_in_password_field(String invalidPasswordText) {
		LoginPage.enterPassword(invalidPasswordText);

	}

	@Then("User should get a warning message")
	public void user_should_get_a_warning_message() {
		Assert.assertTrue(
				LoginPage.getWarningMessageText().contains("Warning: No match for E-Mail Address and/or Password."));

	}

	@And("User doesnot enters email address in email field")
	public void user_doesnot_enters_email_address_in_email_field() {
		
		LoginPage.enterEmailAddress("");
		
	}

	@When("User doesnot enters password in password field")
	public void user_doesnot_enters_password_in_password_field() {
		LoginPage.enterPassword("");
		
	}

}
