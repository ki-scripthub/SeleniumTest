package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//	WebDriver(I)
//		close() : closes current page
//		findElement(By) : used to get the respective element for accessing it 
//		findElements(By) : used to get the number of element for accessing them 
//		get(String) : launches the url
//		getCurrentUrl() : returns the current page url withrespect to driver
//		getPageSource() : returns html sourcecode of current page
//		getTitle() : retunrs name/title of the current page
//		getWindowHandle() : returns driver's window handle of the page
//		getWindowHandles() : returns multiple window handles of the existing pages
//		manage() : 
//			Window(I):
//				fullscreen()
//				getPosition()
//				getSize()
//				maximize()
//				minimize()
//				setPosition(Point)
//				setSize(Dimension)
//		navigate()
//			Navigation(I):	
//				back()
//				forward()
//				refresh()
//				to(String)
//				to(URL)
		
//		quit()
//		switchTo()
		
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/");
		
		driver.findElement(By.linkText("New User Register Here")).click();
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		driver.navigate().forward();
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		Thread.sleep(2000);
		driver.quit();

	}
}
