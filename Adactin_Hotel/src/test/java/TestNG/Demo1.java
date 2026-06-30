package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo1 {

	@BeforeMethod
    public void setup() {
        System.out.println("Browser Open");
    }

    @Test
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test
    public void homePageTest() {
        System.out.println("Home Page Test");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Browser Close");
    }
}

