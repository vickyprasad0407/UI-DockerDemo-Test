package objectrepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoSitePage {

    public DemoSitePage(WebDriver driver){
        PageFactory.initElements(driver , this);
    }

    @FindBy(xpath = "//a[@href='/elements']")
    private WebElement elements;

    @FindBy(xpath = "//a[@href='/buttons']")
    private WebElement buttoms;

    @FindBy(xpath = "//button[text()='Click Me']")
    private WebElement clickMe;

    @FindBy(xpath = "//button[@id='doubleClickBtn']")
    private WebElement doubleClickMe;

    @FindBy(xpath = "//button[@id='rightClickBtn']")
    private WebElement rightClickMe;

    @FindBy(xpath = "//p[@id='doubleClickMessage']")
    private WebElement doubleClickMessaage;

    @FindBy(xpath = "//p[@id='rightClickMessage']")
    private WebElement rightClickMessaage;

    @FindBy(xpath = "//p[@id='dynamicClickMessage']")
    private WebElement clickMessaage;

    public WebElement getElements() {
        return elements;
    }

    public WebElement getButtoms() {
        return buttoms;
    }

    public WebElement getClickMe() {
        return clickMe;
    }

    public WebElement getDoubleClickMe() {
        return doubleClickMe;
    }

    public WebElement getRightClickMe() {
        return rightClickMe;
    }

    public WebElement getDoubleClickMessaage() {
        return doubleClickMessaage;
    }

    public WebElement getRightClickMessaage() {
        return rightClickMessaage;
    }

    public WebElement getClickMessaage() {
        return clickMessaage;
    }
}
