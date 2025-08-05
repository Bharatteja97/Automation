package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown1 {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver =new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		Select dropdown= new Select(driver.findElement(By.name("title")));
		 
		//index
		dropdown.selectByIndex(5);
		//value
		dropdown.selectByValue("Father");
//		visible text
		dropdown.selectByVisibleText("Lord");
		 
		driver.findElement(By.name("firstname")).sendKeys("Satya");
		  
		driver.findElement(By.name("lastname")).sendKeys("Siri");
		
		driver.findElement(By.name("phone")).sendKeys("9704283625");
		
	Select dropdown1= new Select(driver.findElement(By.name("year")));
	dropdown1.selectByValue("1947");
	Select dropdown2= new Select(driver.findElement(By.name("month")));
	dropdown2.selectByValue("8");
	Select dropdown3= new Select(driver.findElement(By.name("date")));
	dropdown3.selectByValue("5");
	
		driver.findElement(By.id("licencetype_t")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("licencetype_f")).click();
		Thread.sleep(3000);
		Select dropdown4= new Select(driver.findElement(By.name("licenceperiod")));
		dropdown4.selectByValue("70");
		Select dropdown5= new Select(driver.findElement(By.name("occupation")));
		dropdown5.selectByValue("8");
		driver.findElement(By.id("user_address_attributes_street")).sendKeys("1-3-176 Kavdiguda tallibasti ");
		
		driver.findElement(By.id("user_address_attributes_city")).sendKeys("hyderabad");
		driver.findElement(By.id("user_address_attributes_county")).sendKeys("INDIA");
		driver.findElement(By.id("user_address_attributes_postcode")).sendKeys("500080");
		driver.findElement(By.name("email")).sendKeys("bharat12@gmai.com");
		driver.findElement(By.name("password")).sendKeys("bharat");
		driver.findElement(By.name("c_password")).sendKeys("bharat");
	
		
		driver.findElement(By.name("submit")).click();
		driver.findElement(By.name("email")).sendKeys("bharat12@gmai.com");
		driver.findElement(By.name("password")).sendKeys("bharat");
		driver.findElement(By.name("submit")).click();
		driver.findElement(By.name("reset")).click();
		}

}
