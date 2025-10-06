package testcases;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment1 {
	WebDriver driver;
	@Test
	public void firstassement() throws InterruptedException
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
		Thread.sleep(6000);
		WebElement clicksoftware=driver.findElement(By.xpath("//div[text()='Software Developer']"));
		js.executeScript("arguments[0].scrollIntoView();", clicksoftware);
		js.executeScript("arguments[0].click();", clicksoftware);
		Thread.sleep(2000);

		//		click on message
		String msg="I am software tester";
		try {

			WebElement messagebtn=driver.findElement(By.xpath("(//button[@type='button'][text()='Message'])[1]"));
			js.executeScript("arguments[0].click();", messagebtn);
			Thread.sleep(2000);
			//send message to message inputbox
			WebElement messageinputbox=driver.findElement(By.xpath("//div[@id='undefined']"));
			js.executeScript("arguments[0].scrollIntoView();", messageinputbox);
			Thread.sleep(2000);
			//messageinputbox.sendKeys(msg);
			Thread.sleep(2000);
			System.out.println("Message button not found, trying to click Go to Inbox...");
		}

		catch(Exception e){
			WebElement scrollableelement = driver.findElement(By.xpath("//div[@class='job-detail-body']"));
            js.executeScript("arguments[0].scrollIntoView();", scrollableelement);
			WebElement gotoinbox=driver.findElement(By.xpath("(//button[text()='Go to Inbox'])[1]"));
			//js.executeScript("arguments[0].scrollIntoView();",scrollableelement);
			((JavascriptExecutor) driver).executeScript(
				    "arguments[0].scrollIntoView({block: 'nearest', inline: 'nearest'});", gotoinbox
				);
			Thread.sleep(1000);
			js.executeScript("arguments[0].scrollIntoView();",gotoinbox);
			js.executeScript("arguments[0].click();", gotoinbox);
			Thread.sleep(1000);
			System.out.println("Message button not found, navigated directly to Inbox.");
			//driver.navigate().back();
		}

		//verify inbox tab is highlighted
		WebElement inboxbtn=driver.findElement(By.xpath("//button[text()='Inbox']"));
		boolean status=inboxbtn.isDisplayed();
		System.out.println("Inbox Highlighted status:"+status);
		Thread.sleep(2000);

		// verify message is displayed as expected

		String messagetyped=driver.findElement(By.xpath("//div[@class='rich-text ql-editor']/p")).getText();
		System.out.println("Message:"+messagetyped);
		Assert.assertEquals(msg, messagetyped);
		Thread.sleep(2000);
		driver.navigate().back();
		driver.findElement(By.xpath("//button[text()='Explore Other Opportunities']")).click();

		//get title and two users
		WebElement softwaretitle=driver.findElement(By.xpath("//div[text()='Software Developer']"));

		String jobtitle=softwaretitle.getText();
		System.out.println("First Job Title is:"+jobtitle);
		Thread.sleep(2000);
		
		List<String>ids=new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(ids.get(1));

		Thread.sleep(2000);
		int usersize=driver.findElements(By.xpath("(//div[@class='carousel-container'])[1]//div[@class='title']//a")).size();

		WebElement nextarr=driver.findElement(By.xpath("(//button[@aria-label='Next connection'])[1]"));

		for (int i = 1; i <= usersize; i++) {
			WebElement user1 = driver.findElement(By.xpath("((//div[@class='carousel-container'])[1]//div[@class='title']//a)[" + i + "]"));
			System.out.println(user1.getText());
			Thread.sleep(500);
			nextarr.click();
		}
		//printing second job title
		
		js.executeScript("window.scrollBy(0,500);");
		WebElement secondjob=driver.findElement(By.xpath("//div[@aria-label='Job Software Engineer']"));
		int usersize2=driver.findElements(By.xpath("(//div[@class='ant-card-body'])[2]//div[@class='title']//a")).size();
		System.out.println("Second Job Title is:"+secondjob.getText());
		WebElement nextarr1=driver.findElement(By.xpath("(//button[@aria-label='Next connection'])[2]"));
		for (int i = 1; i <= usersize2; i++) {
			WebElement user2 = driver.findElement(By.xpath("((//div[@class='ant-card-body'])[2]//div[@class='title']//a)[" + i + "]"));
			Thread.sleep(500);
			System.out.println(user2.getText());
			Thread.sleep(500);
			nextarr1.click();
		}
		driver.quit();
	}

}
