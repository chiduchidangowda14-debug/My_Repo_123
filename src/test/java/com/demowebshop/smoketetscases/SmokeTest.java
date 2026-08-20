package com.demowebshop.smoketetscases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.demowebshop.basetest.BaseTestCase;
import com.demowebshop.pages.ComputersPage;
import com.demowebshop.pages.JewlryPage;
import com.demowebshop.pages.LoginPage;
import com.demowebshop.pages.RegisterPage;
import com.demowebshop.pages.WishlistPage;

public class SmokeTest extends BaseTestCase {
	@Test
	public void smokeTest01() {
		Reporter.log("Executing smokeTest01", true);
		RegisterPage registerPage = (RegisterPage) welcomePage.clickOnLink("register");
		String expectedRegisterPageUrl= "https://demowebshop.tricentis.com/register";
		String registerPageUrl = registerPage.fetchRegisterPageUrl();
		Reporter.log("Comparing\t"+ registerPageUrl+ "\t"+ expectedRegisterPageUrl, true);
		Assert.assertEquals(registerPageUrl, expectedRegisterPageUrl);
		Reporter.log("validation finshed",true);
	}
	@Test
	public void smokeTest02() {
		Reporter.log("Executing smokeTest02", true);
		LoginPage loginPage = (LoginPage) welcomePage.clickOnLink("login");
		String expectedLoginPageheading= "Welcome, Please Sign In!";
		String loginPageUrl = loginPage.fetchHeading();
		Reporter.log("Comparing\t"+ loginPageUrl + "\t"+ expectedLoginPageheading, true);
		Assert.assertEquals( loginPageUrl, expectedLoginPageheading);
		Reporter.log("validation finshed",true);
}

	@Test
	public void smokeTest03() {
		Reporter.log("Executing smokeTest03", true);
		WishlistPage wishlistPage = (WishlistPage) welcomePage.clickOnLink("wishlist");
		String expectedwishlistPageurl = "https://demowebshop.tricentis.com/wishlist";
		String wishlistPageUrl = wishlistPage.fetchWishlistPageUrl();
		Reporter.log("The page url is\t" + wishlistPageUrl, true);
		Reporter.log("Comparing\t" + wishlistPageUrl + "\t" + expectedwishlistPageurl);
		Assert.assertEquals(wishlistPageUrl, expectedwishlistPageurl);
		Reporter.log("Validation finished", true);

	}

	@Test
	public void smokeTest04() {
		Reporter.log("Executing smokeTest04", true);
		ComputersPage computersPage = (ComputersPage) welcomePage.clickOnLink("computers");
		String expectedComputersPageurl = "https://demowebshop.tricentis.com/computers";
		String computersPageUrl = computersPage.fetchcomputersPageUrl();
		Reporter.log("Comparing\t" + computersPageUrl + "\t" + expectedComputersPageurl);
		Assert.assertEquals(computersPageUrl, expectedComputersPageurl);
		Reporter.log("Validation finished", true);

	}

	@Test
	public void smokeTest05() {
		Reporter.log("Executing smokeTest05", true);
		JewlryPage jewlryPage = (JewlryPage) welcomePage.clickOnLink("jewelry");
		String expectedJewlryPageurl = "https://demowebshop.tricentis.com/jewelry";
		String jewlryPageUrl = jewlryPage.fetchJewlrypageUrl();
		Reporter.log("Comparing\t" + jewlryPageUrl + "\t" + expectedJewlryPageurl);
		Assert.assertEquals(jewlryPageUrl, expectedJewlryPageurl);
		Reporter.log("Validation finished", true);

	}
}
