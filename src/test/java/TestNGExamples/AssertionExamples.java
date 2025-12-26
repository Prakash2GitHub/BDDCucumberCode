package TestNGExamples;

import org.junit.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionExamples {

    @Test
    public void test5(){

        SoftAssert softAssert =  new SoftAssert();
        String actual = "admin1";
        String expected = "admin1";
        softAssert.assertEquals(actual, expected);
        //Assert.assertEquals(actual, expected);// hard assert

        String actual1 = "admin11";
        String expected1 = "admin11";
        softAssert.assertEquals(actual1, expected1);
        softAssert.assertAll();
        //Assert.assertEquals(actual1, expected1);


    }
}
