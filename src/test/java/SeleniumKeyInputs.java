
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SeleniumKeyInputs {
    public static void main(String args[]) throws InterruptedException {
        System.out.println("Welcome Arun to Java");
        String url = "https://testautomationpractice.blogspot.com/";

        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.manage().window().maximize();

        driver.get(url);
        Thread.sleep(3000);
        driver.findElement(By.id("name")).sendKeys("The Arun");
        driver.findElement(By.id("phone")).sendKeys("3415123");
        Thread.sleep(4000);

        driver.quit();
    }
}

