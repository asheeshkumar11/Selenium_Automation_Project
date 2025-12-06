package Project_Sel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class contact_us_form {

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

    void click_on_contact_us() 
    {
        driver.findElement(By.linkText("Contact us")).click();
    }

    void verify_get_in_touch_visible() 
    {
        boolean text = driver.getPageSource().toUpperCase().contains("GET IN TOUCH");
        System.out.println(text);

        if (text==true) 
        {
            System.out.println("Get In Touch text visible: Test case Pass");
        }
        else
        {
            System.out.println("Get In Touch text NOT visible: Test case Fail");
        }
    }

    void fill_form_and_submit() throws InterruptedException 
    {
        driver.findElement(By.xpath("//input[@data-qa='name']")).sendKeys("Asheesh");
        driver.findElement(By.xpath("//input[@data-qa='email']")).sendKeys("Asheesh@gmail.com");
        driver.findElement(By.xpath("//input[@data-qa='subject']")).sendKeys("Regarding Testing");
        driver.findElement(By.xpath("//textarea[@data-qa='message']")).sendKeys("Hello. How are you?");
        driver.findElement(By.name("upload_file")).sendKeys("C:\\Users\\Ashu Gupta\\Desktop\\globe-13423.png");  
        driver.findElement(By.xpath("//input[@data-qa='submit-button']")).click();

        // Success message verify
        boolean success = driver.getPageSource().contains("Success! Your details have been submitted successfully.");
        System.out.println(success);

        if (success==true)
        {
            System.out.println("Contact form submitted successfully: Test case Pass");
        }
        else
        {
            System.out.println("Contact form NOT submitted properly: Test case Fail");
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
        contact_us_form obj = new contact_us_form();
        obj.Open_Browser();
        obj.verifyHomePage();
        obj.click_on_contact_us();
        obj.verify_get_in_touch_visible();
        obj.fill_form_and_submit();
        obj.click_home_and_verify();
       
    }
}
