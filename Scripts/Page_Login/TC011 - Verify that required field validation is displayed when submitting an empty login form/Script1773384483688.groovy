import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.BrowserHelper
import pages.LoginPage

// Step 1: Open Login page
BrowserHelper.openPage('/sign-in')

WebUI.waitForPageLoad(10)

// Step 2: Click login without entering data
WebUI.click(findTestObject('Page_Login/btn_SignIn'))

// Step 3: Verify validation messages
WebUI.verifyElementText(
     findTestObject('Object Repository/Page_Login/lbl_EmtyEmail'),
	'Vui lòng nhập email'
)

WebUI.verifyElementText(
    findTestObject('Object Repository/Page_Login/lbl_EmptyPW'),
	'Vui lòng nhập mật khẩu'
)

// Step 4: Close browser
BrowserHelper.closeBrowser()