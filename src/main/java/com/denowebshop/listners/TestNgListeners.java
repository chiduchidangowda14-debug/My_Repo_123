package com.denowebshop.listners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import com.aventstack.chaintest.plugins.ChainTestListener;
import com.demowebshop.utilities.CaptureScreenshot;

public class TestNgListeners implements ITestListener {

	public void onStart(ITestContext context) {
		Reporter.log("Suite named\t" + context.getName() + "\tStrated execution", true);
		ChainTestListener.log("Suite named\t" + context.getName() + "\tStrated execution");
	}

	public void onFinish(ITestContext context) {
		Reporter.log("Suite named\t" + context.getName() + "\tFinished execution", true);
		ChainTestListener.log("Suite named\t" + context.getName() + "\tFinished execution");
	}

	public void onTestStart(ITestResult result) {
		Reporter.log("Testcase named\t" + result.getName() + "\tStrated execution", true);
		ChainTestListener.log("Testcase named\t" + result.getName() + "\tStrated execution");
	}

	public void onTestSuccess(ITestResult result) {
		Reporter.log("Testcase named\t" + result.getName() + "\texecution is Success", true);
		ChainTestListener.log("Testcase named\t" + result.getName() + "\texecution is Success");
	}

	public void onTestFailure(ITestResult result) {
		Reporter.log("Testcase named\t" + result.getName() + "\texecution is Failed", true);
		ChainTestListener.log("Testcase named\t" + result.getName() + "\texecution is Failed");
		ChainTestListener.embed(CaptureScreenshot.getScreenshotBytes(), "image/png");
	}

	public void onTestSkipped(ITestResult result) {
		Reporter.log("Testcase named\t" + result.getName() + "\texecution is Skipped", true);
		ChainTestListener.log("Testcase named\t" + result.getName() + "\texecution is Skipped");
	}
}