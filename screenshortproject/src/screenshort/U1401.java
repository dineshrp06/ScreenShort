package screenshort;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class U1401 {
	
	WebDriver driver = new ChromeDriver();
	
	public void T1401() throws IOException {
		
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		
		TakesScreenshot tk = (TakesScreenshot)driver;
		File screenshotAs = tk.getScreenshotAs(OutputType.FILE);
		System.out.println(screenshotAs);
		
		File file = new File("C:\\Users\\Administrator\\OneDrive\\Pictures\\dinesh.png");
		FileUtils.copyFile(screenshotAs, file);
		
		
	}

	public static void main(String[] args) throws IOException {
		
		 U1401 u = new  U1401();
		 u.T1401();
		

	}

}
