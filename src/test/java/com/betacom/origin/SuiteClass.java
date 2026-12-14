package com.betacom.origin;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.betacom.origin.addresses.AddressesControllerTest;
import com.betacom.origin.auth.AuthControllerTest;
import com.betacom.origin.botanicals.BotanicalsControllerTest;
import com.betacom.origin.carts.CartsControllerTest;
import com.betacom.origin.categories.CategoriesControllerTest;
import com.betacom.origin.configurations.JwtServiceTest;
import com.betacom.origin.customgin.CustomGinControllerTest;
import com.betacom.origin.orders.OrdersControllerTest;
import com.betacom.origin.payments.PaymentsControllerTest;
import com.betacom.origin.productbotanicals.ProductBotanicalsControllerTest;
import com.betacom.origin.products.ProductsControllerTest;
import com.betacom.origin.user.UserControllerTest;

@Suite
@SelectClasses({
	OriGinBackendApplicationTests.class,
	JwtServiceTest.class,
	UserControllerTest.class,
	AuthControllerTest.class,
	AddressesControllerTest.class,
	CategoriesControllerTest.class,
	BotanicalsControllerTest.class,
	ProductsControllerTest.class,
	ProductBotanicalsControllerTest.class,
	CustomGinControllerTest.class,
	CartsControllerTest.class,
	OrdersControllerTest.class,
	PaymentsControllerTest.class
})
public class SuiteClass {
}