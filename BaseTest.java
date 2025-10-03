package com.demoqa.test.scripts;

import Utilities.baseUtilities;
import com.demoqa.pages.BasePage;
import com.demoqa.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest
{
private WebDriver driver;

protected BasePage basePage;

protected HomePage homePage;

private String aut = "https://demoqa.com/";

@BeforeClass
public void setUp()
{
    driver = new ChromeDriver();
    driver.manage().window().maximize();
}

@BeforeMethod
public void loadApplication()
{
    driver.get(aut);
    //Since Every Method Need a browser Control
    basePage = new BasePage();
    basePage.setDriver(driver);

    // Create an object and call setUtilities
    baseUtilities utils = new baseUtilities();
    utils.setUtilities();

    //Since Every Test must go-throught Home Page
    homePage = new HomePage();
}

@AfterClass
public void tearDown()
{
    driver.quit();
}
}


