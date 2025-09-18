package SeleniumBase;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SeleniumBase {

	ChromeDriver chromeDriver;

	public void type(WebElement element, String text) {
		element.sendKeys(text);

	}

	public void clearAndType(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);

	}
	
	public boolean isEnabled(WebElement element) {
		return element.isEnabled();

	}
	
	public boolean isReadOnly(WebElement element, String attribute) {
		String isRead = element.getAttribute(attribute);
		if(isRead.equals("true")) {
			return true;
		}
		return false;

	}
	
	public void selectOption(WebElement element, String option) {
		Select optionValue = new Select(element);
		optionValue.selectByVisibleText(option);
		
	}




}
