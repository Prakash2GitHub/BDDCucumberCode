package TestNGExamples;

import org.testng.annotations.*;

public class AnnotationeExamples {

    @Test(groups = {"smoke"})
    public void testcase1(){
        System.out.println("This is test case 1");
    }

    @Test(groups = {"sanity"})
    public void testcase2(){
        System.out.println("This is test case 2");
    }

    @BeforeMethod
    public void login(){
        System.out.println("This is login");
    }

    @AfterMethod
    public void logout(){
        System.out.println("This is logout");
    }

    @BeforeClass
    public void launchApp(){
        System.out.println("This is launch app");
    }

    @AfterClass
    public void closeApp(){
        System.out.println("This is close app");
    }

    @BeforeTest
    public void connectDB(){
        System.out.println("this is connectDB -- before test");
    }

    @AfterTest
    public void disconnectDB(){
        System.out.println("This is disconnect db -- after test");
    }

    @BeforeSuite
    public void startServer(){
        System.out.println("This is start server -- before suite");
    }

    @AfterSuite
    public void stopServer(){
        System.out.println("This is stop server -- after suite");
    }


}
