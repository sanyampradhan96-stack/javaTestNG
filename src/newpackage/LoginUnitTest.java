package newpackage;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class LoginUnitTest {
	WebDriver driver;
	WebElement navbar_login, uname_box, pwd_box, login_button;
	
@BeforeMethod
  public void beforeMethod() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.demoblaze.com");
  }
  

@Test
  public void testlogin() {
	try {
		navbar_login = driver.findElement(By.id("login2"));
		navbar_login.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		uname_box = driver.findElement(By.id("loginusername"));
		uname_box.sendKeys("testmorning");
		
		pwd_box = driver.findElement(By.id("loginpassword"));
		pwd_box.sendKeys("test123");
	
		
		login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		Thread.sleep(Duration.ofSeconds(10));
		String expected_result = "Welcome testmornin";
		String actual_result = driver.findElement(By.id("nameofuser")).getText(); //pulls the text from the locator , nameofuser.
		Assert.assertEquals(actual_result, expected_result, "This is failed because user are not same");
		
		}
		catch (Exception E) {
			System.out.print("There is an exception" + E);
			
		
		
			}
  }


@AfterMethod
  public void afterMethod() {
	driver.quit();
	
  }

}



