Feature: Login and edit account in salesforce application

Scenario: Login with positive Credentials

Given Launch ChromeBrowser and Load salesforce url
When Enter Username
When Enter Password
When click on login
When Click the App Launcher Icon 
And Select Accounts
And Search for the account 
And Click the dropdown icon
And select Edit
And Set Type 
And Set Industry 
And Enter the Billing Address as '7/41 pulivendula,AP,516390'
And Enter the Shipping Address as '7/41B Pulivendula, kadapa'
And Set Customer Priority 
And Set SLA
And Set Active 
And Enter a unique number as '7678896554'
And Set Upsell Opportunity 
And Click Save 
Then verify the phone number.