package stepdef;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdefinition {
	public ChromeOptions options;
	public ChromeDriver driver;
	//launch browser and load url
	@Given("Launch ChromeBrowser and Load salesforce url")
	public void launch_chrome_browser_and_load_salesforce_url() {
		options = new ChromeOptions();
		options.addArguments("user-data-dir=C:\\Selenium\\ChromeProfile");
		driver = new ChromeDriver(options);
		//load url
		driver.get("https://login.salesforce.com\r\n");
		//maximize window
		driver.manage().window().maximize();
	}
	//enter username
	@When("Enter Username")
	public void enter_username() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("mopurisaivasavi870@agentforce.com");
	}
    //Enter password
	@When("Enter Password")
	public void enter_password() {
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Saivasavi@08");
	}
    //click on login
	@When("click on login")
	public void click_on_login() {
		driver.findElement(By.xpath("//input[@id='Login']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	//click on App Launcher
	@When("Click the App Launcher Icon")
	public void click_the_app_launcher_icon() throws InterruptedException {
		driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='View All']")).click();
	}
    //click on accounts
	@When("Select Accounts")
	public void select_accounts() throws InterruptedException {
		Thread.sleep(4000);
		WebElement scrollDown = driver.findElement(By.xpath("//p[text()='Action Hub']"));
		Actions act2 = new Actions(driver);
		
		act2.scrollToElement(scrollDown).perform();
		Thread.sleep(4000);
	    driver.findElement(By.xpath("//p[text()='Accounts']")).click();
	    
	}

	@When("Search for the account")
	public void search_for_the_account() throws InterruptedException {
		Thread.sleep(4000);
	    WebElement dd=driver.findElement(By.xpath("(//input[@class='slds-input'])[1]"));
	    dd.sendKeys("sai vasavi");
	    dd.sendKeys(Keys.ENTER);
	    
	
	    }
    //click on dropdown of account to be edit
	@When("Click the dropdown icon")
	public void click_the_dropdown_icon() throws InterruptedException {	
	Thread.sleep(4000);
    driver.findElement(By.xpath("(//button[@part='button button-icon'])[18]")).click();
	}
	//click on edit
	@When("select Edit")
	public void select_edit() throws InterruptedException {
		Thread.sleep(4000);
	    driver.findElement(By.xpath("//a[@title='Edit']")).click();
	}
	//Set Type to Technology Partner.
    @When("Set Type")
	public void set_type() {
    	WebElement scrollDown1 = driver.findElement(By.xpath("//label[text()='Billing Country']"));
		Actions act3 = new Actions(driver);
		
		act3.scrollToElement(scrollDown1).perform();
		driver.findElement(By.xpath("(//button[@type='button'])[33]")).click();
		driver.findElement(By.xpath("//span[text()='Technology Partner']")).click();
	}
    //Set Industry to Healthcare
	@When("Set Industry")
	public void set_industry() {
	    driver.findElement(By.xpath("(//button[@type='button'])[36]")).click();
	    WebElement scrollDown2 = driver.findElement(By.xpath("//span[text()='Hospitality']"));
		Actions act4 = new Actions(driver);
		
		act4.scrollToElement(scrollDown2).perform(); 
		driver.findElement(By.xpath("//span[text()='Healthcare']")).click();
	}

	@When("Enter the Billing Address as {string}")
	public void enter_the_billing_address_as(String BAdd) {
		WebElement scrollDown3 = driver.findElement(By.xpath("//label[text()='Billing City']"));
		Actions act5 = new Actions(driver);
		
		act5.scrollToElement(scrollDown3).perform(); 
		driver.findElement(By.xpath("(//textarea[@class='slds-textarea'])[1]")).sendKeys(BAdd);
	}

	@When("Enter the Shipping Address as {string}")
	public void enter_the_shipping_address_as(String SAdd) {
	    driver.findElement(By.xpath("(//textarea[@class='slds-textarea'])[2]")).sendKeys(SAdd);
	}

	@When("Set Customer Priority")
	public void set_customer_priority() throws InterruptedException {
		WebElement scrollDown4 = driver.findElement(By.xpath("//label[text()='Number of Locations']"));
		Actions act6 = new Actions(driver);
		
		act6.scrollToElement(scrollDown4).perform(); 
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//button[@type='button'])[40]")).click();
		driver.findElement(By.xpath("//span[text()='Low']")).click();
		
	    
	}

	@When("Set SLA")
	public void set_sla() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//button[@type='button'])[42]")).click();
		driver.findElement(By.xpath("//span[text()='Silver']")).click();
	}

	@When("Set Active")
	public void set_active() throws InterruptedException {
		
		WebElement scrollDown5 = driver.findElement(By.xpath("//a[text()='Billing']"));
		Actions act7 = new Actions(driver);
		Thread.sleep(3000);
		act7.scrollToElement(scrollDown5).perform(); 
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//span[@class='slds-truncate'])[32]")).click();
		driver.findElement(By.xpath("//span[text()='No']")).click();
	   
	}

	@When("Enter a unique number as {string}")
	public void enter_a_unique_number_as(String phNum) {
		WebElement scrollDown6 = driver.findElement(By.xpath("//label[text()='Fax']"));
		Actions act8 = new Actions(driver);
		
		act8.scrollToElement(scrollDown6).perform(); 
		driver.findElement(By.xpath("(//input[@class='slds-input'])[6]")).sendKeys(phNum);
	}

	@When("Set Upsell Opportunity")
	public void set_upsell_opportunity() {
	    WebElement scrollDown9 = driver.findElement(By.xpath("//span[text()='Created By']"));
		Actions acts = new Actions(driver);
		
		acts.scrollToElement(scrollDown9).perform(); 
		driver.findElement(By.xpath("(//span[@class='slds-truncate'])[31]")).click();
		driver.findElement(By.xpath("(//span[text()='No'])[1]")).click();
		
	}

	@When("Click Save")
	public void click_save() {
	    driver.findElement(By.xpath("(//button[@class='slds-button slds-button_brand'])[3]")).click();
	}

	@Then("verify the phone number.")
	public void verify_the_phone_number() {
	    String ph=driver.findElement(By.xpath("//a[text()='(767) 889-6554']")).getText();
	    
	    if (ph.contains("554")) {
			System.out.println("PhNum is verified");
		} else {
			System.out.println("PhNum is not verified");
		}
	    driver.quit();
	    
	}



	

}
