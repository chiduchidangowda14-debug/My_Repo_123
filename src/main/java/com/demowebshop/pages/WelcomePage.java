package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.demowebshop.exceptions.FrameworkExceptions;

public class WelcomePage extends BasePage{
	
	public By locateLink(String linkName) {
		return By.xpath("//a[@href='/" + linkName +"']");
	}
	
	public WelcomePage(WebDriver driver) {
		super(driver);
		
	}
	public Object clickOnLink(String linkName) {
		WebElement link = wait.checkElementAndLocate(locateLink(linkName));
		elementActions.clickonElemnet(link);
		switch (linkName) {
		case "register":
			return new RegisterPage(driver);
		case "login":
			return new LoginPage(driver);
		case "cart":
			return new CartPage(driver);
		case "wishlist":
			return new WishlistPage(driver);
		case"computers":
			return new ComputersPage(driver);
		case "jewelry":
			return new JewlryPage(driver);
		
			
		default:
		  throw new FrameworkExceptions("[welcomePage]-(clickOnLin) The specified link is not available in Welcomepage");
		}
		
	}

}
