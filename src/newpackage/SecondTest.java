package newpackage;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class SecondTest {
  @Test
  public void f() {
	  System.out.println("This is test");
  }
  
  @Test
  public void g() {
	  System.out.println("This is test g");
  }
  
  
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("This is before test");
  }

  
  
  @AfterMethod
  public void afterMethod() {
	  System.out.println("This is after test");
  }

}
