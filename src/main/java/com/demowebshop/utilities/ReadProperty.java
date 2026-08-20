package com.demowebshop.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.testng.Reporter;

import com.demowebshop.exceptions.FrameworkExceptions;
import com.demowebshop.frameworkconsts.I_PathConstants;

public class ReadProperty {
	private FileInputStream fis;
	private Properties prop;

	public ReadProperty() throws FileNotFoundException {
		try {
			fis = new FileInputStream(I_PathConstants.propertyPath);
			Reporter.log("The property file has been initalized with path", true);
		} catch (Exception e) {
			throw new FrameworkExceptions("[ReadProperty]-(ReadProperty)-the file is existing in specified path");
		}
		try {
			prop = new Properties();
			prop.load(fis);
			Reporter.log("Properties object is created and initalized with file", true);
		} catch (Exception e) {
			throw new FrameworkExceptions("[ReadProperty]-(ReadProperty)-the properties object is not initalized");

		}

	}

	public String accessproperty(String key) {
		try {
			Reporter.log("Returning the value based on key\t" + key, true);
			return prop.getProperty(key);
		} catch (Exception e) {
			throw new FrameworkExceptions(
					"[ReadProperty]-(ReadProperty)-failed to return the value from property file");

		}
	}

}
