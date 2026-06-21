package practice;

import org.testng.annotations.Test;
import utility.Assertion;
import utility.BaseClass;
import utility.MouseAction;

public class Test2 extends BaseClass {

    @Test
    public void doubleClickTest(){
        MouseAction.doubleClick(driver , demoSitePage.getDoubleClickMe());
        String actualResult=demoSitePage.getDoubleClickMessaage().getText();
        String expectedResult="You have done a double click";
        Assertion.verifyActualAndExpectedResult(actualResult , expectedResult);
    }
}
