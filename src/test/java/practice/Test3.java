package practice;

import org.testng.annotations.Test;
import utility.Assertion;
import utility.BaseClass;
import utility.MouseAction;

public class Test3 extends BaseClass {

    @Test
    public void rightClickTest(){
        MouseAction.rightClick(driver , demoSitePage.getRightClickMe());
        String actualResult=demoSitePage.getRightClickMessaage().getText();
        String expectedResult="You have done a right click";
        Assertion.verifyActualAndExpectedResult(actualResult , expectedResult);
    }
}
