import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Text_checkbox_radiobutton {
    public static void main(String args[]) throws MalformedURLException, InterruptedException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("deviceName", "Android Emulator");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("platformVersion", "16");
        dc.setCapability("noReset",true);  //Need to provide this if application is pre-installed
        dc.setCapability("forceAppLaunch",true);
//        dc.setCapability("app","C:\\Users\\Arun Kumar Sholaraja\\Downloads\\ApiDemos-debug.apk");
        dc.setCapability("appPackage","io.appium.android.apis");
        dc.setCapability("appActivity","io.appium.android.apis.ApiDemos");

        URL url= URI.create("http://127.0.0.1:4723/").toURL();

        AndroidDriver driver=new AndroidDriver(url,dc);
        Thread.sleep(3000);
        System.out.println("Application Launched Successfully");

        // To get the element based on Index count, if there are multiple elements with Same locator.
        driver.findElements(By.id("android:id/text1")).get(11).click();

//       driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Views']")).click();

        //To get the number of elements inside Views
        List<WebElement> viewElements = driver.findElements(By.id("android:id/text1"));
        for(WebElement element:viewElements)
        {
            System.out.println(element.getText());
        }
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Controls']")).click();
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='1. Light Theme']")).click();

        driver.findElement(By.id("io.appium.android.apis:id/edit")).sendKeys("Welcome Arun to Mobile Automation");
        driver.findElement(By.id("io.appium.android.apis:id/check2")).click();

        boolean val1 = driver.findElement(By.id("io.appium.android.apis:id/check2")).isEnabled();
        System.out.println("IsEnabled: " + val1);

        driver.findElement(By.id("io.appium.android.apis:id/radio1")).click();
        boolean val2 = driver.findElement(By.id("io.appium.android.apis:id/radio1")).isEnabled();
        System.out.println("IsEnabled: " + val2);


        Thread.sleep(3000);
        driver.quit();
    }
}
