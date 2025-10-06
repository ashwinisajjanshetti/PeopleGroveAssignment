package testcases;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment2 {
	WebDriver driver;
	@Test
	public void secondassement() throws InterruptedException
	{
		String browserName = System.getProperty("Browser", "Chrome");
		WebDriver driver=null;
		if(browserName.contains("Chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(browserName.contains("Edge"))
		{
			   WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://basecopy5.staging.pg-test.com/");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("ashwinisajjanshetti@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Automation@123");
		WebElement loginbtn=driver.findElement(By.xpath("//span[text()='Login']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", loginbtn);
		Thread.sleep(3000);
		WebElement carrer=driver.findElement(By.xpath("//div[@class='navListEl']//button[text()='Career']"));
		Actions ac=new Actions(driver);
		ac.moveToElement(carrer).perform();
		Thread.sleep(3000);
		WebElement carrerpath=driver.findElement(By.xpath("//p[text()='Career Paths']"));
		carrerpath.click();
		Thread.sleep(3000);
		WebElement cancelpop=driver.findElement(By.xpath("//button[text()='Cancel']"));
		cancelpop.click();
		Thread.sleep(3000);

		int[] optionIndices = {2, 5, 6};
		// Collection to store clicked career names
		Collection<String> clickedCareers = new ArrayList<>();

		// Loop through each option
		for (int index : optionIndices) {
			WebElement option = driver.findElement(By.xpath(
					"(//div[contains(@aria-label,'Inspiration for')]//div[contains(@class,'careerCardV2Wrapper')]//a)[" + index + "]"
					)); 
			// Get career name and store in collection
			String careerName = option.getText();
			clickedCareers.add(careerName);

			// Scroll into view and click
			js.executeScript("arguments[0].scrollIntoView(true);", option);
			option.click();
			Thread.sleep(2000); 
			// Navigate back
			driver.navigate().back();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//*[name()='svg' and contains(@data-src,'pg-cross-o.svg')]//*[name()='path' and @stroke-linejoin='round']")).click();
			Thread.sleep(3000);
		}
		// Print all clicked careers
		System.out.println("First List All clicked careers: " + clickedCareers);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().refresh();

		//verify all options is in revere order
		WebElement viewcarrer=driver.findElement(By.xpath("//div[@class='recommended-careers__header']"));
		js.executeScript("arguments[0].scrollIntoView();", viewcarrer);
		
		//All carrier stored in allcarrier variable
		List<WebElement>allcarrier=driver.findElements(By.xpath("//div[@class='careerCardV2Wrapper__cg_VH']//a"));
		
		// Verify reverse order
        List<String> reversedClickedCareers = new ArrayList<>(clickedCareers);
        Collections.reverse(reversedClickedCareers);
        
     // Extract displayed careers into a list
        List<String> displayedCareers = new ArrayList<>();
        for (int i = 0; i < 3; i++) { 
            String eachoption = allcarrier.get(i).getText();
            displayedCareers.add(eachoption);
            System.out.println("Second List All clicked careers: " + eachoption);
        }
        
     // Compare reversed clicked list with displayed careers
        if (reversedClickedCareers.equals(displayedCareers)) {
            System.out.println("SUCCESS: The list is displayed in reverse order.");
        } else {
            System.out.println("FAILURE: The list is NOT in reverse order.");
         
        }
   driver.quit();
	}
}
