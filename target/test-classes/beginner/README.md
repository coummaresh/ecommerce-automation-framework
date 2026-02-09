# Beginner Selenium Tests - README

## 📚 Overview

This package contains **11 beginner-level Selenium WebDriver test classes** designed to teach fundamental Selenium concepts without any framework complexity.

**Target Application:** https://practice.automationtesting.in/

---

## 🎯 Purpose

These tests are specifically created for:
- **Learning Selenium basics** from scratch
- **Understanding how `driver.findElement()` works** internally
- **Practicing different locator strategies**
- **Seeing real-world test scenarios** without framework abstraction
- **Interview preparation** - explaining Selenium fundamentals

---

## 📁 Test Files

### 🔐 Login Tests (3 files)
1. **ValidLoginTest.java** - Login with valid credentials
2. **InvalidLoginTest.java** - Test invalid login scenarios
3. **EmptyCredentialsLoginTest.java** - Test empty credentials validation

### 🛍️ Shop Tests (3 files)
4. **ProductListingTest.java** - Verify products are displayed
5. **ProductTitlesTest.java** - Extract and validate product titles
6. **CategoryFilterTest.java** - Test category filtering

### 🛒 Cart Tests (3 files)
7. **AddToCartTest.java** - Add product to cart
8. **RemoveFromCartTest.java** - Remove product from cart
9. **AddMultipleProductsTest.java** - Add multiple products

### 💳 Checkout Tests (2 files)
10. **CheckoutTest.java** - Complete checkout with billing details
11. **CheckoutPageLoadTest.java** - Verify checkout page loads

### 🎬 End-to-End Test (1 file)
12. **CompleteOrderFlowTest.java** - Complete order placement flow (Login → Shop → Cart → Checkout → Order)

---

## ✅ What Makes These "Beginner" Tests?

### ❌ NO Framework Components
- No Page Object Model (POM)
- No PageFactory or @FindBy annotations
- No TestNG (@Test, @Before, @After)
- No BaseTest or inheritance
- No Extent Reports
- No utility classes or abstraction

### ✅ Pure Selenium Basics
- `public static void main(String[] args)` - Standard Java entry point
- `WebDriver driver = new ChromeDriver()` - Direct driver initialization
- `driver.findElement(By.id("username"))` - Direct element location
- `Thread.sleep()` - Simple waits
- `if/else` - Simple validations
- `System.out.println()` - Console output

---

## 🚀 How to Run

### Prerequisites
1. **Java JDK** (8 or higher)
2. **ChromeDriver** installed and in system PATH
3. **Selenium WebDriver** JAR files (included in Maven dependencies)

### Method 1: Run from IDE (Recommended for Beginners)
1. Open any test file in Eclipse/IntelliJ
2. Right-click on the file
3. Select **"Run As"** → **"Java Application"**
4. Watch the browser automation and console output

### Method 2: Run from Command Line
```bash
# Navigate to project directory
cd "c:\Users\kumar\OneDrive\E Commerce website project - Copy\EcommerceAutomationFramework"

# Run a test (example)
java -cp "target/classes;target/test-classes" beginner.ValidLoginTest
```

---

## 📖 Learning Path (Recommended Order)

### Start Here (Easiest)
1. **ValidLoginTest.java** - Basic form filling and clicks
2. **ProductListingTest.java** - Finding multiple elements

### Intermediate
3. **ProductTitlesTest.java** - Extracting text from elements
4. **InvalidLoginTest.java** - Error message validation
5. **AddToCartTest.java** - Working with dynamic elements

### Advanced Beginner
6. **CategoryFilterTest.java** - Handling page reloads
7. **RemoveFromCartTest.java** - Page state changes
8. **AddMultipleProductsTest.java** - Element list refresh
9. **CheckoutTest.java** - Multiple form fields

### Complete Flow
10. **CheckoutPageLoadTest.java** - Element presence checks
11. **CompleteOrderFlowTest.java** - Full end-to-end journey

---

## 🔍 Locator Strategies Used

| Locator | Example | Used In |
|---------|---------|---------|
| `By.id()` | `By.id("username")` | Login, Checkout |
| `By.name()` | `By.name("login")` | Login |
| `By.linkText()` | `By.linkText("Shop")` | Navigation |
| `By.cssSelector()` | `By.cssSelector(".cart_item")` | Cart, Shop |

---

## 💡 Key Concepts Demonstrated

### 1. Element Location
```java
WebElement element = driver.findElement(By.id("elementId"));
```

### 2. Finding Multiple Elements
```java
List<WebElement> elements = driver.findElements(By.cssSelector(".class"));
int count = elements.size();
```

