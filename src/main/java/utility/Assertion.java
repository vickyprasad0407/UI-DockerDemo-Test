package utility;

import org.openqa.selenium.logging.Logs;
import org.testng.Assert;

public class Assertion {

    public static void verifyActualAndExpectedResult(String actual , String expected){
        Assert.assertEquals(actual , expected);
        System.out.println("Actual and Expected Result Verified Successfully");
    }
}
