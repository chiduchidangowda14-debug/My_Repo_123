package com.demowebshop.utilities;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.demowebshop.exceptions.ElementExceptions;

public class DropDownUtility extends BaseUtility {

    private Select dropDown;

    public DropDownUtility(WebDriver driver, WebElement dropdown) {
        super(driver);
        dropDown = new Select(dropdown);
    }

    // select, deselect, fetch options & multiple

    public void selectOption(Object input) {
        if (input instanceof Integer) {
            try {
                dropDown.selectByIndex((int) input);
            } catch (Exception e) {
                throw new ElementExceptions(
                        "[DropDownUtility]-(selectOption) The dropdown option is not selected by index");
            }
        }

        if (input instanceof String) {
            try {
                dropDown.selectByValue((String) input);
            } catch (ElementExceptions e) {
                dropDown.selectByVisibleText((String) input);
            } catch (Exception e) {
                dropDown.selectByContainsVisibleText((String) input);
            } catch (Throwable e) {
                throw new ElementExceptions(
                        "[DropDownUtility]-(selectOption) The dropdown option is not selected by String");
            }
        }
    }

    public void deselectOption(Object input) {
        if (dropDown.isMultiple()) {
            if (input instanceof Integer) {
                try {
                    dropDown.deselectByIndex((int) input);
                } catch (Exception e) {
                    throw new ElementExceptions(
                            "[DropDownUtility]-(deselectOption) The dropdown option is not deselected by index");
                }
            }

            if (input instanceof String) {
                try {
                    dropDown.deselectByValue((String) input);
                } catch (ElementExceptions e) {
                    dropDown.deselectByVisibleText((String) input);
                } catch (Exception e) {
                    dropDown.deSelectByContainsVisibleText((String) input);
                } catch (Throwable e) {
                    throw new ElementExceptions(
                            "[DropDownUtility]-(deselectOption) The dropdown option is not deselected by String");
                }
            }
        } else {
            throw new ElementExceptions("[DropDownUtility]-(deselectOption) The dropdown is not multi select");
        }
    }

    //Fetch Options
    public List<WebElement> fetchAllOptions() {
        try {
            List<WebElement> options = dropDown.getOptions();
            return options;
        } catch (Exception e) {
            throw new ElementExceptions("[DropDownUtility]-(fetchAllOptions) The dropdown options are not fetched");
        }
    }

    public List<WebElement> fetchAllSelectedOptions() {
        try {
            List<WebElement> options = dropDown.getAllSelectedOptions();
            return options;
        } catch (Exception e) {
            throw new ElementExceptions("[DropDownUtility]-(fetchAllSelectedOptions) The dropdown all selected options are not fetched");
        }
    }

    public String fetchFirstSelectedOption() {
        try {
            WebElement option = dropDown.getFirstSelectedOption();
            return option.getText();
        } catch (Exception e) {
            throw new ElementExceptions("[DropDownUtility]-(fetchFirstSelectedOption) The dropdown first selected option is not fetched");
        }
    }
}
