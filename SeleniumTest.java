package selnium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
driver.get("https://www.google.com/");
  driver.findElement(By.name("q")).sendKeys("swarup");
  driver.findElement(By.className("bvUkz")).submit();
	}

}
