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

public class DragDropUsingW3CActionsapi {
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
        Thread.sleep(2000);

        // Clicking on Drag and Drop
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='Drag and Drop']")).click();
        Thread.sleep(2000);

        WebElement source = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_1"));
        WebElement target = driver.findElement(By.id("io.appium.android.apis:id/drag_dot_2"));

/*   Using TouchAction class but it is deprecated now
        TouchAction action = new TouchAction(driver);
        action.longPress(LongPressOptions().withElement(element(source))).moveTo(element(destination)).release().perform()
                        */

        Point sourceElementCenter = getCenter(source);  //getCenter is a method to get the center position of the Webelement
        Point targetElementCenter = getCenter(target);

        /* PointerInput class to create a sequence of actions
        that move the pointer to the center of the element,
        press down on the element and then release the element
        we are using PointerInput of kind Touch, hence it is PointerInput.Kind.TOUCH, we can also use other types of touch such as mouse, pen etc.
         */
        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");  // We can give anything in place of "finger1".

        //Sequence object, which is a list of actions that will be performed on the device
        Sequence sequence = new Sequence (finger1, 1)

                //move finger to the starting position, Initially the Duration will be of ZERO only
                .addAction (finger1.createPointerMove (Duration.ZERO, PointerInput.Origin.viewport(), sourceElementCenter))
                //finger coming down to contact with screen
                .addAction (finger1.createPointerDown(PointerInput.MouseButton. LEFT.asArg()))
                .addAction(new Pause(finger1, Duration.ofMillis(588)))
                //move finger to the end position
                .addAction(finger1.createPointerMove(Duration.ofMillis(588), PointerInput.Origin.viewport(), targetElementCenter))
                //move the finger up
                .addAction (finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        //perform sequence of actions
        //driver.perform(Collections.singletonList(sequence));
        //
        driver.perform(Arrays.asList(sequence));

        Thread.sleep(3000);
        driver.quit();
    }

    private static Point getCenter(WebElement element)
    {
        //get location of the element
        Point location = element.getLocation();

        //get dimension (height & width of the element)
        Dimension size = element.getSize();

        //center point , width is on X axis and Height is on Y axis. Hence, location.x +size.width/2, location.y+size.height/2

        Point center = new Point(location.x +size.width/2, location.y+size.height/2);
        return center;

    }
}
