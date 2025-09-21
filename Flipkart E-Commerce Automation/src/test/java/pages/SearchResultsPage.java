package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage {

	WebDriver driver;

    private By firstProduct = By.xpath("(//a[contains(@href,'/p/')])[1]");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFirstProduct() {
        WebElement product = driver.findElement(firstProduct);
        product.click();
    }
}
