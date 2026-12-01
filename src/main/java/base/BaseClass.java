package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseClass

{

    protected  WebDriver driver;

    @BeforeMethod
    public void setup()

    {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://demo.guru99.com/test/newtours/");

        System.out.println("To Launch the application");

        String str=driver.getTitle();

        System.out.println(str);

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }


    }
}



