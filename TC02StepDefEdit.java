package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC02StepDefEdit extends BaseClass {

/*@Given("Launch browser and Load url")
public void launch_browser_and_load_url() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}*/
//enter username
@When("Enter Username3")
public void enter_username3() {
	driver.findElement(By.id("username")).sendKeys("DemoSalesManager");		
}
//enter password
@When("Enter Password3")
public void enter_password3() {
	driver.findElement(By.id("password")).sendKeys("crmsfa");
}
//click on login
@When("Click on login3")
public void click_on_login3() {
	driver.findElement(By.className("decorativeSubmit")).click();
}
//click on crmsfa link
@When("Click on crmsfa link3")
public void click_on_crmsfa_link3() {
    driver.findElement(By.linkText("CRM/SFA")).click();
}
//click on accounts
@When("Click on Account3")
public void click_on_account3() {
	driver.findElement(By.linkText("Accounts")).click();
}
//click on find accounts
@When("Click on find")
public void click_on_find() {
    driver.findElement(By.xpath("//a[text()='Find Accounts']")).click();
}
//click on email
@When("Click on Email")
public void click_on_email() {
    driver.findElement(By.xpath("//span[text()='Email']")).click();
}
//enter emailaddress of account to edit
@When("Enter Emailaddress as (.*)$")
public void enter_emailaddress(String emailadd) {
    driver.findElement(By.xpath("//input[@name='emailAddress']")).sendKeys(emailadd);
}
//click on find account
@When("Click on find accounts1")
public void click_on_find_accounts1() throws InterruptedException {
	Thread.sleep(2000);
    driver.findElement(By.xpath("//button[text()='Find Accounts']")).click();
}
//click on resultant account to be edited
@When("Click on resultant account")
public void click_on_resultant_account() throws InterruptedException {
	Thread.sleep(5000);
    driver.findElement(By.xpath("(//a[@class='linktext'])[4]")).click();
}
//click on edit
@When("Click on Edit")
public void click_on_edit() {
    driver.findElement(By.xpath("(//a[@class='subMenuButton'])[1]")).click();
}
//edit the name
@When("Edit account name as (.*)$")
public void edit_account_name(String editName) {
	
	WebElement aa=driver.findElement(By.id("accountName"));
	aa.clear();
	aa.sendKeys(editName);
}
//click on save
@When("Click on save")
public void click_on_save() {
    driver.findElement(By.xpath("//input[@class='smallSubmit']")).click();
}
//verify whether the accname is edited or not
@Then("verify edited accName")
public void verify_edited_acc_name() {
	WebElement acc=driver.findElement(By.xpath("(//span[@class='tabletext'])[3]"));
	String accname=acc.getText();
	System.out.println("edited AccountName:"+accname);
	
}




}
