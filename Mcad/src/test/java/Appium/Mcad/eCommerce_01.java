package Appium.Mcad;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class eCommerce_01 extends MobileBaseTest{

//General_Store- apk file change in basttest
	@Test
	public void TC_01() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Austria\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Austria']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("mango");
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Jordan 6 Rings\"));"));
		Thread.sleep(1000);
		int ProductCount= driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
		Thread.sleep(1000);
		System.out.println(ProductCount);
		for(int i=0;i<=ProductCount;i++) {
			Thread.sleep(1000);
			String ProductName = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
			Thread.sleep(1000);
			System.out.println(ProductName);
			if(ProductName.equalsIgnoreCase("Jordan 6 Rings")) {
				driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
				break;
			}
		}
		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		Thread.sleep(1000);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text","Cart" ));
		Thread.sleep(1000);
		String lastProductName = driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
		Assert.assertEquals(lastProductName, "Jordan 6 Rings");
	}
}
