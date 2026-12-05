
package frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeDemo2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/nestedframes");

        driver.manage().window().maximize();

        // Switch to Parent Frame
        driver.switchTo().frame("frame1");

        // Get parent frame text
        WebElement parentText = driver.findElement(By.tagName("body"));

        System.out.println("Parent Frame: " + parentText.getText());

        // Switch to Child Frame
        driver.switchTo().frame(0);

        // Get child frame text
        String childText = driver.findElement(By.tagName("p")).getText();

        System.out.println("Child Frame: " + childText);

        // Switch back to Parent Frame
        driver.switchTo().parentFrame();

        // Switch back to Main Page
        driver.switchTo().defaultContent();

       
    }
}
