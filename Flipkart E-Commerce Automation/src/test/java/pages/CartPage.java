package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

	WebDriver driver;

	private By cartTitle = By.xpath("//span[text()='My Cart']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isCartDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            return wait.until(d -> d.findElement(cartTitle).isDisplayed());
        } catch (Exception e) {
            System.out.println("❌ Cart page not displayed.");
            return false;
        }
    }
}
