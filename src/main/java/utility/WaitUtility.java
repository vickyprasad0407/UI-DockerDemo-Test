package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility {

    public static WebElement waitForElementClickable(WebDriver driver , WebElement element){
        return new WebDriverWait(driver , Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    public static WebElement isElementVisible(WebDriver driver , WebElement element){
        return new WebDriverWait(driver , Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(element));
    }
}
