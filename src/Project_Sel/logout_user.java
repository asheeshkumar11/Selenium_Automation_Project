package Project_Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class logout_user {

    WebDriver driver;

    void Open_Browser() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
    }

    void verifyHomePage() {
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

    void login_with_correct_email_and_password() throws InterruptedException 
    {


        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("Asheesh@gmail.com");
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Password123");

        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        Thread.sleep(3000);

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

    void click_logout_and_verify() throws InterruptedException
    {
     
        driver.findElement(By.linkText("Logout")).click();

        Thread.sleep(3000);
        boolean loginText = driver.getPageSource().contains("Login to your account");
        System.out.println(loginText);
        if (loginText==true)
        {
            System.out.println("Test case Pass");
        }
        else
        {
            System.out.println("Test case Fail");
        }
    }
    
    void click_home_and_verify()
    {
        driver.findElement(By.linkText("Home")).click();

        boolean home = driver.getPageSource().contains("Exercise");

        if (home==true) 
        {
            System.out.println("Successfully navigated to Home page: Test Case Pass");
        } 
        else 
        {
            System.out.println("Home page NOT visible after navigating: Test Case Fail");
        }
    }


    public static void main(String[] args) throws InterruptedException {
        logout_user obj = new logout_user();
        obj.Open_Browser();
        obj.verifyHomePage();
        obj.Click_on_Signup_Login();
        obj.Verify_Login_to_your_account_is_visible();
        obj.login_with_correct_email_and_password();
        obj.click_logout_and_verify();
        obj.click_home_and_verify();
        
    }
}
