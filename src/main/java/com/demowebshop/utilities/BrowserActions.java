package com.demowebshop.utilities;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.demowebshop.erroemessage.BrowserExceptionMessage;
import com.demowebshop.erroemessage.ElementExceptionMessage;
import com.demowebshop.exceptions.FrameworkExceptions;
import com.demowebshop.helperclass.ValidationHelper;

public class BrowserActions extends BaseUtility {

    public BrowserActions(WebDriver driver) {
        super(driver);
    }

    public void enterUrl(String url) {
        ValidationHelper.stringValidation("enterUrl()", url);
        try {
            driver.get(url);
            Reporter.log("The url is enterd\t"+url,true);
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.enterUrlExpMsg);
        }
    }

    public void closeTab() {
        try {
            driver.close();
            Reporter.log("The tab is closed", true);
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.closeTabExpMsg);
        }
    }

    public void terminateBrowser() {
        try {
            driver.quit();
            Reporter.log("The browser is terminated",true);
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.terminateBrowserExpMsg);
        }
    }

    public void maximizeBrowser() {
        try {
            driver.manage().window().maximize();
            Reporter.log("The window is maximizesd",true);
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.maximizeBrowserExpMsg);
        }
    }

    public void minimizeBrowser() {
        try {
            driver.manage().window().minimize();
            Reporter.log("The window is  minimized", true);
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.minimizeBrowserExpMsg);
        }
    }

    public void fullScreenBrowser() {
        try {
            driver.manage().window().fullscreen();
            Reporter.log("The Browser is in FullScreen Mode", true);
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.fullScreenBrowserExpMsg);
        }
    }


    public String getPageUrl() {
        try {
        	Reporter.log("Fetched page url", true);
            return driver.getCurrentUrl();
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.getPageUrlExpMsg);
        }
    }

    public String getPageTitle() {
        try {
        	Reporter.log("Fetched page title", true);
            return driver.getTitle();
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.getPageTitleExpMsg);
        }
    }

    public String getPageSource() {
        try {
        	Reporter.log("Fetched page source");
            return driver.getPageSource();
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.getPageSourceExpMsg);
        }
    }

    public Alert switchToAlert() {
        try {
        	Reporter.log("Switched to alert popup",true);
            return driver.switchTo().alert();
        } catch (Exception e) {
            throw new FrameworkExceptions(BrowserExceptionMessage.SwitchToAlertExpMsg);
        }
    }

    public WebDriver switchToTab(String tabAddress) {
		ValidationHelper.stringValidation("switchToTab()", tabAddress);
		try {
			Reporter.log("Switched to tab", true);
			return driver.switchTo().window(tabAddress);
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.SwitchToTabExpMsg);
		}
	}

	public void switchToFrame(Object input) {
		//driver.switchTo().frame(input);
	}

	public WebElement locateElement(By locator) {
		ValidationHelper.locatorValidation("locateElement()", locator);
		try {
			Reporter.log("Located element\t" + locator, true);
			return driver.findElement(locator);
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.locateElementExpMsg);
		}
	}

	public List<WebElement> locateMultipleElements(By locator) {
		ValidationHelper.locatorValidation("locateMultipleElements()", locator);

		try {
			Reporter.log("Located multiple elements\t" + locator, true);
			return driver.findElements(locator);
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.locateMultipleElementsExpMsg);
		}
	}

	public String getParentTabAddress() {
		try {
			Reporter.log("Fetched parent tab address", true);
			return driver.getWindowHandle();
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.getParentTabAddressExpMsg);
		}
	}

	public Set<String> getAllTabAddresses() {
		try {
			Reporter.log("Fetched all tab address", true);
			return driver.getWindowHandles();
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.getAllTabAddresSesExpMsg);
		}
	}

	// navigation methods
	public void navigateToPage(String url) {
		ValidationHelper.stringValidation("navigateToPage()", url);
		try {
			driver.navigate().to(url);
			Reporter.log("Navigated To Page", true);
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.navigateToPageExpMsg);
		}
	}

	public void navigateToPreviousPage() {
		try {
			driver.navigate().back();
			Reporter.log("Navigated To Previous Page", true);
		} catch (Exception e) {
			throw new FrameworkExceptions(
					BrowserExceptionMessage.navigateToPreviousPageExpMsg);
		}
	}

	public void navigateToNextPage() {
		try {
			driver.navigate().forward();
			Reporter.log("Navigated To Next Page", true);
		} catch (Exception e) {
			throw new FrameworkExceptions(
					BrowserExceptionMessage.navigateToNextPageExpMsg);
		}
	}

	public void refreshPage() {
		try {
			driver.navigate().refresh();
			Reporter.log("Page got refreshed", true);
		} catch (Exception e) {
			throw new FrameworkExceptions(BrowserExceptionMessage.refreshPageExpMsg);
		}
	}
}