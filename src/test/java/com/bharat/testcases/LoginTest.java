package com.bharat.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.bharat.base.BaseTest;

@Test
public class LoginTest extends BaseTest{
	
	public void loginAsBankManager() throws InterruptedException {
		driver.findElement(By.cssSelector(Or.getProperty("bnkMngrLgn"))).click();
		Thread.sleep(3000);
	}

}
