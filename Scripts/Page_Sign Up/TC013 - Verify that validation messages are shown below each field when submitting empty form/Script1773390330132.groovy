import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.BrowserHelper

// Step 1: Open Sign Up page
BrowserHelper.openPage('/sign-up')

WebUI.waitForPageLoad(10)

// Step 2: Click Register button without entering data
WebUI.click(findTestObject('Page_Register/btn_SignUp'))

// Step 3: Verify validation messages

WebUI.verifyElementText(
	findTestObject('Page_Register/lbl_EmptyFN'),
	'Vui lòng nhập họ tên'
)

WebUI.verifyElementText(
	findTestObject('Page_Register/lbl_EmptyEmail'),
	'Vui lòng nhập email'
)

WebUI.verifyElementText(
	findTestObject('Page_Register/lbl_EmptyPN'),
	'Vui lòng nhập số điện thoại'
)

WebUI.verifyElementText(
	findTestObject('Page_Register/lbl_EmptyPW'),
	'Vui lòng nhập mật khẩu'
)

WebUI.verifyElementText(
	findTestObject('Page_Register/lbl_EmptyCP'),
	'Vui lòng xác nhận mật khẩu'
)

BrowserHelper.closeBrowser()