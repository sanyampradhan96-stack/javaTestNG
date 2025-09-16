package assignment;

import java.time.Duration; // for the execution of Thread.sleep(Duration.ofSeconds(5));

import java.util.Scanner; //imports scanner class (allowing to use scanner). It takes input from keyboard.
import org.openqa.selenium.WebDriver;  //Main driver that controls browsers.
import org.openqa.selenium.chrome.ChromeDriver; // Lunch and control chrome browser.
import org.openqa.selenium.edge.EdgeDriver; //Lunch and control edge browser.
import org.openqa.selenium.firefox.FirefoxDriver; //Lunch and control firefox browser.

public class Assignmentcode {   // Name of the class

public static void main(String[]args) throws InterruptedException { //Needed for Thread.sleep (handle interruption).
		
	Scanner sc= new Scanner(System.in); // this is to create scanner to read inputs.
	System.out.print("Enter 1 for Chrome, 2 for Edge, 3 for firefox: "); //This is to print the given text and to open a particular browser on input of respective value.
	int choice= sc.nextInt(); //This reads a number which came from input.
	
		WebDriver driver = null;  //Not assigning any webdriver, later the driver is assigned on the basis of input choices.
		
		if (choice == 1) {      //If entered 1 open Chrome.
			driver=new ChromeDriver();   //This driver will open Chrome.
		}
		
		else if (choice == 2) {     //If entered 2 open edge.  
			driver=new EdgeDriver();      //This driver will open edge.
			
		}
		
		else if (choice == 3) {      //If entered 3 open Firefox.
			driver=new FirefoxDriver();    //This driver will open Firefox.
			
		}
		
		else {
			System.out.print("Invalid!"); // This is to print "Invalid!" if other numbers are entered instead of 1,2 and 3.
			sc.close(); // This closes the scanner.
			return;  
			
		}
		
		driver.manage().window().maximize();  //This will maxmize the window.
		driver.get("https://www.demoblaze.com");   //This will open the URL.
		Thread.sleep(Duration.ofSeconds(2));   //This will hold the window for 5 seconds.
		driver.quit();  //This close all windows and close webdriver session.
		sc.close(); // This closes the scanner.
}
}


