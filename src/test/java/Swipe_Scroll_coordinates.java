import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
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
import java.util.Collections;

public class Swipe_Scroll_coordinates {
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

        Thread.sleep(3000);
        //Get Screen size
        Dimension size = driver.manage().window().getSize();

        //find the position where you need to touch
        int startX = size.getWidth() / 2;
        int startY = size.getHeight() / 2;

        //find the position where you need to touch
        int endX = startX;
        int endY = (int) (size.getHeight() * 0.25);

        //PointerInput class to create a sequence of actions
        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

        Sequence sequence = new Sequence(finger1, 1)
                // viewport is the screen or window which is visible.
                //  createPointerDown -this is to touch the screen
        // MouseButton.LEFT - this is the action we are going to use it
//                createPointerUp - to release the touch action from the screen
//                createPointerMove - is to move the screen

                .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                        .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                                .addAction(new Pause(finger1, Duration.ofMillis(200)))  //wait for sometime
                                        .addAction(finger1.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(), endX, endY))
                                                .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

//        After creating some sequence of action then need to perform the sequence of action
        driver.perform(Collections.singletonList(sequence));

        Thread.sleep(3000);

        driver.quit();
    }
}
