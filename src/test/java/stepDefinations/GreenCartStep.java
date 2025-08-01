package stepDefinations;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.TestSetUp;

public class GreenCartStep {

	TestSetUp testSetUp;
public GreenCartStep(TestSetUp testSetUp)
{
	this.testSetUp=testSetUp;
}

	@Given("User is on GreenCart landing page")
	public void user_is_on_green_cart_landing_page() {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\admin\\Desktop\\Selenium Project\\CucumberAutomation\\src\\test\\resources\\executable\\chromedriver.exe");
		testSetUp.driver = new ChromeDriver();
		testSetUp.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		testSetUp.driver.manage().window().maximize();
		testSetUp.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
	}
	@When("User searched with Shortname {string} and extrcted actual name of product")
	public void user_searched_with_shortname_and_extrcted_actual_name_of_product(String productShort) {
	  WebElement searchBox = testSetUp.driver.findElement(By.xpath("//input[@type='search']"));
	  searchBox.click();
	  searchBox.sendKeys(productShort);
	  
	  WebElement tomato = testSetUp.driver.findElement(By.xpath("//h4[contains(text(),'Tomato')]"));
	  testSetUp.productName = tomato.getText().split("-")[0].trim();
	  System.out.println("Product name is extracted from Home page "+ testSetUp.productName);
		
	}
	
}
