package demo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver chromeDriver = new ChromeDriver();
		chromeDriver.get("https://letcode.in/login");
		chromeDriver.manage().window().maximize();

		String usernameData = "mor_2314";
		String passWordData = "83r5^_";

		WebElement userName = chromeDriver.findElement(By.xpath("//input[@placeholder='Enter Username']"));

		WebElement passWord = chromeDriver.findElement(By.xpath("//input[@type=\"password\"]"));
		
		WebElement loginButton = chromeDriver.findElement(By.xpath("//button[contains(text(),'Login')]"));
		
		
		userName.sendKeys(usernameData);
		passWord.sendKeys(passWordData);
		loginButton.click();
		
		chromeDriver.quit();
		
		

	}

}
