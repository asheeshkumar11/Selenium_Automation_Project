package Project_Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class login_user_incorrect {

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

    void enter_incorrect_email_and_password_and_login() throws InterruptedException {
        
    
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("Asheesh1@gmail.coml");
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Password1");
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        Thread.sleep(3000);

      
        boolean errorVisible = driver.getPageSource().contains("Your email or password is incorrect!");
        System.out.println(errorVisible);
        if (errorVisible==true) 
        {
            System.out.println("Test case Pass");
        } 
        else 
        {
            System.out.println("Test case Fail");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        login_user_incorrect obj = new login_user_incorrect();
        obj.Open_Browser();
        obj.verifyHomePage();
        obj.Click_on_Signup_Login();
        obj.Verify_Login_to_your_account_is_visible();
        obj.enter_incorrect_email_and_password_and_login();
        
    }
}
