package demo1;

import java.io.Console;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.chrome.ChromeDriver;

import SeleniumBase.SeleniumBase;

public class TableTest {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "./drivers/chromedriver.exe");
		ChromeDriver chromeDriver = new ChromeDriver();
		SeleniumBase base = new SeleniumBase();
		chromeDriver.get("https://letcode.in/table");
		chromeDriver.manage().window().maximize();

		WebElement tableElement=chromeDriver.findElement(By.xpath("//table[@id='simpletable']//tbody"));
		List<WebElement> rows = tableElement.findElements(By.tagName("tr"));
		for (int i = 0; i < rows.size(); i++) {
			System.out.println(rows.get(i).getText());

			List<WebElement> col = rows.get(i).findElements(By.tagName("td"));
			WebElement testData = col.get(1);
			WebElement targetElement = chromeDriver.findElement(By.xpath("//table[@id='simpletable']"));
			if(testData.getText().equals("Raj")) {
				System.out.println("in if");
				 // Scroll to the element
	            ((JavascriptExecutor) chromeDriver).executeScript("arguments[0].scrollIntoView(true);", targetElement);
				col.get(3).findElement(By.tagName("input")).click();
				break;
			}
		}
	}

}
