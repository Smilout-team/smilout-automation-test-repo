import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.BrowserHelper
import pages.LoginPage

def data = findTestData('LoginInvalidData')

// Get first row data
String email = data.getValue('email', 1)
String password = data.getValue('password', 1)

// Open login page
BrowserHelper.openPage('/sign-in')

WebUI.waitForPageLoad(10)

// Fill login form
LoginPage.fillLoginForm(email, password)

// Verify error message
WebUI.verifyElementText(
	findTestObject('Page_Login/toast_FaildMessage'),
	'Email hoặc mật khẩu không hợp lệ'
)

BrowserHelper.closeBrowser()