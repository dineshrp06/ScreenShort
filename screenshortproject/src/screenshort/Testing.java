package screenshort;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Testing {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		WebElement first_name = driver.findElement(By.id("first_name"));
		first_name.sendKeys("dinesh");
		WebElement Last_name = driver.findElement(By.id("last_name"));
		Last_name.sendKeys("kumar");
		WebElement address = driver.findElement(By.xpath("//textarea[@class='form-control address']"));
		address.sendKeys("cuddalore");
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("dineshrp06@gmail");
		WebElement phone = driver.findElement(By.id("phone"));
		phone.sendKeys("9003697318");
		WebElement male = driver.findElement(By.id("male"));
		male.click();
		WebElement hobbies = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
		hobbies.click();
	    WebElement country = driver.findElement(By.id("country-list"));
		Select state = new Select(country);
		state.selectByIndex(10);
	
	
	}

}
