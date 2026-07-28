package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class GetStarted {
    public static void main(String[] args)  throws InterruptedException{
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        WebDriver driver = new ChromeDriver(options);



        String URL = "https://mosespushpa.github.io/Study-Drive";
        String URL2 = "https://mosespushpa.github.io/mty2";
        driver.get(URL);


        driver.manage().window().maximize();

        Thread.sleep(2000);

        driver.navigate().to(URL2);

        String title = driver.getTitle();

        Thread.sleep(2000);

        driver.navigate().back();

        Thread.sleep(1000);

        driver.navigate().refresh();

        driver.quit();

    }
}