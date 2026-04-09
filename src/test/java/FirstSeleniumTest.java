import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstSeleniumTest {
    WebDriver driver;
    // before -> setUP

    @BeforeMethod
    public  void setUP(){
        driver = new ChromeDriver();
//WebDriverManager.chromedriver().browserVersion("146").setup();
driver.get("https://www.google.com");
    }

    // test

    @Test
    public void openGoogle(){
        System.out.println("Hello");

    }


    // after -> tearDown
    @AfterMethod
    public void tearDown(){

        driver.quit();//all tabs or  close browser
        driver.close(); // only one tab -> (if only one close browser)
        driver.navigate(). to ("https://www.google.com"); //with history
        //driver.get("https://www.google.com");// without history
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
    }
}

