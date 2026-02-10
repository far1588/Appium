package Appium.Mcad;

import static org.testng.Assert.assertEquals;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumBasics extends MobileBaseTest {

	@Test
	public void wifiSettingName()  {
String awifi = "WiFi settings";
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		driver.findElement(By.xpath("//android.widget.ListView[@resource-id='android:id/list']/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		String wifi = driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(wifi, "WiFi settings");
		//assert.assertEquals(awifi,wifi);
		driver.findElement(By.id("android:id/edit")).sendKeys("MFwifi");
		driver.findElement(By.id("android:id/button1")).click();
}
}
