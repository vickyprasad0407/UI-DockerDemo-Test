package utility;

import objectrepo.DemoSitePage;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseClass {
    protected WebDriver driver;
    protected DemoSitePage demoSitePage;

    /**
     * This is to take the value from the pom.xml configuration file
     * @throws MalformedURLException
     */
  @BeforeMethod
    public void launch() throws MalformedURLException {
      String browser=System.getProperty("browser");
      String grid_Enabled_Status=System.getProperty("selenium.grid.enabled");
      Capabilities capabilities;
      if(browser.equalsIgnoreCase("chrome")){
           capabilities = new ChromeOptions();
      }else{
           capabilities = new EdgeOptions();
      }
      if(grid_Enabled_Status.equalsIgnoreCase("true")){
          driver = new RemoteWebDriver(new URL("http://localhost:4444"), capabilities);
      }else {
          driver=new ChromeDriver();
          driver.manage().window().maximize();
      }
     driver.get("https://demoqa.com/");
     demoSitePage = new DemoSitePage(driver);
     WaitUtility.waitForElementClickable(driver , demoSitePage.getElements()).click();
     WaitUtility.waitForElementClickable(driver , demoSitePage.getButtoms()).click();
  }

//    @BeforeMethod
//    public void launch() throws MalformedURLException {
//        //Capabilities capabilities = new ChromeOptions();
//        Capabilities capabilities = new EdgeOptions();
//        driver = new RemoteWebDriver(new URL("http://localhost:4444"), capabilities);
//
////     driver=new ChromeDriver();
////     driver.manage().window().maximize();
//        driver.get("https://demoqa.com/");
//        demoSitePage = new DemoSitePage(driver);
//        WaitUtility.waitForElementClickable(driver , demoSitePage.getElements()).click();
//        WaitUtility.waitForElementClickable(driver , demoSitePage.getButtoms()).click();
//    }

  @AfterMethod
    public void quit(){
     driver.quit();
  }

}
