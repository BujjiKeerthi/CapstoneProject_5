package com.wordpress.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;


public class photoPage {

	
	
		WebDriver driver;
		
		By Search=By.xpath("//input[@placeholder='Search photos']");
		By image=By.xpath("//li[contains(@class,'hentry')]");
		
		public photoPage(WebDriver driver) {
			this.driver=driver;
		}
	
		
		
		public void searchImage(String s) {
			driver.findElement(Search).sendKeys(s);
			driver.findElement(Search).sendKeys(Keys.ENTER);
			
			
		}
		public void isImageDisplayed() {
			int s=driver.findElements(image).size();
			if(s>0) {
				System.out.println("True");
				}
			else {
				System.out.println("Error");
				}
			}
		}
	
