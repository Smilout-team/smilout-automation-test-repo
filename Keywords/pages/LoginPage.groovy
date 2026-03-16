package pages

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

public class LoginPage {

	static void fillLoginForm(String email, String password) {
		WebUI.waitForElementVisible(findTestObject('Page_Login/txt_Email'), 10)
		
		WebUI.setText(findTestObject('Object Repository/Page_Login/txt_Email'), email)

		WebUI.setText(findTestObject('Object Repository/Page_Login/txt_Password'), password)

		WebUI.click(findTestObject('Object Repository/Page_Login/btn_SignIn'))
	}

}