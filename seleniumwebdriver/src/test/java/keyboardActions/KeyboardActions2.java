
package keyboardActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://text-compare.com/");

        WebElement input = driver.findElement(By.id("inputText1"));

        input.sendKeys("Welcome to Selenium");

        Actions act = new Actions(driver);

        // Move cursor to beginning
        act.click(input)
           .keyDown(Keys.CONTROL)
           .sendKeys(Keys.HOME)
           .keyUp(Keys.CONTROL)
           .perform();

        // Press END
        act.sendKeys(Keys.END).perform();

        // Press BACKSPACE
        act.sendKeys(Keys.BACK_SPACE).perform();

        // Press DELETE
        act.sendKeys(Keys.DELETE).perform();

        // Select text using SHIFT + HOME
        act.keyDown(Keys.SHIFT)
           .sendKeys(Keys.HOME)
           .keyUp(Keys.SHIFT)
           .perform();

        // Type new text
        act.sendKeys("Hello Selenium").perform();

        
    }
}
