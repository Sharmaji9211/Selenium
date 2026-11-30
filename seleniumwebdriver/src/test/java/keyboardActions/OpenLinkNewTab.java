
package keyboardActions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenLinkNewTab {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Open first website
        driver.get("https://www.selenium.dev/");
        System.out.println("Original Window: " + driver.getTitle());

        // 1. Open Google in a new TAB
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.google.com");

        System.out.println("New Tab: " + driver.getTitle());

        // 2. Open Amazon in a new WINDOW
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.amazon.in");

        System.out.println("New Window: " + driver.getTitle());

    }
}
