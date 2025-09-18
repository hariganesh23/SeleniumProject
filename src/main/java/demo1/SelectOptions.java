package demo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import SeleniumBase.SeleniumBase;

public class SelectOptions {
	public static void main(String[] args) {
	System.setProperty("Webdriver.chrome.driver", "./drivers/chromedriver.exe");
	ChromeDriver chromeDriver = new ChromeDriver();
	SeleniumBase base = new SeleniumBase();
	chromeDriver.get("https://letcode.in/dropdowns");
	chromeDriver.manage().window().maximize();

	
	WebElement fruitElement = chromeDriver.findElement(By.id("fruits"));
	Select fruitOption = new Select(fruitElement);
	
	System.out.println("fruitOption " + fruitElement.getText());
	
	fruitOption.selectByVisibleText("Banana");
	WebElement fruitEle = fruitOption.getFirstSelectedOption();
	String text=fruitEle.getText();
	
	System.out.println("text " + text);
	
//	base.selectOption(fruitElement, "Banana");

	}
}
