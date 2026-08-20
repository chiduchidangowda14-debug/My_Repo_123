package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;

public class ComputersPage extends BasePage{

	public ComputersPage(WebDriver driver) {
		super(driver);
	}
	public String fetchcomputersPageUrl() {
		return browserAction.getPageUrl();
		
	}
}
