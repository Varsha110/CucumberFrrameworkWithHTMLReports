Feature: Login Functionality

Scenario: Login with valid credentials

Given User navigates to login page
When User  enters valid email address "varsha.thakur1193@gmail.com" in email field
And  User enters valid password "@Maapapa0515" in password field
And User clicks on login button
Then User should be successfully logged in

Scenario: Login with invalid credentials

Given User navigates to login page
When User  enters invalid email address in email field
And  User enters invalid password "@Maapapa055" in password field
And User clicks on login button
Then User should get a warning message

Scenario: Login with valid email address and invalid password

Given User navigates to login page
When User  enters valid email address "varsha.thakur1193@gmail.com" in email field
And  User enters invalid password "@Maapapa051" in password field
And User clicks on login button
Then User should get a warning message

Scenario: Login with invalid email address and valid password

Given User navigates to login page
When User  enters invalid email address in email field
And  User enters valid password "@Maapapa0515" in password field
And User clicks on login button
Then User should get a warning message

Scenario: Login without any credentials

Given User navigates to login page
When User doesnot enters email address in email field
And  User doesnot enters password in password field
And User clicks on login button
Then User should get a warning message



