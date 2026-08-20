package com.demowebshop.browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

import com.demowebshop.exceptions.FrameworkExceptions;
import com.demowebshop.helperclass.ValidationHelper;

public class BrowserManager {
	static ThreadLocal<WebDriver> localDriver =new ThreadLocal<WebDriver>(); 
	
	public WebDriver initDriver(String browserName) {
		ValidationHelper.stringValidation("initDriver", browserName);
		browserName=browserName.toLowerCase();
		
		switch(browserName) {
		case 
		"chrome": localDriver.set(new ChromeDriver());
		break;
		case 
		"firefox": localDriver.set(new FirefoxDriver());
		break;
		case 
		"edge" : localDriver.set(new EdgeDriver());
		break;
		default:
			Reporter.log("Passed invalid BrowserName- Supports Only chrome/firefox/edge", true);
			Reporter.log("Enterned BrowserName is\t"+ browserName,true);
			
			throw new FrameworkExceptions("Passed invalid BrowserName- Supports Only chrome/firefox/edge");
		
		}
		Reporter.log("The launched browser is\t"+ browserName, true);
		return getdDriver();
	}
	public static WebDriver getdDriver() {
		
		return localDriver.get();
	}

}
