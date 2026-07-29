package day2_29_07_2026;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;

public class Login {
    public static void main(String[] args) throws InterruptedException{
        System.out.println("Login class executed successfully.");
        ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        WebDriver driver = new ChromeDriver(options);

        String URL2 = "https://mosespushpa.github.io/mty2";
        driver.get(URL2);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//h5[contains(text(), 'Sign-Up')]")).click();
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 400)");

    }
}
