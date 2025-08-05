package stepDefinitions;

import java.util.Date;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.driverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pages.AccountAccessPage;
import pages.RegisterPage;
import pages.homePage;
import utils.commonUtils;

public class Register {

	WebDriver driver;
	private RegisterPage registerPage;
	private AccountAccessPage accountAccessPage;
	private commonUtils CommonUtils;

	@Given("User navigates to Register Account page")
	public void user_navigates_to_register_account_page() {
		
		driver = driverFactory.getDriver();
		homePage HomePage = new homePage(driver);
		HomePage.clickOnMyAccount();
		registerPage = HomePage.clickOnRegister();

	}

	@When("User enters the details in th below fields")
	public void user_enters_the_details_in_th_below_fields(DataTable dataTable) {
		Map<String, String> dataMap = dataTable.asMap(String.class, String.class);
		CommonUtils=new commonUtils();
		registerPage.enterFirstName(dataMap.get("firstName"));
		registerPage.enterLastName(dataMap.get("lastName"));
		registerPage.enterEmail(CommonUtils.getEmailwithTimeStamp());
		registerPage.enterTelephone(dataMap.get("telephone"));
		registerPage.enterPassword(dataMap.get("password"));
		registerPage.enterConfirmPassword(dataMap.get("password"));
		
	}
	
	@When("User enters the details in th below fields with duplicate email")
	public void User_enters_the_details_in_th_below_fields_with_duplicate_email(DataTable dataTable) {
		Map<String, String> dataMap1 = dataTable.asMap(String.class,String.class);
		
		registerPage.enterFirstName(dataMap1.get("firstName"));
		registerPage.enterLastName(dataMap1.get("lastName"));
		registerPage.enterEmail(dataMap1.get("email"));
		registerPage.enterTelephone(dataMap1.get("telephone"));
		registerPage.enterPassword(dataMap1.get("password"));
		registerPage.enterConfirmPassword(dataMap1.get("password"));
	
	}

	@When("User selects privacy policy")
	public void user_selects_privacy_policy() {
		
		registerPage.selectPrivacyPolicy();
	}

	@Then("User account should be created successfully")
	public void user_account_should_be_created_successfully() {
			
		Assert.assertEquals("Your Account Has Been Created!", accountAccessPage.getPageHeading() );
	}

	@When("User selects Yes for Newsletter")
	public void user_selects_yes_for_newsletter() {
		registerPage.selectNewsLetter();
	}

	@When("User clicks on Continue button")
	public void user_clicks_on_continue_button() {
		accountAccessPage = registerPage.continueButton();
	}

	@Then("User should get proper warning message about duplicate email")
	public void user_should_get_proper_warning_message_about_duplicate_email() {
		Assert.assertEquals("Warning: E-Mail Address is already registered!",registerPage.getWarningMessage() );
		;
	}

	@When("User doesnot enter any details in any fields")
	public void user_doesnot_enter_any_details_in_any_fields() {
		 System.out.println();
	}

	@Then("User should get proper warning message for every mandatory field")
	public void user_should_get_proper_warning_message_for_every_mandatory_field() {
		Assert.assertTrue(registerPage.getWarningMessage().contains("Warning: You must agree to the Privacy Policy!"));
		Assert.assertEquals("First Name must be between 1 and 32 characters!",
				registerPage.getFirstNameWarningMessage());
		Assert.assertEquals("Last Name must be between 1 and 32 characters!",
				registerPage.getLastNameWarningMessage());
		
		Assert.assertEquals("E-Mail Address does not appear to be valid!",
				registerPage.getEmailWarningMessage());
		Assert.assertEquals("Telephone must be between 3 and 32 characters!",
				registerPage.getTelephoneWarning());
		Assert.assertEquals("Password must be between 4 and 20 characters!",
				registerPage.getPasswordWarning());

	}
	
	
}
