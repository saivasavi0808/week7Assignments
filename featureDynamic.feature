Feature: Login functionality in salesforce application

Scenario Outline: Enter account name with multiple set of data

Given Launch ChromeBrowser and Load salesforce url
When Enter Username
When Enter Password
When click on login
And Click on toggle menu button 
And Click view All 
And click Sales from App Launcher
And Click on Accounts tab
And Click on New button
And Enter account name as <AccountName> 
And Select Ownership 
And Click save 
Then verify Account name 
Examples:
|AccountName|
|Vasavi|
|Sai|
