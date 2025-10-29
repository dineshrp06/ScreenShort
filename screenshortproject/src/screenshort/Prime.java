package screenshort;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Prime {
	
	WebDriver driver = new ChromeDriver();
	
	public void T1005() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		WebElement signup = driver.findElement(By.xpath("//a[@class='signupanchor showSignup']"));
		signup.click();
		WebElement monthDropdown = driver.findElement(By.xpath("//select[@name='month']"));
		Select selectmonth = new Select(monthDropdown);
		//get all the months from drop down
		List<WebElement> allmonths = selectmonth.getOptions();
		System.out.println("list the months");
		for (WebElement listmonth : allmonths) {
			
			System.out.println(listmonth.getText());
			
		}
		
		//prime months check
		List<Integer> primeMonth = Arrays.asList(2,3,7,11);
		for(int i:primeMonth) {
			String monthName = allmonths.get(i-1).getText();
			System.out.println("prime month verfied:"+monthName);
		}
		
		//validate year drop down(1975-2015)
		WebElement yearDrop = driver.findElement(By.xpath("//select[@name='year']"));
		
		Select selectyear = new Select(yearDrop);
		//list all the year
		List<WebElement> allyear = selectyear.getOptions();
		System.out.println("list the year");
		for (WebElement listyear : allyear) {
			
			System.out.println(listyear.getText());
			
		}	
		
	}
	public static void main(String[] args) {
		
		Prime p = new Prime();
		p.T1005();
		
	}
}
