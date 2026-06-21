package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class MouseAction {
    static Actions action;
    public static void rightClick(WebDriver driver , WebElement element){
        action=new Actions(driver);
        action.contextClick(element).perform();
    }

    public static void doubleClick(WebDriver driver , WebElement element){
        action=new Actions(driver);
        action.doubleClick(element).perform();
    }

    public static void click(WebDriver driver , WebElement element){
        action=new Actions(driver);
        action.click(element).perform();
    }
}
