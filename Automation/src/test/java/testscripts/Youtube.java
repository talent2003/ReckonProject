package testscripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Youtube {
	
	public static void main(String[] args) throws InterruptedException {
     ChromeDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.get("https://www.youtube.com/");
		Thread.sleep(5000);
		driver.close();
		
	}

}
