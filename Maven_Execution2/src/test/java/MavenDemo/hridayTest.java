package MavenDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MavenDemoExecutionTest {
	
	@Test
	public void mavendemoexecutiontest()
	{
		Reporter.log("**********<<<<<<<>>>>>>>++++**Hi FROM MAVEN CMD LINE 1 **++++ ***********", true);
		Reporter.log("**********<<<<<<<>>>>>>>++++**Hi FROM hriday **++++ ***********", true);
		
	}

}
