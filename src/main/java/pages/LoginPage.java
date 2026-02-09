package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage = login actions + login results
 * LoginPage (Beginner Friendly + Complete)
 * Handles login, login validation, error message and logout
 */
public class LoginPage extends BasePage {

    // ===== Locators =====

    // Login fields
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(name = "login")
    private WebElement loginButton;

    // After login
    @FindBy(partialLinkText = "Account")
    private WebElement accountLink;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    // Error message
    @FindBy(css = ".woocommerce-error")
    private WebElement errorMessage;

    // ===== Constructor =====

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ===== Actions =====

    // Enter username
    public void enterUsername(String username) {
        sendKeys(usernameField, username);
    }

    // Enter password
    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    // Click login button
    public void clickLogin() {
        click(loginButton);
    }

    // Perform complete login
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // ===== Validations =====

    // Check login success
    public boolean isLoginSuccessful() {
        return isDisplayed(accountLink);
    }

    // Check if error message is shown
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    // Get error message text
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    // Logout
    public void logout() {
        if (isDisplayed(logoutLink)) {
            click(logoutLink);
        }
    }
}
