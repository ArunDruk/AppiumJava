import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class dialerAutomation {
    public static void main(String args[]) throws MalformedURLException, InterruptedException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("deviceName", "Android Emulator");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("platformVersion", "16");
        dc.setCapability("noReset",true);  //Need to provide this if application is pre-installed
        dc.setCapability("forceAppLaunch",true);
//        dc.setCapability("app","C:\\Users\\Arun Kumar Sholaraja\\Downloads\\ApiDemos-debug.apk");
        dc.setCapability("appPackage","com.google.android.dialer");
        dc.setCapability("appActivity","com.google.android.dialer.extensions.GoogleDialtactsActivity");

        URL url= URI.create("http://127.0.0.1:4723/").toURL();
//        URL url= URI.create("http://192.168.225.230:4723/").toURL();

        AndroidDriver driver=new AndroidDriver(url,dc);
        Thread.sleep(3000);
        System.out.println("Application Launched Successfully");

        driver.findElement(By.id("com.google.android.dialer:id/dialpad_fab")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.google.android.dialer:id/dialpad_key_number' and @text='2']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.google.android.dialer:id/dialpad_key_number' and @text='6']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.google.android.dialer:id/dialpad_key_number' and @text='9']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//android.widget.TextView[@resource-id='com.google.android.dialer:id/dialpad_key_number' and @text='4']")).click();
        Thread.sleep(1000);
       String dialedDigits= driver.findElement(By.id("com.google.android.dialer:id/digits")).getText();
        if (dialedDigits.equals("269-4")){
            System.out.println("Test passed");
        }
        else{
            System.out.println("Test failed");
        }
        driver.quit();

    }
}

