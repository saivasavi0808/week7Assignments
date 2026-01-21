Feature: Login into leaftaps application to create account

Scenario: Create account with positive credentials

Given Launch browser and Load url
When Enter Username1
When Enter Password1
When Click on login1
And Click on crmsfa link1
And Click on Account1
And Click on Create Accounts
And Enter Account Name as <accname>
And Enter Email address as <email>
And Click on CreateAccount to save
Then Verify AccountName
Examples:
|accname|email|
|vasu|s@gmail.com|
|sai|i@gmail.com|