package webelement_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/");
		Thread.sleep(1000);
		
//		WebElement(I):
//			1. clear()
//			2. click()
//			3. findElement(By)
//			4. findElements(By)
//			<>5. getAccessibleName()
//			<>6. getAriaRole()
//			7. getAttribute(String)
//			8. getCssValue(String)
//			<>9. getDomAttribute(String)
//			<>10. getDomProperty(String)
//			11. getLocation()
//			12. getRect()
//			<>13. getShadowRoot()
//			14. getSize()
//			15. getTagName()
//			16. getText()
//			17. isDisplayed()
//			18. isEnabled()
//			19. isSelected()
//			20. sendKeys(CharSequence...)
//			21. submit()
		
//			<> are not discussed.
		
		System.out.println(driver.findElement(By.linkText("New User Register Here")).getAttribute("href"));
		
		System.out.println(driver.findElement(By.linkText("New User Register Here")).isDisplayed());

		System.out.println(driver.findElement(By.linkText("New User Register Here")).isSelected());

		System.out.println(driver.findElement(By.linkText("New User Register Here")).isEnabled());

		driver.findElement(By.id("username")).sendKeys("kjdnsf");
		
		driver.findElement(By.id("password")).sendKeys("9384893");

		Thread.sleep(3000);
		
		driver.quit();
	}
}
