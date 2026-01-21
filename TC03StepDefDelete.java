package steps;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC03StepDefDelete extends BaseClass {

/*@Given("Launch browser and Load url")
public void launch_browser_and_load_url() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}*/
//enter username
@When("Enter Username2")
public void enter_username2() {
	driver.findElement(By.id("username")).sendKeys("DemoSalesManager");		
}
//enter password
@When("Enter Password2")
public void enter_password2() {
	driver.findElement(By.id("password")).sendKeys("crmsfa");
}
//click on login
@When("Click on login2")
public void click_on_login2() {
	driver.findElement(By.className("decorativeSubmit")).click();
}
//click on crmsfa link
@When("Click on crmsfa link2")
public void click_on_crmsfa_link2() {
	driver.findElement(By.linkText("CRM/SFA")).click();
}
//click on account
@When("Click on Account2")
public void click_on_account2() {
	driver.findElement(By.linkText("Accounts")).click();
}
//click on find accounts
@When("Click on Find Accounts")
public void click_on_find_accounts() {
	driver.findElement(By.xpath("//a[text()='Find Accounts']")).click();
}
//click on email
@When("Click on Email to delete")
public void click_on_email_to_delete() {
	driver.findElement(By.xpath("//span[text()='Email']")).click();
}
//enter the email address to find account
@When("Enter Emailaddress to delete as (.*)$")
public void enter_emailaddress_to_delete(String mm) {
	driver.findElement(By.xpath("//input[@name='emailAddress']")).sendKeys(mm);
}
//click on find accounts
@When("Click on find the accounts2")
public void click_on_find_the_accounts2() throws InterruptedException {
	Thread.sleep(2000);
	 driver.findElement(By.xpath("//button[text()='Find Accounts']")).click();
}
//click on first resultant account
@When("Click on resultant")
public void click_on_resultant() throws InterruptedException {
	Thread.sleep(5000);
	driver.findElement(By.xpath("(//a[@class='linktext'])[4]")).click();
}
//click on deactivate
@When("Click on deactivate")
public void click_on_deactivate() {
    driver.findElement(By.xpath("//a[text()='Deactivate Account']")).click();
}
//accepting the alert
@When("accept alert")
public void accept_alert() throws InterruptedException {
	Thread.sleep(3000);
    Alert alert=driver.switchTo().alert();
    Thread.sleep(3000);
    alert.accept();
}
//verift the whether account deleted or  not
@Then("verify deleted message")
public void verify_deleted_message() {
    String dd=driver.findElement(By.xpath("//span[@class='subSectionWarning']")).getText();
    System.out.println(dd);
    if(dd.contains("deactivated")) {
    	System.out.println("account deleted");
    }else {
    	System.out.println("account not  deleted");
    }
}


}
