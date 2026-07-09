package com.bharat.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.testng.annotations.*;

public class BaseTest {
	public static WebDriver driver;
	public static Properties config = new Properties();
	public static Properties Or = new Properties();
	public static FileInputStream fis;

	@BeforeSuite
	public void setUp() throws IOException {
		if (driver == null) {
			fis = new FileInputStream(
					System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\Config.properties");
			config.load(fis);
			fis = new FileInputStream(
					System.getProperty("user.dir") + "\\\\src\\\\test\\\\resources\\\\properties\\\\OR.properties");
			Or.load(fis);

			if (config.getProperty("browser").equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (config.getProperty("browser").equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
			driver.get(config.getProperty("testsiteurl"));
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		}
	}

	@AfterSuite
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}

}
