package beginner;

import org.testng.annotations.Test;
import org.testng.Assert;

import pages.HomePage;
import pages.LoginPage;

/**
 * ValidLoginTest (Beginner Friendly)
 * This test checks valid login functionality.
 * Browser setup is handled by BaseTest.
 */
public class ValidLoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        // Create HomePage object
        HomePage homePage = new HomePage(driver);

        // Go to My Account page || On the homepage, click the My Account link.
        homePage.navigateToMyAccount();

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Login with valid credentials
        loginPage.login("testuser@example.com", "Test@123");

        // Check login result
        boolean isLoggedIn = loginPage.isLoginSuccessful();

        // Print result
        if (isLoggedIn) {
            System.out.println("Login successful");
        } else {
            System.out.println("Login failed");
        }

        // TestNG assertion
        Assert.assertTrue(isLoggedIn);
        Assert.assertTrue(false);

    }
}
