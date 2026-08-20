package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;

public class JewlryPage extends BasePage{
	public JewlryPage(WebDriver driver) {
		super(driver);
		
	}
	public String fetchJewlrypageUrl() {
		return browserAction.getPageUrl();
	}

}
