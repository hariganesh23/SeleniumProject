package demo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import SeleniumBase.SeleniumBase;

public class InputTest {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver chromeDriver = new ChromeDriver();
		

		chromeDriver.get("https://letcode.in");
		
		chromeDriver.manage().window().maximize();

		WebElement workspace = chromeDriver.findElement(By.xpath("//a[contains(text(),\"Work-Space\")]"));

		workspace.click();

		WebElement inputActions = chromeDriver.findElement(By.xpath("//a[contains(text(),'Edit')]"));
		inputActions.click();

		WebElement inputName = chromeDriver.findElement(By.id("fullName"));
		WebElement appendInput = chromeDriver.findElement(By.id("join"));
		WebElement inputFieldValue = chromeDriver.findElement(By.id("getMe"));
		WebElement clearField = chromeDriver.findElement(By.id("clearMe"));
		WebElement noEdit = chromeDriver.findElement(By.id("noEdit"));
		WebElement readOnly = chromeDriver.findElement(By.id("dontwrite"));

		inputName.sendKeys("Hari Ganesh Rajavel");
		appendInput.sendKeys(" How Are you? ");
		String fieldValue = inputFieldValue.getAttribute("value");
		System.out.println("Print value " + fieldValue);
		clearField.clear();
		System.out.println("Is Enabled? " + noEdit.isEnabled());

		readOnly.getAttribute("readonly");
		System.out.println("Is Read only? " + readOnly.getAttribute("readonly"));
		
		
		

		chromeDriver.quit();

	}

}
