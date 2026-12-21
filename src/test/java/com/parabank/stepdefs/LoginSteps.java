package com.parabank.stepdefs;

import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.LoginPage;
import com.parabank.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage;
    private AccountsOverviewPage accountsOverviewPage;

    @Given("I am on the ParaBank login page")
    public void i_am_on_the_para_bank_login_page() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open();
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see the Accounts Overview page")
    public void i_should_see_the_accounts_overview_page() {
        accountsOverviewPage = new AccountsOverviewPage(DriverFactory.getDriver());
        Assert.assertEquals(accountsOverviewPage.getHeadingText(), "Accounts Overview");
    }

    @Then("I should see the login error message {string}")
    public void i_should_see_the_login_error_message(String expectedMessage) {
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage);
    }
}