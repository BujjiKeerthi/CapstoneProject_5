package com.wordpress.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wordpress_Base {
	protected WebDriver driver;
	
	
	public void setUp() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Keerthi\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://wordpress.org/");
		
	}
	
	
	public void  quit() {
		driver.quit();
	}
}
