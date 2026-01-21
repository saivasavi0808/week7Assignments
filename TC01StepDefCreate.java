package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC01StepDefCreate extends BaseClass {
//launch the browser and load url
@Given("Launch browser and Load url")
public void launch_browser_and_load_url() {
	driver.get("http://leaftaps.com/opentaps/control/main");
}
//enter username
@When("Enter Username1")
public void enter_username1() {
	driver.findElement(By.id("username")).sendKeys("DemoSalesManager");		
}
//enter password
@When("Enter Password1")
public void enter_password1() {
	driver.findElement(By.id("password")).sendKeys("crmsfa");
}
//click on login button
@When("Click on login1")
public void click_on_login1() {
	driver.findElement(By.className("decorativeSubmit")).click();
}
//click on crmsfa link
@When("Click on crmsfa link1")
public void click_on_crmsfa_link1() {
	driver.findElement(By.linkText("CRM/SFA")).click();
}
//click on accounts
@When("Click on Account1")
public void click_on_account1() {

	driver.findElement(By.linkText("Accounts")).click();
}
//click on create account
@When("Click on Create Accounts")
public void click_on_create_accounts() {
	driver.findElement(By.partialLinkText("Create Account")).click();
}
//enter the account name
@When("Enter Account Name as (.*)$")
public void enter_account_name(String accName) {
	driver.findElement(By.id("accountName")).sendKeys(accName);
}
//enter the email address
@When("Enter Email address as (.*)$")
public void enter_email_address(String mail) {
    driver.findElement(By.xpath("//input[@id='primaryEmail']")).sendKeys(mail);
}
//click on create account for saving
@When("Click on CreateAccount to save")
public void click_on_create_account_to_save() {
	driver.findElement(By.className("smallSubmit")).click();
}
//verify whether account is created or not
@Then("Verify AccountName")
public void verify_account_name() {
	WebElement acc=driver.findElement(By.xpath("(//span[@class='tabletext'])[3]"));
	String accname=acc.getText();
	System.out.println("craeted account:"+accname);
}




}
