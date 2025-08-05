Feature: Registration functionality

Scenario: User creates an account only with mandatory fields

Given User navigates to Register Account page
When User enters the details in th below fields
|firstName|Varsha|
|lastName|Thakur|
|telephone|12345567890|
|password|12345|
And User selects privacy policy
And User clicks on Continue button
Then User account should be created successfully

Scenario: User creates an account with all fields

Given User navigates to Register Account page
When User enters the details in th below fields
|firstName|Varsha|
|lastName|Thakur|
|telephone|12345567890|
|password|12345|
And User selects Yes for Newsletter
And User selects privacy policy
And User clicks on Continue button
Then User account should be created successfully

Scenario: User creates a duplicate account

Given User navigates to Register Account page
When User enters the details in th below fields with duplicate email
|firstName|Varsha|
|lastName|Thakur|
|email|varsha.thakur1102@gmail.com|
|telephone|12345567890|
|password|12345|
And User selects Yes for Newsletter
And User selects privacy policy
And User clicks on Continue button
Then User should get proper warning message about duplicate email

Scenario: User creates an account without any details

Given User navigates to Register Account page
When User doesnot enter any details in any fields
And User clicks on Continue button
Then User should get proper warning message for every mandatory field
