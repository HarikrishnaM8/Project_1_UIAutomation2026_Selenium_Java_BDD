package Pages;

import org.openqa.selenium.By;

public class LoginPage extends WebBrowser {

    public LoginPage(){
        super();
    }
    private static String userName="#user-name";
    private static String password="#password";
    private static String loginButton="#login-button";

    public void loginPage(){
        driver.navigate().to("https://www.saucedemo.com/");
        driver.findElement(By.cssSelector(userName)).sendKeys("standard_user");
        driver.findElement(By.cssSelector(password)).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector(loginButton)).click();

    }

}
