package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

public class OnlineOrderPage {

	static void openShoppingPage() {
		WebUI.click(findTestObject('Object Repository/Page_HomePage/btn_MuaSam'))
	}

	static void verifyStoreList() {
		WebUI.verifyElementPresent(
			findTestObject('Object Repository/Page_OnlineOrder/store_List'),
			10
		)
	}

	static void selectStore(String storeName) {
		WebUI.click(findTestObject('Object Repository/Page_OnlineOrder/store_Item', [('store'): storeName]))
	}

	static void verifyProductList() {
		WebUI.verifyElementPresent(
			findTestObject('Object Repository/Page_OnlineOrder/product_List'),
			10
		)
	}

	static void addProductToCart(String productName) {
		WebUI.click(findTestObject('Object Repository/Page_OnlineOrder/btn_AddToCart', [('product'): productName]))
	}

	static void openCart() {
		WebUI.click(findTestObject('Object Repository/Page_OnlineOrder/icon_Cart'))
	}

	static void verifyProductInCart(String productName) {
		WebUI.verifyElementPresent(
			findTestObject('Object Repository/Page_OnlineOrder/cart_Product', [('product'): productName]),
			10
		)
	}
}