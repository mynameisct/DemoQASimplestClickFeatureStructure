package Utilities;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.WebDriver;

public class baseUtilities
{
    protected static WebDriver driver;

    public void setUtilities()
    {
     driver = BasePage.driver;
    }
}
