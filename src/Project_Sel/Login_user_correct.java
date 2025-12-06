package Project_Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_user_correct {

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

    void Click_on_Signup_Login() {
        driver.findElement(By.linkText("Signup / Login")).click();
    }

    void Verify_Login_to_your_account_is_visible() 
    {
        boolean text = driver.getPageSource().contains("Login to your account");
        System.out.println(text);
        
        if (text) 
        {
            System.out.println("Test case Pass");
        } 
        else 
        {
            System.out.println("Test case Fail");
        }
    }

    void enter_correct_email_and_password_and_login() throws InterruptedException 
    {
    
        // Email & Password enter
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("Asheesh@gmail.com");
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Password123");

        // Login button click
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        // Verify 'Logged in as username'
        boolean loggedIn = driver.getPageSource().contains("Logged in as");
        System.out.println(loggedIn);
        if (loggedIn==true)
        {
            System.out.println("Test case Pass");
        }
        else
        {
            System.out.println("Test case Fail");
        }
    }

    void delete_account_and_verify() throws InterruptedException {
        // Click 'Delete Account'
        driver.findElement(By.linkText("Delete Account")).click();

        Thread.sleep(3000);

        // Verify 'ACCOUNT DELETED!'
        boolean accDeleted = driver.getPageSource().contains("ACCOUNT DELETED!");
        System.out.println(accDeleted);
        if (accDeleted==true) 
        {
            System.out.println("Test case Pass");
        }
        else
        {
            System.out.println("Test case Fail");
        }

    
        driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();
    }

    public static void main(String[] args) throws InterruptedException {
        Login_user_correct obj = new Login_user_correct();
        obj.Open_Browser();
        obj.verifyHomePage();
        obj.Click_on_Signup_Login();
        obj.Verify_Login_to_your_account_is_visible();
        obj.enter_correct_email_and_password_and_login();
        obj.delete_account_and_verify();
        
    }
}
