import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumRunningHeadlessMode {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello and welcome!");
        ChromeOptions co = new ChromeOptions();
        co.addArguments("--headless");
        WebDriver driver = WebDriverManager.chromedriver().capabilities(co).create();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
        Thread.sleep(3000);
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getTitle());
        driver.quit();
    }
}

