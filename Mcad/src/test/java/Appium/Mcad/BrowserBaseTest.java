package Appium.Mcad;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;


import org.testng.annotations.BeforeClass;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BrowserBaseTest {

	public AndroidDriver driver;
	public UiAutomator2Options options;
	
	@BeforeClass
	public void ConfigureAppium() throws MalformedURLException, URISyntaxException {
		
	 options= new UiAutomator2Options();
	// options.setChromedriverExecutiable("set the path of chromedriver"); 
	//options.setDeviceName("Masiha");
	options.setDeviceName("GeneralStore");
//	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\Mcad\\Resource\\resources\\ApiDemos-debug.apk");
	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\Mcad\\Resource\\resources\\General-Store.apk");
	options.setCapability("browserName", "Chrome");
	 driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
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

	

