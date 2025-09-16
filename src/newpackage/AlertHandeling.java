package newpackage;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandeling  {
	public static void main(String[]args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.automationtesting.in/Alerts.html");
	WebElement simp_alert_nav, button1, confirm_nav, button2, prompt_nav, button3;
	
	simp_alert_nav = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a"));
	simp_alert_nav.click();
	
	button1 = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
	button1.click();
	Thread.sleep(Duration.ofSeconds(5));
	driver.switchTo().alert().accept();//In place of this....put [Alert alt = driver.switchTo().alert();] it is only required to put this code once.
										// alt.accept();  we can only put this to accept, dismiss and send keys, for further other steps.
	
	confirm_nav = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
	confirm_nav.click();
	
	button2 = driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button"));
	button2.click();
	Thread.sleep(Duration.ofSeconds(5));
	driver.switchTo().alert().dismiss();
	
	
	prompt_nav = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));
	prompt_nav.click();
	
	button3 = driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));
	button3.click();
	Thread.sleep(Duration.ofSeconds(3));
	
	driver.switchTo().alert().sendKeys("Sanyam Pradhan");
	driver.switchTo().alert().accept();
	
	Thread.sleep(Duration.ofSeconds(1));
	driver.quit();
	
	}
}