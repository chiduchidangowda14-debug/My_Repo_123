package com.demowebshop.helperclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.demowebshop.exceptions.FrameworkExceptions;

public class ValidationHelper {

    public static void stringValidation(String methodName, String input) {
        if (methodName == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(stringValidation)-MethodName cannot be null");
        }
        if (input == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(stringValidation)-String input cannot be null");
        }
    }

    public static void integerValidation(String methodName, int input) {
        if (methodName == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(integerValidation)-MethodName cannot be null");
        }
        if (input <= 0) {
            throw new FrameworkExceptions("[ValidationHelper]-(integerValidation)-int input cannot be null");
        }
    }

    public static void webelementValidation(String methodName, WebElement input) {
        if (methodName == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(webelementValidation)-MethodName cannot be null");
        }
        if (input == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(webelementValidation)-WebElement input cannot be null");
        }
    }

    public static void locatorValidation(String methodName, By locator) {
        if (methodName == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(locatorValidation)-MethodName cannot be null");
        }
        if (locator == null) {
            throw new FrameworkExceptions("[ValidationHelper]-(locatorValidation)-locator input cannot be null");
        }
    }
}