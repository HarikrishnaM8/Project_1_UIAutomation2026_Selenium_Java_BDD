package StepDefinitions;

import Pages.AddToCart;
import Pages.LoginPage;
import Pages.PersonalInformation;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

public class MyStepdefs  {
    LoginPage loginPage=new LoginPage();
    AddToCart cart=new AddToCart();
    PersonalInformation info=new PersonalInformation();

    @Given("user navigate to the application")
    public void userNavigateToTheApplication() {
        loginPage.loginPage();
    }

    @And("user will add item to {string}")
    public void userWillAddItemTo(String arg0) throws InterruptedException {
        cart.addItemToCart();
    }

    @And("user enter valid Information")
    public void userEnterValidInformation() {

    }

}
