package tests;

import pages.DashboardPage;
import pages.LoginPage;
import pages.PIMPage;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeTest extends BaseTest {

    @Test(priority = 3, description = "Verifikasi pencarian karyawan di modul PIM")
    public void testSearchEmployee() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(ConfigReader.getProperty("username"));
        loginPage.enterPassword(ConfigReader.getProperty("password"));
        loginPage.clickLogin();


        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPIMMenu();


        PIMPage pimPage = new PIMPage(driver);
        pimPage.enterEmployeeName("a");
        pimPage.clickSearch();


        boolean isFound = pimPage.isRecordFound();
        Assert.assertTrue(isFound, "Hasil pencarian karyawan kosong / data tidak ditemukan di tabel!");
    }
}