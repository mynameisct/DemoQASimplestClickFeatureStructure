package com.demoqa.pages;

import org.openqa.selenium.By;

import static Utilities.JavaScriptUtility.scrollToElementJS;

public class HomePage extends BasePage
{
private By formsCard = By.xpath("//h5[text()='Forms']");

public HomePage goToFormsPage()
{
    scrollToElementJS(formsCard);
    click(formsCard);
    return new FormsPage();
}
}
