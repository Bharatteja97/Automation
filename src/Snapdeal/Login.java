package Snapdeal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Login {

	public static void main(String[] args) {
	WebDriver driver =new EdgeDriver();
	driver.get("https://www.snapdeal.com/");
	driver.manage().window().maximize();
	 
	//doing login
	driver.findElement(By.xpath("//*[@id=\"sdHeader\"]/div[4]/div[2]/div/div[3]/div[3]/div/span[1]")).click();
	
	driver.findElement(By.xpath("//*[@id=\"sdHeader\"]/div[4]/div[2]/div/div[3]/div[3]/div/div/div[2]/div[1]")).click();
	driver.findElement(By.xpath("//*[@id=\"login-register-modal\"]/div/div[6]/div")).click();

	
	//insert email
 //driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div/button/span")).click();  
	driver.findElement(By.xpath("//*[@id=\"inputValEnter\"]")).sendKeys("shoes for men");
	/*driver.findElement(By.xpath("//*[@id=\"checkUser\"]")).click();
	driver.findElement(By.id("j_number")).sendKeys("9704283625");*/
	
	//driver.findElement(By.xpath("//*[@id=\"sdHeader\"]/div[4]/div[2]/div/div[2]/button/span")).click();

	}

}
