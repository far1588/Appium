package Appium.Mcad;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class eCommerce_02 extends MobileBaseTest {

	//General_Store- apk file change in basttest
		@Test
		public void TC_02() throws InterruptedException {
			Thread.sleep(3000);
			driver.findElement(By.id("android:id/text1")).click();
			driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Austria\"));"));
			driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Austria']")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("mango");
			driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
			Thread.sleep(1000);
			driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(0).click();
			Thread.sleep(1000);
			driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(1).click();
			
			driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
			Thread.sleep(1000);
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(1000));
			wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text","Cart" ));
			Thread.sleep(1000);
			
			List<WebElement> ProductPrice = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
			int Count = ProductPrice.size();
			double totalsum=0;
			for(int i=0;i<Count;i++) {
				String amountString= ProductPrice.get(i).getText();
				double price = Double.parseDouble(amountString.substring(1));
					totalsum=totalsum+price;
			}
			String displayprice = driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
			double displayformateprice = getformateAmount(displayprice);
			Assert.assertEquals(totalsum, displayformateprice);
			WebElement Longpress = driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
			LongPressAction(Longpress);
			driver.findElement(By.id("android:id/button1")).click();
			driver.findElement(AppiumBy.className("android.widget.CheckBox")).click();
			driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();
			Set<String> contexts = driver.getContextHandles();
			for(String context:contexts) {
				System.out.println(context);
			}
			//to run this code u need to have ( No Chromedriver found that can automate Chrome '133.0.6943') this chrome version installed
			// go to basetest and under UiAutomator object paste this code- options.setChromedriverExecutiable("set the path of chromedriver");
			Thread.sleep(1000);
			driver.context("WEBVIEW_stetho_com.google.android.apps.messaging");
			Thread.sleep(5000);
			driver.findElement(By.id("APjFqb")).sendKeys("elon");
			driver.findElement(By.id("APjFqb")).sendKeys(Keys.ENTER);
			driver.pressKey(new KeyEvent(AndroidKey.BACK));
			driver.context("NATIVE_APP");
		}
	}


