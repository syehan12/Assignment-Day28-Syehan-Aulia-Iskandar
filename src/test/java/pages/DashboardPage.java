package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;

    private By dashboardHeader = By.xpath("//h6[contains(@class, 'oxd-topbar-header-breadcrumb-module')]");
    private By pimMenu = By.xpath("//span[text()='PIM']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeaderText() {
        return driver.findElement(dashboardHeader).getText();
    }

    public void clickPIMMenu() {
        driver.findElement(pimMenu).click();
    }
}