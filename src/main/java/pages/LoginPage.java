package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver; //“This LoginPage class will need a browser controller to work.”
	
	public LoginPage(WebDriver driver) {
		this.driver = driver; // “Store the browser driver inside this LoginPage object.”
		PageFactory.initElements(driver,this); //“Find all web elements written in this class and connect them to the browser.”
	}
	
	@FindBy(xpath = "//*[contains (text(), 'Login/Signup')]")
	WebElement loginButton;

	@FindBy(id = "id_username")
	WebElement userIdField;

	@FindBy(id = "password")
	WebElement passwordField;

	@FindBy(xpath = "//*[@id='loginBtn']")
	WebElement loginNowBtn;
	
	public void loginWebsite() throws InterruptedException {

		loginButton.click();
		userIdField.sendKeys("emonmbs@gmail.com");
		passwordField.sendKeys("AllahVorosha");
		Thread.sleep(5000);
		loginNowBtn.click();
		Thread.sleep(5000);
	}
}
