package frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/frames");

        // Switch to iframe using ID
        driver.switchTo().frame("frame1");

        // Find element inside iframe
        WebElement heading = driver.findElement(By.id("sampleHeading"));

        System.out.println("Heading: " + heading.getText());

        // Come back to main webpage
        System.out.println(driver.switchTo().defaultContent());


    }
}
