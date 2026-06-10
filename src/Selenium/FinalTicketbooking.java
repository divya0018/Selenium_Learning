package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class FinalTicketbooking {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value = 'IXB']")).click();
		driver.findElement(By.xpath("//a[@value = 'MAA']")).click();
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
		driver.findElement(By.cssSelector("a[class = 'ui-state-default ui-state-active']")).click();
		
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")) {
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
       driver.findElement(By.id("divpaxinfo")).click();
       Thread.sleep(2000);
       for(int i=1;i<=5;i++) {
    	   driver.findElement(By.id("hrefIncAdt")).click();
    	   }
       driver.findElement(By.id("btnclosepaxoption")).click();
       Thread.sleep(1000);
       WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
       Select dropdown = new Select(staticDropdown); 
       dropdown.selectByIndex(1);
       Thread.sleep(1000);
       driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
	}
	}

