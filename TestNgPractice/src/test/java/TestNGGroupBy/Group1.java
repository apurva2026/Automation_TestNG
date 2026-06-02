package TestNGGroupBy;


import org.testng.annotations.Test;

public class Group1 {

    // Smoke Group
    @Test(groups = {"smoke"})
    public void login() {

        System.out.println("Login Test");
    }

    // Smoke Group
    @Test(groups = {"smoke"})
    public void search() {

        System.out.println("Search Test");
    }

    // Regression Group
    @Test(groups = {"regression"})
    public void payment() {

        System.out.println("Payment Test");
    }

    // Regression Group
    @Test(groups = {"regression"})
    public void logout() {

        System.out.println("Logout Test");
    }
}
