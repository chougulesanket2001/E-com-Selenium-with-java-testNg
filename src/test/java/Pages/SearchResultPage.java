package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage {

    WebDriver driver;

    By firstProduct = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a");

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}