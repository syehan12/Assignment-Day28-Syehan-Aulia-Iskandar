package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.ExcelReader;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(ConfigReader.getProperty("username"));
        loginPage.enterPassword(ConfigReader.getProperty("password"));
        loginPage.clickLogin();

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertEquals(dashboardPage.getHeaderText(), "Dashboard", "Header text mismatch!");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("InvalidUser");
        loginPage.enterPassword("InvalidPass");
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials", "Error message mismatch!");
    }
}

//public class LoginTest{
//
//    private WebDriver driver;
//
//
//    @BeforeMethod
//    public void setUp() {
//        // TODO: Create WebDriver
//        // TODO: Open https://www.saucedemo.com/
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//    }
//
//    private void login(String username, String password){
//        driver.findElement(By.id("user-name")).sendKeys(username);
//        driver.findElement(By.id("password")).sendKeys(password);
//        driver.findElement(By.id("login-button")).click();
//
//    }
//
//    @Test
//    public void hardAssertLoginTest() {
//        // TODO:
//        // 1. Perform a valid login
//        // 2. Add at least one Hard Assert
//        login("standard_user", "secret_sauce");
//        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
//    }
//
//    @Test
//    public void softAssertLoginTest() {
//        // TODO:
//        // 1. Perform a valid login
//        // 2. Add at least two Soft Assert validations
//        // 3. Remember to call assertAll()
//        login("standard_user", "secret_sauce");
//
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
//        softAssert.assertTrue(driver.findElement(By.id("inventory_container")).isDisplayed(), "Inventory container is not displayed");
//        softAssert.assertTrue(driver.findElement(By.id("page_wrapper")).isDisplayed(), "Page Wrapper is not displayed");
//        softAssert.assertAll();
//    }
//
//    @DataProvider(name = "loginData")
//    public Object[][] loginData() {
//        // TODO: Read login-data.xlsx using Apache POI
//        // Return: testCase, username, password, expectedResult
//        return ExcelReader.readExcel("src/test/resources/testdata/login-data.xlsx");
//    }
//
//    @Test(dataProvider = "loginData")
//    public void dataDrivenLoginTest(
//            String testCase,
//            String username,
//            String password,
//            String expectedResult) {
//        // TODO:
//
//        login(username, password);
//
//        switch (expectedResult) {
//            case "SUCCESS":
//                Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", testCase + " : should be success");
//                break;
//
//            case "INVALID_USERNAME":
//                Assert.assertTrue(
//                        driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed(),
//                        testCase + ": Error message should be displayed"
//                );
//                break;
//
//            case "INVALID_PASSWORD":
//                Assert.assertTrue(
//                        driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed(),
//                        testCase + ": Error message should be displayed"
//                );
//                break;
//
//            default:
//                Assert.fail("Invalid expectedResult: " + expectedResult);
//        }
//    }
//
//    @AfterMethod
//    public void tearDown() {
//        // TODO: Quit browser
//    }
//}
