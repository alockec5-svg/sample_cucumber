package stepdefinitions;

import io.cucumber.java.en.*;

public class LoginSteps {

    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("User opened login page");
    }

    @When("user enters username and password")
    public void user_enters_username_and_password() {
        System.out.println("Entered username and password");
    }

    @Then("user should login successfully")
    public void user_should_login_successfully() {
        System.out.println("Login successful");
    }
}
