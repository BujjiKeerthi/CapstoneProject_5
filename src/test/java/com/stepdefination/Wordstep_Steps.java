package com.stepdefination;

import org.testng.Assert;



import com.wordpress.base.Wordpress_Base;
import com.wordpress.pages.homePage;
import com.wordpress.pages.photoPage;
import com.wordpress.pages.wordPress_Page;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Wordstep_Steps extends Wordpress_Base{
	
	
	homePage Home;
	photoPage Photo;
	wordPress_Page page;
	
	
	@Before
	public void Setup() {
		setUp();
	}
	
	
	@After
	
	public void  Quit() {
		quit();
		
	}
	@Given("user launches the webpage")
	public void user_launches_the_webpage() {
		Home=new homePage(driver);
		System.out.println("Home Page  Url : "+driver.getCurrentUrl());
		System.out.println("Home page Title: "+driver.getTitle());
	  
	   
	}

	@Then("verify the title")
	public void verify_the_title() {
	    // Write code here that turns the phrase above into concrete actions
		
		String name=driver.getTitle();
		Assert.assertTrue(name.contains("WordPress"));
		
	   
	}
	
	@When("user clicks on the Get WordPress button")
	public void user_clicks_on_the_get_word_press_button() {
		
	   Home.mouseOver();
	   page=new wordPress_Page(driver);
	 
	   
	}

	@Then("verify Get WordPress text")
	public void verify_get_word_press_text() {
	  
		
		String word=page.isWordVisisble();	
		
		Assert.assertEquals(word, "Get WordPress");
	}

	@When("user opens Photo directory")
	public void user_opens_photo_directory() {
	  Home=new homePage(driver);
	  Home.photoDirectoryClick();
	  
	  Photo=new photoPage(driver);
	 
	
	}

	@When("user searches for image {string}")
	public void user_searches_for_image(String s) {
		 Photo.searchImage(s);
	    
	}

	@Then("the image should be displayed")
	public void the_image_should_be_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		Photo.isImageDisplayed();
	    
	}


}
