
package screenshort;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshort {

    public static void main(String[] args) throws IOException {

        ChromeDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        System.out.println(driver.getTitle());

        // 1. FULL PAGE SCREENSHOT
        // Captures the visible browser viewport.
        TakesScreenshot ts = driver;

        /*
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        File targetFile = new File(
            System.getProperty("user.dir") + "\\screenshots\\fullpage.png"
        );

        targetFile.getParentFile().mkdirs();
        sourceFile.renameTo(targetFile);
        */


        // 2. SPECIFIC AREA SCREENSHOT
        // Captures a specific section of the webpage.
        /*
        WebElement specificSS = driver.findElement(
            By.xpath("//div[@id='HTML1']")
        );

        File sourceFile = specificSS.getScreenshotAs(OutputType.FILE);

        File targetFile = new File(
            System.getProperty("user.dir") + "\\screenshots\\Specificpage.png"
        );

        targetFile.getParentFile().mkdirs();
        sourceFile.renameTo(targetFile);
        */


        // 3. WEB ELEMENT SCREENSHOT
        // Captures only a particular web element (Header).
        WebElement header = driver.findElement(
            By.xpath("//div[@id='header-inner']")
        );

        File sourceFile = header.getScreenshotAs(OutputType.FILE);

        File targetFile = new File(
            System.getProperty("user.dir") + "\\screenshots\\Headerpage.png"
        );

        targetFile.getParentFile().mkdirs();
        sourceFile.renameTo(targetFile);

        driver.quit();
    }
}
