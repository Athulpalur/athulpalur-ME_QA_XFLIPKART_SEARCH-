package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends Wrappers{
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        
        
    	
    }
   
    
    @Test
    public void testCase01() throws InterruptedException {
        driver.get("https://www.flipkart.com/");
        Thread.sleep(6000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        
    	WebElement searchbar= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='q']")));
        searchbar.click();
    	Search(searchbar,"Washing Machine");
    	List<WebElement> sortOptions = driver.findElements(By.xpath("//div[contains(@class,'WNv7PR')]"));
    	sorting(sortOptions,"Popularity");
        Thread.sleep(2000);
    	List<WebElement>items = driver.findElements(By.xpath("//div[@class='MKiFS6']"));
        printCountofItems(items, 4.0f);
    	
    }
    
    @Test
    public void testCase02() throws InterruptedException {
    	driver.get("https://www.flipkart.com/");
        Thread.sleep(6000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement closebtn = driver.findElement(By.xpath("//span[@class='_30XB9F']"));
        closebtn.click();
      //  driver.findElement(By.xpath("//span[contains(@class,'30XB9F')]")).click();
        WebElement searchbar= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='q']")));
        searchbar.click();
    	Search(searchbar,"iPhone");
    	Thread.sleep(3000);
    	
    	List<WebElement>productCards = driver.findElements(By.xpath("//a[@class='k7wcnx']"));
    	for(WebElement product: productCards) {
            Thread.sleep(2000);
    		int percent = getProductDiscount(product);
    		if(percent>=17) {
    			String title = getProductTitle(product);
    			System.out.println("product name: "+ title);
    			System.out.println("discount %: " +percent);
    		}
    	}
    }
    
    @Test
    public void testCase03() throws InterruptedException {
    	driver.get("https://www.flipkart.com/");
        Thread.sleep(6000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchbar= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='q']")));
        searchbar.click();
    	Search(searchbar,"Coffee Mug");
    	Thread.sleep(3000);
    	WebElement Fourstars = driver.findElement(By.xpath("(//div[@class='ybaCDx'])[1]"));
    	Fourstars.click();
    	Thread.sleep(3000);
    	List<WebElement>titles = driver.findElements(By.xpath("//a[@class='pIpigb']"));
    	for(int i=0;i<5;i++) {
    		System.out.println(titles.get(i).getText());
    	}
    }
}

    // @AfterTest
    // public void endTest()
    // {
    //     driver.close();
    //     driver.quit();

    // }
