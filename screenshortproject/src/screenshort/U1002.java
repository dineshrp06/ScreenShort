package screenshort;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class U1002 {
	
	WebDriver driver = new ChromeDriver();
	
	public void T1003() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		WebElement signup = driver.findElement(By.xpath("//a[@class='signupanchor showSignup']"));
		signup.click();
		
		//locate month drop drown
		WebElement monthDropdown = driver.findElement(By.xpath("//select[@name='month']"));
		
		Select selectmonth = new Select(monthDropdown);
		
		List<WebElement> allmonths = selectmonth.getOptions();
		System.out.println("Total month drop down:"+allmonths.size());
		System.out.println("-------------Full month list--------------");
		for (WebElement fullmonth : allmonths) {
		
			System.out.println(fullmonth.getText());
			
		}
		
		//odd months check(1,3,5,7,9,11)
	//	int[]oddmonth = {1,3,5,7,9,11};
		//for(int i:oddmonth) {
			//String months = allmonths.get(i-1).getText();
			//System.out.println(months);
		
	//}
		//even months check(2,4,6,8,10,12)
		int[]evenmonth = {2,4,6,8,10,12};
		for(int i:evenmonth) {
			String even = allmonths.get(i-1).getText();
			System.out.println(even);
		}
		
	}

	public static void main(String[] args) {
	
		U1002 u = new U1002();
		u.T1003();

	}

}
