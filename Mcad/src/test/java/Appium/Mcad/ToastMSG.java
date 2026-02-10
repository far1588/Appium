package Appium.Mcad;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class ToastMSG extends MobileBaseTest {

	//General_Store- apk file change in basttest
		@Test
		public void ToastMSGTest() throws InterruptedException {
			Thread.sleep(3000);
			driver.findElement(By.id("android:id/text1")).click();
			driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Austria\"));"));
			driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Austria']")).click();
			//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("mango");
			driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
			
		Thread.sleep(1000);
			String ToastMsg = driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("Name");
			Assert.assertEquals(ToastMsg, "Please enter your name");
	
		}}
