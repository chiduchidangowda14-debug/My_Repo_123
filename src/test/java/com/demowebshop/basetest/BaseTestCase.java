package com.demowebshop.basetest;

import java.io.FileNotFoundException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.demowebshop.browserfactory.BrowserManager;
import com.demowebshop.pages.WelcomePage;
import com.demowebshop.utilities.BrowserActions;
import com.demowebshop.utilities.ReadProperty;

@Listeners(ChainTestListener.class)
// @Listeners(ChainTestListener.class)

public class BaseTestCase {

    // browser, url, max, login

    private BrowserManager browserManager;
    private BrowserActions browserActions;
    private ReadProperty readProperty;
    protected WelcomePage welcomePage;

    // @Parameters("browsername")
    @BeforeMethod
    public void launchApplication() throws FileNotFoundException {

        browserManager = new BrowserManager();
        readProperty = new ReadProperty();

        WebDriver driver = browserManager.initDriver(
                readProperty.accessproperty("browserName"));

        // WebDriver driver = browserManager.initDriver(browsername);

        browserActions = new BrowserActions(driver);

        browserActions.enterUrl(
                readProperty.accessproperty("testUrl"));

        welcomePage = new WelcomePage(driver);
    }

    public void doLogout() {

    }

    @AfterMethod
    public void closeBrowser() throws InterruptedException {

        Thread.sleep(2000);
        browserActions.terminateBrowser();
    }

    // Logout, closebrowser
}