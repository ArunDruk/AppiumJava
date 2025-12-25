import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class ChromeBrowserAutomation {
    public static void main(String args[]) throws MalformedURLException, InterruptedException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("deviceName", "Android Emulator");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("platformVersion", "16");
        dc.setCapability("noReset", true);  //Need to provide this if application is pre-installed
        dc.setCapability("forceAppLaunch", true);
        dc.setCapability("browserName", "Chrome");
        dc.setCapability("chromedriverExecutable","C:\\Users\\Arun Kumar Sholaraja\\IdeaProjects\\AppiumJava\\drivers\\chromedriver.exe");
        URL url = URI.create("http://127.0.0.1:4723/").toURL();

        AndroidDriver driver = new AndroidDriver(url, dc);

        String webUrl = "https://www.msn.com/en-in";
        driver.get(webUrl);
        Thread.sleep(2000);

//        driver.findElement(By.xpath("//android.widget.Button[@text='Open Search page']")).click();

        driver.findElement(By.xpath("//img[@alt ='Open Search page']")).click();
        driver.findElement(By.id("q")).sendKeys("wwe");
        driver.findElement(By.xpath("//img[@alt ='Open Search page']")).click();
        Thread.sleep(2000);
//        Keys.RETURN    // To handle keypad keys.
        System.out.println("Browser Launched Successfully");

        driver.quit();
    }
}
