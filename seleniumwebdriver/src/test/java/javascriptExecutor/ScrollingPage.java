
package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        System.out.println(driver.getTitle());

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll down by 3000 pixels
//        js.executeScript("window.scrollBy(0,3000)");

        // Print current vertical scroll position
//        System.out.println(js.executeScript("return window.pageYOffset;"));
        
//        WebElement ele = driver.findElement(By.xpath("//h2[normalize-space()='Upload Files']"));
//        js.executeScript("arguments[0].scrollIntoView();", ele);
//        
//        System.out.println(js.executeScript("return window.pageYOffset;"));
        
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;"));
        

        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;"));
    }
}
