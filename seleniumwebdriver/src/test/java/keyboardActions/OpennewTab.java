package keyboardActions;



import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpennewTab {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.selenium.dev/");

        System.out.println("Title: " + driver.getTitle());

        Actions act = new Actions(driver);

        // 1. Open link in a new tab using CTRL + Click
        WebElement link = driver.findElement(By.linkText("Downloads"));

        act.keyDown(Keys.CONTROL)
           .click(link)
           .keyUp(Keys.CONTROL)
           .perform();

        // Switch to the newly opened tab
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tabs.get(1));

        System.out.println("New Tab Title: " + driver.getTitle());

        // 2. Open a new tab using CTRL + T
        act.keyDown(Keys.CONTROL)
           .sendKeys("t")
           .keyUp(Keys.CONTROL)
           .perform();

        // Switch to the new tab
        tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        driver.get("https://www.google.com");

        System.out.println("Second Tab Title: " + driver.getTitle());

        driver.get("https://www.amazon.in");


    }
}

