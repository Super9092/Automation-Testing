package seleniumExersice1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AutomationProjectOne {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver ();
		// it will open chrome driver 
	   driver.get("https://www.knowledgeware.in/final.html");
	   // it will open respected url 
	   driver.findElement(By.name("name")).sendKeys("Supriya");
	   // it will find username text box and enter in it 
	   Thread.sleep(2000);
	   driver.findElement(By.name("password")).sendKeys("Hinge");
	   // it will find password text box and enter in it
	   Thread.sleep(2000);
	   driver.findElement(By.name("confirmpassword")).sendKeys("Hinge");
	   // it will find confirm password text box and enter in it 
	   Thread.sleep(2000);
	   driver.findElement(By.linkText("LOGIN")).click();
	   // it will find login button and click on  it 
	   Thread.sleep(2000);
	   driver.findElement(By.name("First_Name")).sendKeys("Supriya");
	   // it will find first name text box and enter in it
	   Thread.sleep(2000);
	   driver.findElement(By.name("Last_Name")).sendKeys("Hinge");
	   // it will find last name text box and enter in it
	   Thread.sleep(2000);   
	   WebElement birthday = driver.findElement(By.name("Birthday_day"));
	   Select date = new Select (birthday);
	     date.selectByIndex(2);
	   // it will find date drop down and select respected date 
	     Thread.sleep(2000);
	     WebElement birthmonth = driver.findElement(By.name("Birthday_Month"));
	     Select month = new Select (birthmonth);
	       month.selectByValue("September");
	     // it will find month drop down text box and select respected month
	       Thread.sleep(2000);
	       WebElement birthyear = driver.findElement(By.name("Birthday_Year"));
	       Select year = new Select (birthyear);
	         year.selectByVisibleText("1995");
	       // it will find the year drop down and select respected year 
	         Thread.sleep(2000);
	   driver.findElement(By.name("Email_Id")).sendKeys("supriya@gmail.com");
	   // it will find mail text box and enter in it 
	   Thread.sleep(2000);
	   driver.findElement(By.name("Mobile_Number")).sendKeys("1234567891");
	   // it will find mobile number text box and enter in it 
	   Thread.sleep(2000);
	   List<WebElement>buttons = driver.findElements(By.name("Gender"));
	   for(WebElement button : buttons) {
		   String value = button.getAttribute("value");
		   if (value.equals("Female")) {
			   button.click();
		   }
	   }
	   // it will find gender radio button text box and enter in it
	   Thread.sleep(2000);
	   driver.findElement(By.linkText("NEXT")).click();
	   // it will open the next page
	   Thread.sleep(2000);
	   driver.findElement(By.xpath("//textarea[@name='Address']")).sendKeys("Awasari Bk");
	   // it will find address text box and enter in it 
	   Thread.sleep(2000);
	   driver.findElement(By.cssSelector(" input[name='City']")).sendKeys("Pune");
	   // it will find city text box and enter in it 
	   Thread.sleep(2000);
	   driver.findElement(By.name("Pin_Code")).sendKeys("412406");
	   // it will find pin code text box and enter in it 
	   Thread.sleep(2000);
	   driver.findElement(By.name("State")).sendKeys("Maharashtra");
	   // it will find first name text box and enter in it 
	   Thread.sleep(2000);
	    WebElement country =driver.findElement(By.name("Country"));
	     Select myCountry = new Select (country);
	     myCountry.selectByValue("IN");
	   // it will find country drop down and select respected country 
	     Thread.sleep(2000);
	   driver.findElement(By.linkText("NEXT")).click();
	   // it will open next page
	   Thread.sleep(2000);
	 List <WebElement> checkboxes =  driver.findElements(By.xpath("//input[@type='checkbox']"));
	   // it will click on the other check box 
	for (WebElement checkbox : checkboxes) {
		//String value = checkbox.getAttribute("value");
		//if (value.equals("Drawing")|| value.equals("Singing")) {
		checkbox.click();
	}
		//}
	   // it will find other text box and enter in it 
	  driver.findElement(By.name("Other_Hobby")).sendKeys("art making");
	driver.findElement(By.linkText("NEXT")).click();
	   // it will open next page  
	   
	}
}
