package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragandDrop {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();//open the browser
		driver.get("https://testautomationpractice.blogspot.com/");//sending url(link)
		driver.manage().window().maximize();//page doing broad
		
		WebElement drag =driver.findElement(By.xpath("//*[@id=\"draggable\"]/p"));//sending webelement with the function
		WebElement drop =driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		
		Actions act=new Actions(driver);//take object and send actions
		act.dragAndDrop(drag, drop).perform();//
		
		
		

	}

}
