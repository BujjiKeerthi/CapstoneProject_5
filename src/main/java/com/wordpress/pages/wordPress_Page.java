package com.wordpress.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class wordPress_Page {
	
		
		WebDriver driver;
		 public wordPress_Page(WebDriver driver) {
			 this.driver=driver;
			 
		 }
		 
		 By head=By.xpath("//h1[text()='Get WordPress']");
		
		public String isWordVisisble() {
			return driver.findElement(head).getText();
			
		}
	}


