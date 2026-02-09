//HomePage = WHAT to do on that page

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * HomePage
 * 
 * Page classes only store locators + actions
 * Page Object class for Home Page (Framework / POM Design)
 * 
      🎯 What HomePage is RESPONSIBLE for:
      
         ✔ Knowing where elements are ✔ Performing simple actions
           
      It only knows:
         ✔ what to click              ✔ what to read

 */
public class HomePage extends BasePage {

    // ===== Locators =====

	@FindBy(partialLinkText = "Account")
	private WebElement myAccountLink;

    @FindBy(linkText = "Shop")
    private WebElement shopLink;

    @FindBy(css = ".wpmenucart-contents")
    private WebElement cartIcon;

    @FindBy(css = ".cartcontents")
    private WebElement cartItemCount;

    // ===== Constructor =====

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ===== Actions =====
    
    public void navigateToMyAccount() {
        click(myAccountLink);
        System.out.println("Clicked on My Account link");
    }

    public void navigateToShop() {
        click(shopLink);
        System.out.println("Clicked on Shop link");
    }

    public void clickCartIcon() {
        click(cartIcon);
        System.out.println("Clicked on Cart icon");
    }
 // Add product to cart from shop page
    public void addProductToCart() {
        navigateToShop();
        // TODO: add locator for Add to Cart button
        System.out.println("Navigated to Shop and added product to cart");
    }

    // Go to cart page
    public void goToCart() {
        clickCartIcon();
        System.out.println("Navigated to Cart page");
    }

    public String getCartItemCount() {
        String count = getText(cartItemCount);
        System.out.println("Cart item count: " + count);
        return count;
    }

    public boolean isHomePageLoaded() {
        return isDisplayed(shopLink);
    }
}