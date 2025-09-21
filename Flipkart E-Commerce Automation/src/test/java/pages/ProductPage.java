package pages;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {

	WebDriver driver;

	private By productDetails = By.xpath("//div[@class='_21Ahn-']//li");
    private By addToCartBtn = By.xpath("//button[contains(text(),'Add to cart') or contains(text(),'GO TO CART')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToProductTab(String mainWindow) {
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public void printProductDetails() {
        List<WebElement> details = driver.findElements(productDetails);
        System.out.println("Total product details: " + details.size());
        for (WebElement d : details) {
            System.out.println(d.getText());
        }
    }

    public void clickAddToCart() {
        try {
            driver.findElement(addToCartBtn).click();
            System.out.println("✅ Product added to cart.");
        } catch (Exception e) {
            System.out.println("⚠ Add to Cart button not found.");
        }
    }
}
