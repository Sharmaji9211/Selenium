package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFilesDemo {

	public static void main(String[] args) {
		
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        System.out.println(driver.getTitle());
        
//        Single File Upload 
        driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\shiva\\Downloads\\Mr.Shivam_Sharma.pdf");
        String file1 = "C:\\Users\\shiva\\Downloads\\Mr.Shivam_Sharma.pdf";
        String file2 ="C:\\Users\\shiva\\Downloads\\Mr__Shivam_Sharma_CVT.pdf";
        driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1+"\n"+file2);
        
	}

}
