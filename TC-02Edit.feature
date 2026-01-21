Feature: Login into leaftaps application to edit account

Scenario: Edit account with positive credentials

Given Launch browser and Load url
When Enter Username2
When Enter Password2
When Click on login2
And Click on crmsfa link2
And Click on Account2
And Click on find
And Click on Email
And Enter Emailaddress as <mail1>
And Click on find accounts1
And Click on resultant account
And Click on Edit
And Edit account name as <editacc>
And Click on save
Then verify edited accName
Examples:
|mail1|editacc|
|s@gmail.com|vasavi|
|i@gmail.com|honey|

