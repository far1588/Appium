package Appium.Mcad;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;

public class OpenAppUsingAppPackageAndAppName extends MobileBaseTest {

	
	@Test
	public void AppPackageAndAppNameTest() {
		//89c4486 u0 io.appium.android.apis/io.appium.android.apis.app.AlertDialogSamples
		Activity activity=new Activity("io.appium.android.apis", "apis/io.appium.android.apis.app.AlertDialogSamples");

		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of(
			    "intent", "io.appium.android.apis/io.appium.android.apis.app.AlertDialogSamples"));

	}
	
	
}
