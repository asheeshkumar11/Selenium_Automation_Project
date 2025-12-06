package Project_Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register_user_existing_email {

    WebDriver driver;

    void Open_Browser() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }

    void verifyHomePage() 
    {
        String s = driver.findElement(By.xpath("//h2[contains(text(),'Category')]")).getText();
        System.out.println(s);
        if (s.equals("CATEGORY"))
        {
            System.out.println("Test case Pass");
        } 
        else
        {
            System.out.println("Test case Fail");
        }
    }

    void Click_on_Signup_Login()
    {
        driver.findElement(By.linkText("Signup / Login")).click();
    }

    void Verify_Login_to_your_account_is_visible() 
    {
        boolean text = driver.getPageSource().contains("Login to your account");
        System.out.println(text);
        if (text==true) 
        {
            System.out.println("Test case Pass");
        } 
        else
        {
            System.out.println("Test case Fail");
        }
    }

    void enter_existing_email_and_verify_error() 
    {
    	driver.findElement(By.xpath("//input[@data-qa='signup-name']")).sendKeys("Asheesh");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("Asheesh@gmail.com");

        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

 
        // Error message verify: "Email Address already exist!"
        boolean errorMsg = driver.getPageSource().contains("Email Address already exist!");
        System.out.println(errorMsg);
        if (errorMsg==true) 
        {
            System.out.println("Correct error message shown for existing email: Test case Pass");
        }
        else
        {
            System.out.println("Error message NOT shown for existing email: Test case Fail");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Register_user_existing_email obj = new Register_user_existing_email();
        obj.Open_Browser();
        obj.verifyHomePage();
        obj.Click_on_Signup_Login();
        obj.Verify_Login_to_your_account_is_visible();
        obj.enter_existing_email_and_verify_error();
      
    }
}
