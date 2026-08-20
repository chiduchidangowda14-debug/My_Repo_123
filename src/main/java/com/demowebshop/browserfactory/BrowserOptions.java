package com.demowebshop.browserfactory;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;

import com.aventstack.chaintest.plugins.ChainTestListener;

public class BrowserOptions {

    public static ChromeOptions getChromeOptions(Boolean headless, Boolean incognito) {
        ChromeOptions cOpts = new ChromeOptions();

        if (headless) {
            Reporter.log("Chrome browser is running in headless mode", true);
            ChainTestListener.log("Chrome browser is running in headless mode");

            cOpts.addArguments("--headless");
        } else {
            Reporter.log("Chrome browser is running in headed mode", true);
            ChainTestListener.log("Chrome browser is running in headed mode");
        }

        if (incognito) {
            Reporter.log("Chrome browser is running in incognito mode", true);
            ChainTestListener.log("Chrome browser is running in incognito mode");

            cOpts.addArguments("--incognito");
        } else {
            Reporter.log("Chrome browser is not running in private mode", true);
            ChainTestListener.log("Chrome browser is not running in private mode");
        }

        return cOpts;
    }

    public static FirefoxOptions getFirefoxOptions(Boolean headless, Boolean incognito) {
        FirefoxOptions fOpts = new FirefoxOptions();

        if (headless) {
            Reporter.log("Firefox browser is running in headless mode", true);
            ChainTestListener.log("Firefox browser is running in headless mode");

            fOpts.addArguments("--headless");
        } else {
            Reporter.log("Firefox browser is running in headed mode", true);
            ChainTestListener.log("Firefox browser is running in headed mode");
        }

        if (incognito) {
            Reporter.log("Firefox browser is running in private mode", true);
            ChainTestListener.log("Firefox browser is running in private mode");

            fOpts.addArguments("--private");
        } else {
            Reporter.log("Firefox browser is not running in private mode", true);
            ChainTestListener.log("Firefox browser is not running in private mode");
        }

        return fOpts;
    }

    public static EdgeOptions getEdgeOptions(Boolean headless, Boolean incognito) {
        EdgeOptions eOpts = new EdgeOptions();

        if (headless) {
            Reporter.log("Edge browser is running in headless mode", true);
            ChainTestListener.log("Edge browser is running in headless mode");

            eOpts.addArguments("--headless");
        } else {
            Reporter.log("Edge browser is running in headed mode", true);
            ChainTestListener.log("Edge browser is running in headed mode");
        }

        if (incognito) {
            Reporter.log("Edge browser is running in private mode", true);
            ChainTestListener.log("Edge browser is running in private mode");

            eOpts.addArguments("--inprivate");
        } else {
            Reporter.log("Edge browser is not running in private mode", true);
            ChainTestListener.log("Edge browser is not running in private mode");
        }

        return eOpts;
    }
}