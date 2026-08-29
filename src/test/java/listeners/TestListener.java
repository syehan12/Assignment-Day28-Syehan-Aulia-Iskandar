package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import driver.DriverManager;
import utils.ExtentManager;
import utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("=== STARTING TEST: " + result.getName() + " ===");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("=== TEST PASSED: " + result.getName() + " ===");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("=== TEST FAILED: " + result.getName() + " ===");
        logger.error("Reason: ", result.getThrowable());


        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            captureScreenshot(driver, result.getName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("=== TEST SKIPPED: " + result.getName() + " ===");
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("Starting Test Suite execution: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Finished Test Suite execution: " + context.getName());
    }

    // Helper method untuk Automatic Screenshot
    private void captureScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = testName + "_" + timestamp + ".png";
        String directory = "test-output/screenshots/";
        String filePath = directory + fileName;

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);

        try {
            FileHandler.createDir(new File(directory));
            FileHandler.copy(srcFile, destFile);
            logger.info("Screenshot tersimpan otomatis di: " + filePath);
        } catch (IOException e) {
            logger.error("Gagal menyimpan screenshot: ", e);
        }
    }
}