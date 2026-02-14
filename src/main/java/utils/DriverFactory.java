package utils;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

    public static WebDriver driver;

    public WebDriver initDriver(String browser) {

        try {
            	driver = new EdgeDriver();
            	driver.manage().window().maximize();
        } catch (Exception ex) {
        }
        return driver;
    }    
}
