package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FacebookLaunchDropDown{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(2000);
		
		Select selectDay = new Select(driver.findElement(By.id("day")));
		selectDay.selectByValue("10");
		
		Select selectMonth = new Select(driver.findElement(By.id("month")));
		selectMonth.selectByValue("1");
		
		Select selectYear = new Select(driver.findElement(By.id("year")));
		selectYear.selectByValue("1998");

		Thread.sleep(2000);

		
		
		driver.quit();
	}

}
