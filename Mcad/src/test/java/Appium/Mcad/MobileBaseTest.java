package Appium.Mcad;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class MobileBaseTest {

	public AndroidDriver driver;
	public UiAutomator2Options options;
	
	@BeforeClass
	public void ConfigureAppium() throws MalformedURLException, URISyntaxException {
		
	 options= new UiAutomator2Options();
	// options.setChromedriverExecutiable("set the path of chromedriver"); need to set this to switch between native to web and viceversa
	//options.setDeviceName("Masiha");
	options.setDeviceName("GeneralStore");
//	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\Mcad\\Resource\\resources\\ApiDemos-debug.apk");
	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\Mcad\\Resource\\resources\\General-Store.apk");
	
	 driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	}
	
	public void LongPressAction(WebElement ele) {
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) ele).getId(), "duration",2000
			));
	}
	//direction - up,down,left,right
	public void SwipActions(WebElement ele, String Direction) {
		
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				   "elementId",((RemoteWebElement) ele).getId(),
				    "direction", Direction,
				    "percent", 0.25
				));
	}
	
	public void scrollToEnd() {
	boolean canScrollMore;
	do{
	 canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 1.0
		));
	}while(canScrollMore);
	}
	
	public double getformateAmount(String Amount){
		double price = Double.parseDouble(Amount.substring(1));
		return price;
	}
	
	/*@AfterClass
	public void TearDown() {
		 driver.quit();   
	}  */
}
