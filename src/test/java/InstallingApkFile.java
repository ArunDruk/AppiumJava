import org.openqa.selenium.remote.DesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class InstallingApkFile {
    public static void main(String args[]) throws MalformedURLException, InterruptedException {
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("deviceName", "Android Emulator");
        dc.setCapability("automationName", "UiAutomator2");
        dc.setCapability("platformVersion", "16");
        dc.setCapability("app","C:\\Users\\Arun Kumar Sholaraja\\Downloads\\ApiDemos-debug.apk");

        URL url= URI.create("http://127.0.0.1:4723/").toURL();
//        URL url= URI.create("http://192.168.225.230:4723/").toURL();

        AndroidDriver driver=new AndroidDriver(url,dc);
        Thread.sleep(3000);
        System.out.println("Application Installed Successfully");
        driver.quit();

    }
}

