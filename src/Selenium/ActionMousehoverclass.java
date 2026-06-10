package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionMousehoverclass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Actions a = new Actions(driver);
		// This action is performed when i mouse hover on anything on the website
		WebElement move = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		
		// This action is perform where i press the shift button from keyboard write something and then by clicking double click select that item.
		
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();
        // This action perform the right click 
		a.moveToElement(move).contextClick().build().perform();
	}

}
