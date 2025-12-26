package TestNGExamples;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependancyExamples {

    @Test
    public void login(){
        System.out.println("This is login test");
        Assert.assertEquals(true, false);
    }

    @Test(dependsOnMethods = {"createLead"})
    public void logout(){
        System.out.println("This is logout test");
    }

    @Test(dependsOnMethods = {"login"})
    public void createLead(){
        System.out.println("This is create lead test");
    }
}
