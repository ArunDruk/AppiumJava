import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class Scrolling_apiDemos {
    public static void main(String args[]) throws MalformedURLException, InterruptedException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("deviceName", "Android Emulator");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("platformVersion", "16");
        dc.setCapability("noReset", true);  //Need to provide this if application is pre-installed
        dc.setCapability("forceAppLaunch", true);
//        dc.setCapability("app","C:\\Users\\Arun Kumar Sholaraja\\Downloads\\ApiDemos-debug.apk");
        dc.setCapability("appPackage", "io.appium.android.apis");
        dc.setCapability("appActivity", "io.appium.android.apis.ApiDemos");

        URL url = URI.create("http://127.0.0.1:4723/").toURL();

        AndroidDriver driver = new AndroidDriver(url, dc);
        Thread.sleep(3000);
        System.out.println("Application Launched Successfully");

        // To get the element based on Index count, if there are multiple elements with Same locator.
        //Clicking on Views
        driver.findElements(By.id("android:id/text1")).get(11).click();

        //scroll on web page

        String mobElementToScroll = "Switches";

        WebElement switchElement = driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"+
                ".scrollIntoView(new UiSelector().text(\"" + mobElementToScroll +"\"))"));

//        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Switches']")).click();
        switchElement.click();

        // Turning on Monitored switch
        WebElement monitoredSwitch = driver.findElement(By.id("io.appium.android.apis:id/monitored_switch"));
        monitoredSwitch.click();
        Thread.sleep(2000);
        System.out.println(monitoredSwitch.isSelected());
        System.out.println(monitoredSwitch.isEnabled());
        if(monitoredSwitch.isEnabled())
        {
            System.out.println("Monitored Switch is Enabled");
        }
        else{
            System.out.println("Test Failed");
        }


        Thread.sleep(3000);

        driver.quit();




    }
}
