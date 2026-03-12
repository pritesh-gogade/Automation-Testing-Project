package SeleniumPackages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GreenKartClass {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Pritesh\\eclipse-workspace\\Selenium\\ChromePath\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(2000);	
		driver.findElement(By.xpath("(//button[@type=\"button\"])[5]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[@type=\"button\"])[3]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[@type=\"button\"])[7]")).click();
		
		driver.findElement(By.xpath("//img[@alt=\"Cart\"]")).click();
		
		driver.findElement(By.xpath("(//button[@type=\"button\"])[1]")).click();
		
		/*driver.findElement(By.xpath("//input[@class=\"promoCode\"]")).sendKeys("FLAT50");
		
		driver.findElement(By.xpath("//button[@class=\"promoBtn\"]")).click();*/
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()=\"Place Order\"]")).click();
		
		Select country = new Select(driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div/div/select")));
		country.selectByVisibleText("India");
		
		driver.findElement(By.xpath("//input[@type=\"checkbox\"]")).click();
		
		driver.findElement(By.xpath("//button[text()=\"Proceed\"]")).click();
		
		driver.navigate().refresh();
		
		driver.close();

	}

}
