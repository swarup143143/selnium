package selnium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver =new ChromeDriver();
driver.get("https://www.saucedemo.com/");
  driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
  driver.findElement(By.id("password")).sendKeys("secret_sauce");
  driver.findElement(By.name("login-button")).submit();
	}

	}


