package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class AddToCart extends WebBrowser {
    private static String itemList = "//div[@class='inventory_item_name ']";
    private static String itemName = "Sauce Labs Backpack";
    private static String addCart=  "//button[text()='Add to cart']";
    private static String clickOnCart = "//a[@class='shopping_cart_link']";
    private static String checkOutButton = "//button[text()='Checkout']";


    public AddToCart() {
        super();
    }

    public void addItemToCart() throws InterruptedException {
        List<WebElement> getItems = driver.findElements(By.xpath(itemList));
        for (WebElement options : getItems) {
            System.out.println(options.getText());
            if (options.getText().equals(itemName)) {
                options.click();
                driver.findElement(By.xpath(addCart)).click();
                WebDriverWait myWait=new WebDriverWait(driver,Duration.ofSeconds(10));
               WebElement cart= myWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(clickOnCart)));
                cart.click();
                driver.findElement(By.xpath(checkOutButton)).click();
                break;
            }

        }
    }
}

