package launchBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowser2 {
	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver().manage().window().maximize();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://adactinhotelapp.com/");
//		driver.close();
//		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.quit();
	}
}
