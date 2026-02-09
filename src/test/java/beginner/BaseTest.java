package beginner;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ExtentReportManager;
import utils.ScreenshotUtil;

/**
 * BaseTest
 * - Browser setup
 * - Extent report
 * - Screenshot on failure
 */

public class BaseTest {

    protected WebDriver driver;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp(Method method) {

        extent = ExtentReportManager.getReportInstance();
        test = extent.createTest(method.getName());

        driver = new ChromeDriver();
        test.info("Chrome browser launched");

        driver.get("https://practice.automationtesting.in/");
        test.info("Navigated to application");

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            // Capture screenshot
            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(driver, result.getName());

            test.fail(result.getThrowable());
            test.addScreenCaptureFromPath(screenshotPath);

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed successfully");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test skipped");
        }

        extent.flush();

        if (driver != null) {
            driver.quit();
        }
    }
}
