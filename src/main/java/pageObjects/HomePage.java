package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.HomePageException;

import java.time.Duration;
public class HomePage {
	
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait (driver, Duration.ofSeconds(5));
        
    }
    By searchBox = By.cssSelector("input.search-keyword");
    By addToCartBtn = By.xpath("//button[text()='ADD TO CART']");
    By cartIcon = By.cssSelector("a.cart-icon");
    By checkoutBtn = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
    By productPrice = By.cssSelector(".product-price");
    By totalAmount = By.cssSelector(".totAmt");
    public void searchItem(String item) throws HomePageException{
    	
    	    driver.findElement(searchBox).clear();
 
        if(!driver.findElement(searchBox).isDisplayed()) {
        	throw new HomePageException("Search box not visibe");
        }
        driver.findElement(searchBox).sendKeys(item);
    }
    public void addItemToCart() {
        driver.findElement(addToCartBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
    }
    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }
    public void openCartAndCheckout() {
        driver.findElement(cartIcon).click();
        driver.findElement(checkoutBtn).click();
    }
    public String getFinalAmount() {
        return driver.findElement(totalAmount).getText();
    }
}