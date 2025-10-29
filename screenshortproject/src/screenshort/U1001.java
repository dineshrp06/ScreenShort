package screenshort;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class U1001 {
	
	WebDriver driver = new ChromeDriver();
	
	public void T1001() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		WebElement signup = driver.findElement(By.xpath("//a[@class='signupanchor showSignup']"));
		signup.click();
		
		//drop down
		WebElement day = driver.findElement(By.xpath("//select[@name='day']"));
		Select selectDay = new Select(day);
		selectDay.selectByIndex(3);
		
		WebElement month = driver.findElement(By.xpath("//select[@name='month']"));
		Select selectmonth = new Select(month);
		selectmonth.selectByIndex(4);
		
		WebElement year = driver.findElement(By.xpath("//select[@name='year']"));
		Select selectyear = new Select(year);
		selectyear.selectByVisibleText("1990");
	}
	
	public void T1002() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		WebElement signup = driver.findElement(By.xpath("//a[@class='signupanchor showSignup']"));
		signup.click();
		
		//Month drop down
		WebElement monthDropdown = driver.findElement(By.xpath("//select[@name='month']"));
		 Select select = new Select(monthDropdown);
		 
		 //get all options
		 List<WebElement> allmonth = select.getOptions();
		
		 // verify list 
		 int size = allmonth.size();
		 System.out.println("total months available:"+size);
		 
		 if (size == 12) {
			 System.out.println("Dropdown contains 12 months");
			
		} else {
			
			System.out.println("Dropdow does not conatins 12 months");

		}
		 //print all months using loop
		 
		 for(int i=0;i<allmonth.size();i++) {
			 String monthName = allmonth.get(i).getText();
			 System.out.println((i+1)+""+monthName);
			 
		 }
		
	}

	public static void main(String[] args) {
		
		U1001 u = new U1001();
		//u.T1001();
		u.T1002();


	}

}
