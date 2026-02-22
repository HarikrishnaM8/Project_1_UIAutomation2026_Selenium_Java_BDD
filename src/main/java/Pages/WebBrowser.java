package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebBrowser {
protected static WebDriver driver;

public WebBrowser(){
    if(driver==null){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }
}
}
