package baseUtil;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;

public class BaseClass {
	
	// 'driver' and 'login_page' are object variables
	public WebDriver driver; // holds browser driver object
	public LoginPage login_page; // holds Login Page Class object
	
	@BeforeMethod
	public void setUp() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\emonm\\eclipse-workspace\\TDD_Framework_Hw_Emon\\Driver\\chromedriver.exe");
		
		driver = new ChromeDriver(); // So,the methods of the 'Webdriver' Interface can control all the methods of the 'ChromeDriver'
		

		driver.manage().window().maximize();

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

		driver.get("https://enthrallit.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//creating an object of the LoginPage class and giving it the browser (driver) so it can work
		login_page = new LoginPage(driver); 
	}
	
	@AfterMethod

	public void tearUp() {

		driver.quit();
	}
	
}
