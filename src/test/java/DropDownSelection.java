import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.LongPressOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DropDownSelection {
    public static void main(String args[]) throws MalformedURLException, InterruptedException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("deviceName", "Android Emulator");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("platformVersion", "16");
        dc.setCapability("noReset", true);  //Need to provide this if application is pre-installed
        dc.setCapability("forceAppLaunch", true);
        dc.setCapability("appPackage", "io.appium.android.apis");
        dc.setCapability("appActivity", "io.appium.android.apis.ApiDemos");

        URL url = URI.create("http://127.0.0.1:4723/").toURL();

        AndroidDriver driver = new AndroidDriver(url, dc);

        Thread.sleep(3000);
        System.out.println("Application Launched Successfully");

//        Clicking on Views
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Views']")).click();
        Thread.sleep(1000);

        // Clicking on Controls
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Controls']")).click();
        Thread.sleep(1000);

        //Clicking on Light Theme
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='1. Light Theme']")).click();
        Thread.sleep(1000);

//        clicking on Mercury
        driver.findElements(By.id("android:id/text1")).getFirst().click();
        Thread.sleep(1000);

        // Get all the options in the drop down and print it
        List<WebElement> drpDownOptions = driver.findElements(By.id("android:id/text1"));

        for(WebElement option: drpDownOptions){
            System.out.println(option.getText());
        }

        // Clicking on Jupiter
        driver.findElements(By.id("android:id/text1")).get(4).click();

        Thread.sleep(3000);
        System.out.println("Session closed");
        driver.quit();

    }
}
