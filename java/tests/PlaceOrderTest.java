package tests;

import org.testng.annotations.Test;

import pages.AddtoCart;
import pages.CheckOut;
import pages.Complete;
import pages.LoginPage;
import pages.Overview;
import pages.SelectProduct;
import pages.YourCart;
import pages.YourInfo;
import utils.Base;

public class PlaceOrderTest extends Base {

	@Test
	public void testPlaceOrder() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.validateLogin();
		SelectProduct selectproduct = new SelectProduct(driver);
		selectproduct.clickProduct();
		AddtoCart addCart = new AddtoCart(driver);
		addCart.addtoCart();
		YourCart clickcart = new YourCart(driver);
		clickcart.clickCart();
		CheckOut checkOut = new CheckOut(driver);
		checkOut.clickCheckout();
		YourInfo yourInfo = new YourInfo(driver);
		yourInfo.typeYourinfo();
		Overview clickFinish = new Overview(driver);
		clickFinish.clickFinish();
		Complete clickBackHome = new Complete(driver);
		clickBackHome.clickHome();
	}

}
