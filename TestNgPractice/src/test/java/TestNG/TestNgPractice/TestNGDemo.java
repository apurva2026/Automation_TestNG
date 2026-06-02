package TestNG.TestNgPractice;

import org.testng.annotations.Test;

public class TestNGDemo {

    @Test(priority = 1)
    public void login() {

        System.out.println("Login Test");
    }

    @Test(priority = 2)
    public void search() {

        System.out.println("Search Test");
    }

    @Test(priority = 3)
    public void logout() {

        System.out.println("Logout Test");
    }
}