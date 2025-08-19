package testscripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
	     String url = driver.getCurrentUrl();
	     System.out.println(url);
	   Thread.sleep(3000);
	   driver.close();
	     
	}

}
