import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import static java.util.concurrent.TimeUnit.SECONDS;
//import static java.util.concurrent.TimeUnit.SECONDS;

public class Basics {

   // @Test
   // public static void main(String[] args) throws InterruptedException  {
    //    String driverPath = "src/main/resources/chromedriver.exe";
   //     System.setProperty("webdriver.chrome.driver", driverPath);
      //  WebDriver driver = new ChromeDriver();
        //driver.get("https://www.google.com");
       // System.out.println("Page Title: " + driver.getTitle());
      //  Thread.sleep(5000);
     //   driver.quit();

   // }

        public static void main(String[] args)throws InterruptedException {
            WebDriver driver = new ChromeDriver(); // Launch Chrome
            driver.get("https://www.google.com");
            driver.quit(); // Close all browser windows
        }

       WebDriver driver = new ChromeDriver();
        @Test
        public void BrowserCommand () throws InterruptedException {
            driver.get("https://www.google.com");
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().to("https://openai.com");
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().back();
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().forward();
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().refresh();
            TimeUnit.SECONDS.sleep(3);
            driver.quit();
        }

        @Test
        public void Maximize () throws InterruptedException {
            driver.manage().window().maximize();
            driver.get("https://www.linkedin.com/");
            driver.manage().window().maximize();
            driver.quit();
        }

    @Test
    public void BrowserOptionsHeadless () throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.linkedin.com/");
        Thread.sleep(30000);
        driver.quit();
    }

    @Test
    public void Headless () throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.facebook.com/");
        System.out.println("Page Title: " + driver.getTitle());
        Thread.sleep(5000);
        driver.quit();
    }
    public void login () throws InterruptedException {
            driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
            Thread.sleep(3000);
            driver.findElement(By.id("username")).sendKeys("maram");
            Thread.sleep(3000);
           driver.findElement(By.id("password")).sendKeys("maram password");
           Thread.sleep(3000);
           driver.findElement(By.tagName("button")).click();




        driver.quit();


    }
    public void js () throws InterruptedException {
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(3000);
        WebElement username =driver.findElement(By.id("username"));
        WebElement pass =driver.findElement(By.id("password"));
        WebElement loginbutton =driver.findElement(By.tagName("button"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", username, "Maram_UserName");
        js.executeScript("arguments[0].value = arguments[1];", pass, "my password");
        js.executeScript("arguments[0].removeAttribute('disable')", loginbutton);
        js.executeScript("arguments[0].click()",loginbutton);
        loginbutton.click();
        Thread.sleep(5000);
        driver.quit();



    }
    public void Action () throws InterruptedException {
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(3000);
        WebElement username = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));
        WebElement loginbutton = driver.findElement(By.tagName("button"));
        Actions actions = new Actions(driver);

        actions.sendKeys(username, "maram").perform();
        actions.sendKeys(pass, "mypass").perform();

        actions.click(loginbutton).perform();
        loginbutton.click();
        Thread.sleep(5000);
        driver.quit();

    }
    }
