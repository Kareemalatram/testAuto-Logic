package package1;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;


public class FirstClass {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.Edge.driver", "C:\\Program Files\\my new driver edge\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("http://127.0.0.1:5500/index.html");
		
		
//		Date currentDate = new Date();
//		
//		String TheActualDate = currentDate.toString().replace(":", "-");
//		
//		System.out.println(currentDate);
//		
//		TakesScreenshot src = ((TakesScreenshot) driver);
//		
//		File SrcFile = src.getScreenshotAs((OutputType.FILE));
//		
//		File Dest = new File(".//Pictures/"+TheActualDate+".png");
//		
//		FileUtils.copyFile(SrcFile , Dest);
		
		
		
		
		
		
		// I NEED TO REMOVE THREE ITEMS -------------------
		
		List<WebElement> thestudents = driver.findElements(By.tagName("option"));
		
		int theTotalNumberOfStud = thestudents.size();
		
		System.out.println(theTotalNumberOfStud+  "this is the orginal number");
		
		int HowManyItems = 1;
		
		System.out.println(HowManyItems+  "this is the number i have removed");

		
		for(int i = 0;  i < HowManyItems; i++) {
		    driver.findElement(By.xpath("/html/body/button")).click();
		 
		}
		
		List <WebElement> thestudentsAfterRemove = driver.findElements(By.tagName("option"));
		
		int ActualNumber = thestudentsAfterRemove.size();
		
		System.out.println("this is the new actual number" +ActualNumber);

		
		int expectedItems = theTotalNumberOfStud - HowManyItems;
		
		System.out.println(expectedItems +  "this is the number i have expected");
		
		Assert.assertEquals(ActualNumber, expectedItems);
		

	
		
	}

}
