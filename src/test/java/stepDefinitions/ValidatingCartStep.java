package stepDefinitions;

import org.testng.Assert;

import base.Base;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.HomePage;

import utils.ConfigReader;
import utils.DriverFactory;
import utils.ExcelReader;

import java.util.Properties;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class ValidatingCartStep extends Base{
    Properties prop;
    HomePage homePage;
    String searchItem;
    String homePagePrice;
    String cartPrice;
    private static final Logger Logger =	LogManager.getLogger(ValidatingCartStep.class);
    @Given("user is on GreenKart home page")
    public void user_is_on_greenkart_home_page() {
        try {
          	ConfigReader configreader = new ConfigReader();
          	String browser = configreader.getBrowser();
        	    String baseUrl = configreader.getBaseUrl();
        	    Logger.debug("Code has reached given method");
            driver = new DriverFactory().initDriver (browser);
            Logger.debug("URL is launched");
            driver.get(baseUrl);
            homePage = new HomePage(driver);
            searchItem = ExcelReader.getCellData("Sheet1", 1, 0);
        } catch (Exception ex) {
            Assert.fail("Application launch failed");
            Logger.fatal("Exception is when:"+ex.getMessage());
        }
    }
    @When("user searches vegetable and adds it to cart")
    public void user_searches_vegetable_and_adds_it_to_cart() {
        try {
            homePage.searchItem(searchItem);
            Thread.sleep(2000); 
            Logger.debug("Item is searched");
            homePage.addItemToCart();
            Thread.sleep(2000); 
            Logger.debug("Item added to cart");
            homePagePrice = homePage.getProductPrice();
            Thread.sleep(2000); 
            homePage.openCartAndCheckout();
            Thread.sleep(2000); 
            Logger.debug("Checkout price is shown");
        } catch (Exception ex) {
            Assert.fail("Search or Add to Cart failed");
            Logger.fatal("Exception is when:"+ex.getMessage());
        }
    }
   /* @Then("cart should show correct final price")
    public void cart_should_show_correct_final_price() {
        try {
        	Thread.sleep(2000); 
            cartPrice = homePage.getFinalAmount();
            Thread.sleep(2000); 
            Assert.assertEquals(homePagePrice,cartPrice);
            Thread.sleep(2000); 
        } catch (Exception ex) {
            Assert.fail("Price validation failed");
            Logger.fatal("Exception is when:"+ex.getMessage());
        } finally {
            driver.quit();
        }
    }*/
}
