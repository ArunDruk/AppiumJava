package testNGTests;

import org.testng.annotations.*;

public class TestAnnotation {

    @BeforeTest
   public void setup()
    {
        System.out.println("This is from SetUp method");
    }

    @Test(priority = 2)
    public void logout()
    {
        System.out.println("This is from logout method");
    }

    @Test(priority = 2)
   public void login()
    {
        System.out.println("This is from login method");
    }

    @AfterTest
    public void teardown()
    {
        System.out.println("This is teardown method");
    }
}
