package screenshort;

import java.util.Iterator;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	
	WebDriver driver = new ChromeDriver();
	
	public void T1008() {
		
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		
		//locate Country drop down
		WebElement CountryDropdown = driver.findElement(By.id("country-list"));
		
		//create select object
		
		Select select = new Select(CountryDropdown);
		//step 1: select "United states"
		select.selectByVisibleText("United States");
		
		//step 2 : select "India"
		select.selectByVisibleText("Iceland");
		
		//step 3: Verify India is selected
		String selectcountry = select.getFirstSelectedOption().getText();
		if (selectcountry.equals("India")) {
			
			System.out.println("Test Passed: India is selected correctly");
			
		} else {
			
			System.out.println("Test failed: selected countyry is "+selectcountry);

		}
	}
	
	public void T1009() {
		
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/apitestingtraininginchennaiomr");
		
		//locate Country drop down
		WebElement CountryDrop= driver.findElement(By.id("country-list"));
		
		Select select1 = new Select(CountryDrop);
		select1.selectByVisibleText("Iceland");
		
		//get all the options
		List<WebElement> options = select1.getOptions();
		
		//find  and select first country whose value in contains "IN"
		for (WebElement option : options) {
			@Nullable
			String value = option.getAttribute("value");
			if(value!=null && value.contains("IN")) {
				select1.selectByValue(value);
				break;
			}
			
		}
		//verify selected option
		
		String selectedcountry = select1.getFirstSelectedOption().getText();
		if (selectedcountry.startsWith("In") || selectedcountry.startsWith("IN")){
			
			System.out.println("Test Passed: selected Country is "+selectedcountry);
			
		} else {
			
			System.out.println("Test Failed: selected country is "+selectedcountry);

		}
		
	}

	public static void main(String[] args) {
		
		DropDown d = new DropDown();
		//d.T1008();
		d.T1009();
	

	}

}
