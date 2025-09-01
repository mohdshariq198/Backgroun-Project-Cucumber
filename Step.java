package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step {
    @Given("User is on Home Page1")
    public void user_is_on_home_page1() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User is on Home Page");
    }
    @When("User Navigate to LogIn Page1")
    public void user_navigate_to_log_in_page1() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User Navigate to LogIn Page1");
    }
    @When("User enters username and password1")
    public void user_enters_username1_and_password1() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User enters username and password");

    }
    @Then("Message displayed Login Successfully1")
    public void message_displayed_login_successfully1() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("Message displayed Login Successfully1");
    }
    //First Scenario

    @When("User clicks on Computers")
    public void user_clicks_on_computers() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User clicks on Computers");
    }
    @When("User clicks on Desktop")
    public void user_clicks_on_desktop() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User clicks on Desktop");
    }
    @Then("User sorts by Price")
    public void user_sorts_by_price() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User sorts by Price");
    }
    @Then("User prints the text for first product displayed in desktop")
    public void user_prints_the_text_for_first_product_displayed() {
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
        System.out.println("User prints the text for first product displayed in desktop");
    }

    //Second Scenario
    @When("User clicks on Computers again")
    public void user_clicks_on_computers_again() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User clicks on Computers again");
    }
    @When("User clicks on Notebooks")
    public void user_clicks_on_notebooks() {
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
        System.out.println("User clicks on Notebooks");
    }
    @Then("User sorts by Name")
    public void user_sorts_by_name() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User sorts by Name");
    }
    @Then("User prints the text for Second product displayed in Notebook")
    public void user_prints_the_text_for_second_product_displayed_in() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
        System.out.println("User prints the text for Second product displayed in Notebooks");
    }
}