### 3. Element Interactions
```java
element.click();           // Click button/link
element.sendKeys("text");  // Type text
element.clear();           // Clear text field
```

### 4. Getting Element Text
```java
String text = element.getText();
System.out.println("Text: " + text);
```

### 5. Visibility Check
```java
if (element.isDisplayed()) {
    System.out.println("Element is visible");
}
```

### 6. Simple Waits
```java
Thread.sleep(2000); // Wait 2 seconds for page load
```

### 7. Exception Handling
```java
try {
    // Test code
} catch (Exception e) {
    System.out.println("Error: " + e.getMessage());
} finally {
    driver.quit(); // Always close browser
}
```

---

## 📊 Expected Console Output

Each test provides detailed step-by-step output:

```
========================================
STEP 1: Setting up ChromeDriver
========================================
✓ ChromeDriver initialized and window maximized

========================================
STEP 2: Navigating to Application
========================================
✓ Navigated to: https://practice.automationtesting.in/

========================================
STEP 3: Clicking on My Account Link
========================================
✓ Clicked on 'My Account' link
✓ My Account page loaded

...

========================================
✓✓✓ TEST PASSED: LOGIN SUCCESSFUL ✓✓✓
========================================
```

---

## 🎓 What You'll Learn

### From These Tests
- ✅ How to initialize WebDriver
- ✅ How to navigate to URLs
- ✅ How to find elements using different locators
- ✅ How to interact with web elements
- ✅ How to extract text from elements
- ✅ How to validate test results
- ✅ How to handle exceptions
- ✅ How to close browser properly

### Next Steps After Mastering These
1. Compare with the original framework (in `tests` package)
2. Learn why Page Object Model exists
3. Understand TestNG benefits
4. Implement WebDriverWait instead of Thread.sleep()
5. Add proper assertions
6. Create reusable methods
7. Build your own framework

---

## 🔧 Troubleshooting

### Browser doesn't open
- **Issue:** ChromeDriver not found
- **Solution:** Install ChromeDriver and add to system PATH
- **Alternative:** Set driver path in code:
  ```java
  System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");
  ```

### Element not found
- **Issue:** Element locator is incorrect or page not loaded
- **Solution:** 
  - Verify locator using browser DevTools (F12)
  - Increase `Thread.sleep()` time
  - Check if element is in iframe

### Test runs but fails
- **Issue:** Website structure may have changed
- **Solution:** 
  - Inspect element and update locator
  - Check if website is accessible

---

## 📝 Code Template

Use this template to create your own beginner tests:

```java
package beginner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyTest {
    public static void main(String[] args) {
        WebDriver driver = null;
        
        try {
            // Setup
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            
            // Navigate
            driver.get("https://practice.automationtesting.in/");
            Thread.sleep(2000);
            
            // Your test steps here
            WebElement element = driver.findElement(By.id("elementId"));
            element.click();
            
            // Validation
            if (/* condition */) {
                System.out.println("✓ TEST PASSED");
            } else {
                System.out.println("✗ TEST FAILED");
            }
            
        } catch (Exception e) {
            System.out.println("✗ ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
```

---

## 🌟 Best Practices Demonstrated

1. ✅ **Always use try-catch-finally** for proper cleanup
2. ✅ **Maximize browser window** for consistent element visibility
3. ✅ **Add waits** after navigation and clicks
4. ✅ **Clear fields** before entering text
5. ✅ **Print step-by-step output** for debugging
6. ✅ **Check element visibility** before interaction
7. ✅ **Close browser** in finally block

---

## 📚 Additional Resources

- **Selenium Documentation:** https://www.selenium.dev/documentation/
- **Practice Website:** https://practice.automationtesting.in/
- **Locator Strategies:** https://www.selenium.dev/documentation/webdriver/elements/locators/

---

## 🎯 Interview Tips

When explaining these tests in interviews:

1. **Start with basics:** "I initialize ChromeDriver and navigate to the URL"
2. **Explain locators:** "I use By.id() because it's the most reliable locator"
3. **Describe actions:** "I use sendKeys() to enter text and click() to submit"
4. **Mention validation:** "I verify success by checking if the Dashboard link is displayed"
5. **Discuss cleanup:** "I always close the browser in the finally block"

---

## ✨ Summary

These 11 beginner tests provide a **complete foundation** in Selenium WebDriver without any framework complexity. Master these before moving to advanced frameworks!

Project Status:
This is a learning and work-in-progress automation framework.
Currently implemented:
- Login automation
- Page Object Model structure
- Base test and base page design

Future scope:
- Cart and checkout automation
- End-to-end order flow


**Happy Learning! 🚀**
