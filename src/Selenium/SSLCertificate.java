package Selenium;

import java.io.File;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLCertificate {

	public static void main(String[] args) {
		// This is when we want to bypass the SSL certificate
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		
		//This is if we want to add the extension in our chrome
		ChromeOptions options1 = new ChromeOptions();

		// Add the WebDriver proxy capability.
		Proxy proxy = new Proxy();
		proxy.setHttpProxy("myhttpproxy:3337");
		options1.setCapability("proxy", proxy);

		// Add a ChromeDriver-specific capability.
		options1.addExtensions(new File("/path/to/extension.crx"));
		//ChromeDriver driver = new ChromeDriver(options);

	}

}
