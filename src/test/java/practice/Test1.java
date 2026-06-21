package practice;

import org.testng.annotations.Test;
import utility.Assertion;
import utility.BaseClass;
import utility.MouseAction;
import utility.WaitUtility;

public class Test1 extends BaseClass {

    @Test
    public void clickTest() throws InterruptedException {
        WaitUtility.isElementVisible(driver , demoSitePage.getClickMe()).click();
        String actualResult=WaitUtility.isElementVisible(driver , demoSitePage.getClickMessaage()).getText();
        String expectedResult="You have done a dynamic click";
        Assertion.verifyActualAndExpectedResult(actualResult , expectedResult);
    }
}
