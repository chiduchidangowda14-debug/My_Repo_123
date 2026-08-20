package com.demowebshop.utilities;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class BaseUtility {
	protected static WebDriver driver;
	 
	public BaseUtility(WebDriver driver) {
	this.driver=driver;
	Reporter.log("Browser address is initialized in BaseUtility class", true);

}
}
