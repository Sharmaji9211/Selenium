
package javascriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
        driver.manage().window().maximize();

        System.out.println(driver.getTitle());

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll down by 3000 pixels
        js.executeScript("window.scrollBy(0,3000)");

        // Print current vertical scroll position
        System.out.println(js.executeScript("return window.pageYOffset;"));

    }
}
