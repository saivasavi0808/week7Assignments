Feature: Login into leaftaps application to delete account

Scenario: Delete account with positive credentials

Given Launch browser and Load url
When Enter Username3
When Enter Password3
When Click on login3
And Click on crmsfa link3
And Click on Account3
And Click on Find Accounts
And Click on Email to delete
And Enter Emailaddress to delete as <mail2>
And Click on find the accounts2
And Click on resultant
And Click on deactivate
And accept alert
Then verify deleted message
Examples:
|mail2|
|s@gmail.com|
|i@gmail.com|
