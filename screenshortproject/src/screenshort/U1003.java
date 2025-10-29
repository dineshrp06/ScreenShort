package screenshort;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class U1003 {
	
	WebDriver driver = new ChromeDriver();
	
	public void T1007() {
		
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		//year
		
		WebElement year = driver.findElement(By.id("dob"));
		year.sendKeys("1992");
		Select selectyear = new Select(year);
		String defaultyear = selectyear.getFirstSelectedOption().getText();
		System.out.println("Default year:"+defaultyear);
		//months
		
		WebElement month = driver.findElement(By.id("months"));
		Select selectmonth = new Select(month);
		String defaultmonth = selectmonth.getFirstSelectedOption().getText();
		System.out.println("Default month:"+defaultmonth );
		
		//Day
		WebElement Day = driver.findElement(By.id("days"));
		Select selectday = new Select(Day);
		String defaultday = selectday.getFirstSelectedOption().getText();
		System.out.println("Defaultday:"+defaultday);
		
		if (defaultday.equals("Day")) {
			System.out.println();
			
		} else {

		}
		
		
		if (defaultmonth .equals("month")) {
			
			System.out.println("moth is default is correct");
			
		} else {
			
			System.out.println("month is default is incorrect");

		}
	
		
		if (defaultyear.equals("year")) {
			
			System.out.println("year is default is correct");
			
		} else {
			System.out.println("year is default is incorrect");

		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		U1003 u = new U1003();
		u.T1007();

	}

}
