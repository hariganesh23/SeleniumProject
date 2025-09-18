package demo1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import SeleniumBase.SeleniumBase;

public class AlertsTest {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver chromeDriver = new ChromeDriver();
		SeleniumBase base = new SeleniumBase();
		chromeDriver.get("https://letcode.in/alert");
		chromeDriver.manage().window().maximize();

		WebElement simpleAlert= chromeDriver.findElement(By.id("accept"));
		simpleAlert.click();
		
		Alert alert= chromeDriver.switchTo().alert();
		System.out.println("Text - " + alert.getText());
		alert.accept();
		
		chromeDriver.findElement(By.id("confirm")).click();
		System.out.println("Text - " + alert.getText());
		alert.dismiss();
		
	}

}
