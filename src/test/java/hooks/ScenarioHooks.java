package hooks;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import base.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public class ScenarioHooks extends Base {
	@Before
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	@After
	public void tearDown(Scenario scenario) throws InterruptedException
	{
		System.out.println("REACHED TEARDOWN");
		  if (!scenario.isFailed()) {
			  Thread.sleep(2000);
	            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	            Allure.addAttachment("Screenshot",new ByteArrayInputStream(screenshot));
	        }
		  Thread.sleep(3000);
			driver.quit();
	}
}

