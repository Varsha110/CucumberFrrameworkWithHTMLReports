package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.driverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchResultsPage;
import pages.homePage;

public class Search {
	WebDriver driver;
	private homePage HomePage ;
	private SearchResultsPage searchResultssPage;
	

	@Given("User opens the application")
	public void user_opens_the_application() {
		driver = driverFactory.getDriver();
	}

	@When("User enters valid product  {string} in Search box field")
	public void user_enters_valid_product_in_search_box_field(String productName) {
		HomePage= new homePage(driver);
		HomePage.enterProductOnSearchBoxield(productName);
	}

	@When("User clicks on Search button")
	public void user_clicks_on_search_button() {
		searchResultssPage = HomePage.clickOnSearchButton();
	}

	@Then("Valid product should be displayed")
	public void valid_product_should_be_displayed() {
		
		Assert.assertTrue(searchResultssPage.displayStatusOfHPProoduct());
	}

	@When("User enters invalid product  {string} in Search box field")
	public void user_enters_invalid_product_in_search_box_field(String invalidProductName) {
		HomePage= new homePage(driver);
		HomePage.enterProductOnSearchBoxield(invalidProductName);
		
	}

	@Then("Proper warning message should be displayed")
	public void proper_warning_message_should_be_displayed() {
	
// Assert.assertTrue(searchResultssPage.getWarningMessage());
	int a=1/0;
	System.out.println(a);
}

@When("User doesnot enters any product in Search box field")
	public void user_doesnot_enters_any_product_in_search_box_field() {
		HomePage= new homePage(driver);
	}
}
