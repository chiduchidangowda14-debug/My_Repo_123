package com.demowebshop.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.demowebshop.erroemessage.ElementExceptionMessage;
import com.demowebshop.exceptions.ElementExceptions;
import com.demowebshop.helperclass.ValidationHelper;

public class ElementActions extends BaseUtility{
	public ElementActions(WebDriver driver) {
	super(driver);
	}
	public void clickonElemnet(WebElement element) {
		ValidationHelper.webelementValidation("clickonElemnet", element);
		try {
			element.click();
			Reporter.log("Clicker on elemet", true);
			}catch(Exception e){
				throw new ElementExceptions(ElementExceptionMessage.clickOnElementExpMsg+"\t"+element);
			}
		
	}
	public void clearField(WebElement element) {
		ValidationHelper.webelementValidation("clearField", element);
		try {
			element.clear();
		} catch (Exception e) {
			throw new ElementExceptions(ElementExceptionMessage.clearFiledElementExpMsg+"\t"+element);		
		}
		}
		public void enterValues(WebElement element, String input){
			ValidationHelper.webelementValidation("enterValues", element);
			ValidationHelper.stringValidation("enterValues", input);
			Reporter.log("Enter values into textfield+\t"+ input, true);
			try {
				element.sendKeys(null);
			} catch (Exception e) {
				throw new ElementExceptions(ElementExceptionMessage.enterValuesExpMsg+"\t"+element);
			}
		}
		public void submitForm(WebElement element) {
			ValidationHelper.webelementValidation("submitForm", element);
			try {
				element.submit();
				Reporter.log("Submited form", true);
			} catch (Exception e) {
				throw new ElementExceptions(ElementExceptionMessage.SubmitFormExpMsg+"\t"+element);
			}
			}
		public String getHTMLText(WebElement element) {
			ValidationHelper.webelementValidation("getHTMLText", element);
			try {
				Reporter.log("Fetched Element text", true);
				return element.getText();
				} catch (Exception e) {
					throw new ElementExceptions(ElementExceptionMessage.getHTMLTextExpMsg);				
			}
			
		}
		public String getAttributeValue(WebElement element, String attributeName) {
			ValidationHelper.webelementValidation("getAttributeValue", element);
			ValidationHelper.stringValidation("getAttributeValue", attributeName);
			try {
				Reporter.log("Fetched element attribute value", true);
				return element.getAttribute(attributeName);
			} catch (Exception e) {
				throw new ElementExceptions(ElementExceptionMessage.getAttributeValueExpMsg+"\t"+element);
			}
			
		}
	}
