package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

	WebDriver driver;

    private By closeLoginBtn = By.xpath("//button[contains(text(),'✕')]");
    private By searchBox = By.name("q");
    private By searchBtn = By.cssSelector("button[type='submit']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void closeLoginPopup() {
        try {
            driver.findElement(closeLoginBtn).click();
        } catch (Exception e) {
            System.out.println("No login popup displayed.");
        }
    }

    public void searchProduct(String productName) {
        WebElement search = driver.findElement(searchBox);
        search.clear();
        search.sendKeys(productName);
        driver.findElement(searchBtn).click();
    }
}
