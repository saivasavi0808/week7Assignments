package hooksImplementation;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import steps.BaseClass;

public class HooksImplementation extends BaseClass{
	@Before
	public void preConditions() {
	//launch browser
	opt= new ChromeOptions();
	opt.addArguments("guest");
	driver = new ChromeDriver(opt);
	//load url
	driver.get("http://leaftaps.com/opentaps/control/main");
	//maximize window
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	}
	@After
	public void postConditions() {
		//close browser
		driver.quit();
	}

}
