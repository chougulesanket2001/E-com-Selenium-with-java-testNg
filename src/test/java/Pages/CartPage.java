package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CartPage {

    WebDriver driver;

    By cartTitle = By.xpath("//h1[contains(text(),'Shopping Cart')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyCart() {
        String text = driver.findElement(cartTitle).getText();
        Assert.assertTrue(text.contains("Shopping Cart"));
    }
}