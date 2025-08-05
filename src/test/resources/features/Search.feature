Feature: Search Functionality

Scenario: User searches for a valid product
Given User opens the application
When User enters valid product  "HP" in Search box field
And User clicks on Search button
Then Valid product should be displayed

Scenario: User searches for an invalid product
Given User opens the application
When User enters invalid product  "Honda" in Search box field
And User clicks on Search button
Then Proper warning message should be displayed

Scenario: User searches withou any product
Given User opens the application
When User doesnot enters any product in Search box field
And User clicks on Search button
Then Proper warning message should be displayed
