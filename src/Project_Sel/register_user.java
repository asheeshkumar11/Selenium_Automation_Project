package Project_Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class register_user {

	WebDriver driver;
		
	
		void Open_Browser() throws InterruptedException
		{
			driver = new ChromeDriver();
			driver.get("https://automationexercise.com/");
			driver.manage().window().maximize();
			Thread.sleep(3000);
		}
		
		void verifyHomePage()
		{
			String s = driver.findElement(By.xpath("//h2[contains(text(),'Category')]")).getText();
			System.out.println(s);
			if(s.equals("CATEGORY"))
			{
				System.out.println("Test case Pass");
			}
			else
			{
				System.out.println("Test case Fail");
			}
		}
		
		void Click_on_Signup()
		{
			 driver.findElement(By.linkText("Signup / Login")).click();
		}
		
		void Verify_New_User_Signup_is_visible()
		{
			boolean U = driver.getPageSource().contains("New User Signup!");
			System.out.println(U);
			if(U==true)
			{
				System.out.println("test case pass");
			}
			else
			{
				System.out.println("test case fail");
			}
		}
			void enter_email()
			{
				driver.findElement(By.xpath("//input[@data-qa='signup-name']")).sendKeys("Asheesh");
				driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("Asheesh@gmail.com");
				driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
				driver.findElement(By.id("id_gender1")).click();
				driver.findElement(By.id("password")).sendKeys("Password123");
				driver.findElement(By.id("first_name")).sendKeys("Asheesh");
		        driver.findElement(By.id("last_name")).sendKeys("Gupta");
		        driver.findElement(By.id("company")).sendKeys("My Company");
		        driver.findElement(By.id("address1")).sendKeys("XYZ City");
		        driver.findElement(By.id("address2")).sendKeys("Near Market");
		        new Select(driver.findElement(By.id("country"))).selectByVisibleText("India");
		        driver.findElement(By.id("state")).sendKeys("Uttar Pradesh");
		        driver.findElement(By.id("city")).sendKeys("XYZ");
		        driver.findElement(By.id("zipcode")).sendKeys("285001");
		        driver.findElement(By.id("mobile_number")).sendKeys("9876898430");
		        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
			}
		
		
		public static void main(String[] args) throws InterruptedException {
			register_user obj = new register_user();
			obj.Open_Browser();
			obj.verifyHomePage();
			obj.Click_on_Signup();
			obj.Verify_New_User_Signup_is_visible();
			obj.enter_email();
		}
		
		



}





