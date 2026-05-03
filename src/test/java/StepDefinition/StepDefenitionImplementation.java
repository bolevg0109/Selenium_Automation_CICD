package StepDefinition;

import PageObjectMadel.*;
import TestPresteps.BASE_TC;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.io.IOException;

public class StepDefenitionImplementation extends BASE_TC {
    ProductCateloguePage productCateloguePage;
    LandingPage landingPage;
    CheckOutPage checkOutPage;
    PaymentAndDelivery paymentAndDelivery;
    OrderConfirmation orderConfirmation;
    @Given("User is on landing page")
    public void USER_IS_ON_LANDING_PAGE() throws IOException {
        landApplication();
    }

    @Given("^User has been logged in with username (.+) and password (.+)$")
    public void User_has_been_looged_in(String Username, String password) throws InterruptedException {
        productCateloguePage= landingPage.loginApplication(Username, password );
    }

    @When("^he select the product (.+) to cart$")
    public void he_select_the_product(String product) throws InterruptedException {
        checkOutPage= productCateloguePage.AddProductTocart(product);



    }
    @When("do checkout")
    public void do_checkout(){
        paymentAndDelivery=checkOutPage.CheckOUT();
        paymentAndDelivery.SelectAdrees("India");
        orderConfirmation=paymentAndDelivery.SubmitOrder();

    }
    @Then("he should get message as {string}")
    public void he_should_get_message(String string) throws IOException {
        Assert.assertEquals(orderConfirmation.GetOrderConfirmation(), string);
    }

}
