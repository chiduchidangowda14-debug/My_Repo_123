package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage{
	
	final private By heading=By.xpath("//div[@class='page-title']/h1");
	
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	public String fetchHeading() {
		
		WebElement headingElement = wait.checkElementAndLocate(heading);
		return elementActions.getHTMLText(headingElement);
	}

}
