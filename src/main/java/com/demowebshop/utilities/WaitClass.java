package com.demowebshop.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.demowebshop.erroemessage.WaitClassExceptionMessage;
import com.demowebshop.exceptions.FrameworkExceptions;
import com.demowebshop.helperclass.ValidationHelper;

public class WaitClass extends BaseUtility {
	WebDriverWait webDriverWait;
	FluentWait<WebDriver> fluentWait;
	
	public WaitClass(WebDriver driver) {
		super(driver);
		
		webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		fluentWait = new FluentWait<WebDriver>(driver).pollingEvery(Duration.ofSeconds(1)).withTimeout(Duration.ofSeconds(10)).ignoring(Exception.class);
		
 		
	}
	public void checkTitle(String expectedTitle) {
		ValidationHelper.stringValidation("checkTitle", expectedTitle);
		try {
			fluentWait.until(ExpectedConditions.urlContains(expectedTitle));
		} catch (Exception e) {
			throw new FrameworkExceptions(WaitClassExceptionMessage.checkTitlemsg+"\t"+expectedTitle);
		}
	}
	public void checkPageUrl(String expectedUrl) {
		ValidationHelper.stringValidation("checkPageUrl", expectedUrl);
		try {
			fluentWait.until(ExpectedConditions.urlContains(expectedUrl));
		} catch (Exception e) {
			throw new FrameworkExceptions(WaitClassExceptionMessage.checkPageUrlmsg+"\t"+expectedUrl);
		}
	}
	public WebElement checkElementAndLocate(By locator) {
		ValidationHelper.locatorValidation("checkElementAndLocate", locator);
		try {
			return fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		} catch (Exception e) {
			throw new FrameworkExceptions(WaitClassExceptionMessage.checkElementAndLocatemsg+"\t"+locator);
		}
	}
	public WebElement checkElementClickable(By locator) {
		ValidationHelper.locatorValidation("checkElementClickable", locator);
		try {
			return fluentWait.until(ExpectedConditions.elementToBeClickable(locator));
		} catch (Exception e) {
			throw new FrameworkExceptions(WaitClassExceptionMessage.checkElementClickablemsg+"\t"+locator);
		}
	}
	public void globalImplicitWait() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

}
