package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;

import com.demowebshop.utilities.BrowserActions;
import com.demowebshop.utilities.ElementActions;
import com.demowebshop.utilities.WaitClass;

public class BasePage {
	protected WebDriver driver;
	protected WaitClass wait;
	protected ElementActions elementActions;
	protected BrowserActions browserAction;
	protected RegisterPage regeisterPage;
	protected CartPage cartPage;
	public BasePage(WebDriver driver) {
		this.driver=driver;
		wait= new WaitClass(driver);
	    browserAction = new BrowserActions(driver);
		elementActions= new ElementActions(driver);
			}

}
