package Appium.Mcad;

import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class MiscellaneousLandscapeClipboardTestingKeyBoardEvent extends MobileBaseTest{

	@Test
	public void MiscellaneousTest() {
		
		String awifi = "WiFi settings";
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		driver.findElement(By.id("android:id/checkbox")).click();

		//Landscape Mode
		DeviceRotation landscape= new DeviceRotation(0, 0, 90);
		driver.rotate(landscape);
		
		driver.findElement(By.xpath("//android.widget.ListView[@resource-id='android:id/list']/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		String wifi = driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(wifi, "WiFi settings");
		//copy to clip board -> paste to clip board
		driver.setClipboardText("Mwifi");
		driver.findElement(By.id("android:id/edit")).sendKeys(driver.getClipboardText());
		driver.findElement(By.id("android:id/button1")).click();
		//Keyboard Actions
		driver.pressKey(new KeyEvent(AndroidKey.HOME));

		
	}
}
