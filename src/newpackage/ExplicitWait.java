package newpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com");
		Thread.sleep(Duration.ofSeconds(1));
		
		WebElement navbar_login, uname_box, pwd_box, login_button;
		
		navbar_login = driver.findElement(By.id("login2"));
		navbar_login.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//Thread.sleep(Duration.ofSeconds(1));
		
		uname_box = wait.until(ExpectedConditions.elementToBeClickable((By.id("loginusername"))));
		uname_box.sendKeys("testmorning");
		
		pwd_box = driver.findElement(By.id("loginpassword"));
		pwd_box.sendKeys("test123");
		Thread.sleep(Duration.ofSeconds(1));
		
		login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		
		//*[@id="logInModal"]/div/div/div[3]/button[2]
		//*[@id="logInModal"]/div/div/div[3]/button[2]
		
		//driver.quit();

	}
}
