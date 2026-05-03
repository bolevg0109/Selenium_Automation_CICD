package TestCAse;

import PageObjectMadel.*;
import TestPresteps.BASE_TC;
import TestPresteps.RetryLogic;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
//import main.java.TestPresteps.BASE_TC;

public class E2E_Journey extends BASE_TC {
    String Product="ZARA COAT 3";
    @Test(dataProvider = "getTestData",groups = {"E2E_FLOW"},retryAnalyzer = RetryLogic.class)
    public void SUBMITORDER(HashMap<String, String>input) throws InterruptedException, IOException {


        //browserinvoke
       // LandingPage landingpage= landApplication();

/// landing page
        //LandingPage landingpage= new LandingPage(Driver);

    /// productcatelogue page:
        ProductCateloguePage PG= getLandingPage().loginApplication(input.get("email"),input.get("pass"));
        PG.GetProductList();
        CheckOutPage checkoutP=PG.AddProductTocart(input.get("Product"));
        PG.CartHeader();
/// checkout
        Assert.assertTrue(checkoutP.CheckIfProductsPresntinCart(checkoutP.getallProductAddedinCart(),input.get("Product")));;
       PaymentAndDelivery paymentAndDelivery= checkoutP.CheckOUT();
 /// Payment and Delivery
        PaymentAndDelivery paymentandDelivery=new PaymentAndDelivery(getDriver());
        paymentandDelivery.SelectAdrees("India");
        OrderConfirmation orderConfirmation= paymentandDelivery.SubmitOrder();
///Order confirmation Page
        Assert.assertEquals(orderConfirmation.GetOrderConfirmation(), "thankyou for the order.");


    }
//   @Test
//   //(dependsOnMethods = {"SUBMITORDER"})
//   public void orderPageValidation(){
//     ProductCateloguePage PG= getLandingPage().loginApplication("VaishPractice@gmail.com","Google@456");
//     OrderHistoyPage orderHistoyPage=PG.HeaderOrder();
//     Assert.assertTrue(orderHistoyPage.OrderValidation(Product));
//
//    }

    @DataProvider
    public Object[][] getTestData() throws IOException {
       List<HashMap<String, String>>Testdata= getPurchasedTestData("src/main/resources/PurchasedTestData.json");
        Object[][] data = new Object[Testdata.size()][1];

        for (int i = 0; i < Testdata.size(); i++) {
            data[i][0] = Testdata.get(i);
        }

        return data;
    }


///// /HASHmAP
// @DataProvider
//    public Object[][]getTestData(){
//        HashMap<String, String> map= new HashMap<>();
//        map.put("email", "VaishPractice@gmail.com");
//        map.put("pass", "Google@456");
//        map.put("Product", "ZARA COAT 3");
//        HashMap<String, String> map1= new HashMap<>();
//        map1.put("email", "TestSelenium123@gmail.com");
//        map1.put("pass", "TestSelenium123");
//        map1.put("Product", "ADIDAS ORIGINAL");
//
//        return new Object[][]  {{map},{map1}};
//
//    }
    /// /data provider
//    @DataProvider
//    public Object[][] getTestData(){
//        return new Object[][]  {{"VaishPractice@gmail.com", "Google@456", "ZARA COAT 3"},{"TestSelenium123@gmail.com","TestSelenium123","ADIDAS ORIGINAL"}};
//
//    }


}
