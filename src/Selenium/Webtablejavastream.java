package Selenium;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Webtablejavastream {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		// click on the column get all the items
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		// Grab all the webelements from the column into list
		List<WebElement> elements =driver.findElements(By.xpath("//tr/td[1]"));
		
		//now capture all the text of webselement into new (original) list
		List<String> originalLists=elements.stream().map(s->s.getText()).collect(Collectors.toList());
		
		//sort the original list of step3
		
		List<String> sortedLists=originalLists.stream().sorted().collect(Collectors.toList());
		
		// Compare original list vs. sorted list
		Assert.assertTrue(originalLists.equals(sortedLists));
		
		//scan the name column with getText -> Beans -> Print the price of beans
		//pagination
		List<String> price;
		do
		{
			List<WebElement> rows =driver.findElements(By.xpath("//tr/td[1]"));
		 price=rows.stream().filter(s->s.getText().contains("Rice")).map(s-> getPriceVeggie(s)).collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		
		if(price.size()<1) {
			driver.findElement(By.cssSelector("[aria-label='Next']")).click();
		}
		}while(price.size()<1);

	}
	
	private static String getPriceVeggie(WebElement s) {
		String pricevalue =s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return pricevalue;
	}

	

}
