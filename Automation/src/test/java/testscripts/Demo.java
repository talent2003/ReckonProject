package testscripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demo {
	
public static void main(String[] args) throws InterruptedException {
  ChromeDriver driver=new ChromeDriver();
  Thread.sleep(5000);
  driver.close();
  
}
}
