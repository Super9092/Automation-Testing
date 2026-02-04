package seleniumExersice1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationProjectTwo {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.knowledgeware.in/Automation/alerts.html");
		
		WebElement alert1 = driver.findElement(By.xpath("//button[@onclick='alertfxn()']"));
	 
		alert1.click();
		 
		Alert alert = driver.switchTo().alert();
		 
		Thread.sleep(2000);
		alert.accept();
		
	
			WebElement alert2 = driver.findElement(By.xpath("//button[@onclick='alertfive()']"));
			
			alert2.click();
			
			Thread.sleep(6000);
			alert = driver.switchTo().alert();
		
			Thread.sleep(2000);
			alert.accept();
			
			
					WebElement alert3 = driver.findElement(By.xpath("//button[@onclick='confirmbtn()']"));
				 
					alert3.click();
					 
					Thread.sleep(3000);
					alert = driver.switchTo().alert();
					 
					Thread.sleep(2000);
					alert.dismiss();
					String text = driver.findElement(By.id("print")).getText();
					System.out.println(text);
					
					
					WebElement alert4 = driver.findElement(By.xpath("//button[@onclick='confirmbtn()']"));
					 
					alert4.click();
					
					Thread.sleep(3000);
					alert = driver.switchTo().alert();
					
					Thread.sleep(2000);
					alert.accept();
					String text2 = driver.findElement(By.id("print")).getText();
					System.out.println(text2);
					
					
					WebElement alert5 = driver.findElement(By.xpath("//button[@onclick='promptbtn()']"));
					
					alert5.click();
					
					Thread.sleep(3000);
					alert = driver.switchTo().alert();
					 
					Thread.sleep(2000);
					 
					alert.sendKeys("prathamesh");
					alert.accept();
					String text3 = driver.findElement(By.id("printout")).getText();
					System.out.println(text3);
	 	     
				
					WebElement alert6 = driver.findElement(By.xpath("//button[@onclick='promptbtn()']"));
					 
					alert6.click();
					
					Thread.sleep(3000);
					alert = driver.switchTo().alert();
					
					String text5= alert.getText();
					System.out.println(text5);
					Thread.sleep(2000);
					 
					alert.sendKeys("Qatar");
					alert.dismiss();
					String text4 = driver.findElement(By.id("printout")).getText();
					System.out.println(text4);
	} 	
		
}
