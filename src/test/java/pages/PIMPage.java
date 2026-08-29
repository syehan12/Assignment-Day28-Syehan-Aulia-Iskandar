package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {
    private WebDriver driver;

    private By employeeNameInput = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
    private By searchButton = By.xpath("//button[@type='submit']");
    private By tableResultRecord = By.xpath("//div[@class='oxd-table-card']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmployeeName(String name) {
        driver.findElement(employeeNameInput).sendKeys(name);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    public boolean isRecordFound() {
        return driver.findElements(tableResultRecord).size() > 0;
    }
}