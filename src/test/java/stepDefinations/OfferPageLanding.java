package stepDefinations;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import utilities.TestSetUp;

public class OfferPageLanding {
	
	TestSetUp testSetUp;
	public OfferPageLanding(TestSetUp testSetUp)
	{
		this.testSetUp = testSetUp;
	}

	@Then("User searched for {string} shortname in offer page to check if product exist with same")
	public void user_searched_for_same_shortname_in_offer_page_to_check_if_product_exist (String productShort) {
	   
//		driver.switchTo().window("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		testSetUp.driver.findElement(By.linkText("Top Deals")).click();
		Set<String> allWindows = testSetUp.driver.getWindowHandles();
		Iterator <String> ite = allWindows.iterator();
		String parentWindow = ite.next();
		String chilString = ite.next();
		
		testSetUp.driver.switchTo().window(chilString);
		
		testSetUp.driver.findElement(By.id("search-field")).sendKeys(productShort);
		testSetUp.product=testSetUp.driver.findElement(By.xpath("//tbody/tr/td[contains(text(), 'Tomato')]")).getText();
		
		Assert.assertEquals(testSetUp.productName, testSetUp.product);
		
	}
}
