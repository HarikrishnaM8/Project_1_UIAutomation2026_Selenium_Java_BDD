package Pages;

import org.openqa.selenium.By;

public class PersonalInformation extends WebBrowser{
    private static String firstName="#first-name";
    private static String lastName="#last-name";
    private static String postalCode="#postal-code";
    private static String continueButton="#continue";
    private static String finishButton="#finish";
    public PersonalInformation(){
        super();
    }
    public void personalDetails(){
        driver.findElement(By.cssSelector(firstName)).sendKeys("Harikrishna");
        driver.findElement(By.cssSelector(lastName)).sendKeys("Mungara");
        driver.findElement(By.cssSelector(postalCode)).sendKeys("516215");
        driver.findElement(By.cssSelector(continueButton)).click();
        driver.findElement(By.cssSelector(finishButton)).click();

    }

}
