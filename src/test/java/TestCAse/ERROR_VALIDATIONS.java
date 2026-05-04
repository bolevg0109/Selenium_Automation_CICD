package TestCAse;

import PageObjectMadel.CheckOutPage;
import PageObjectMadel.ProductCateloguePage;
import TestPresteps.BASE_TC;
import TestPresteps.RetryLogic;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class ERROR_VALIDATIONS extends BASE_TC {
    @Test
	///made changes
    public void CartPageError() throws InterruptedException, IOException {

        ProductCateloguePage PG= getLandingPage().loginApplication("TestSelenium123@gmail.com","TestSelenium123");
        CheckOutPage checkOutPage= PG.AddProductTocart("ZARA COAT 3");
        PG.CartHeader();
        Assert.assertTrue(checkOutPage.CheckIfProductsPresntinCart(checkOutPage.getallProductAddedinCart(), "ZARA COAT 3"));

    }
    @Test
    public void LoginPageError() throws InterruptedException, IOException {

        Assert.assertEquals(getLandingPage().CheckError("VaishPractice@gmail.com","Google"),"Incorrect email or password.");

    }

}
