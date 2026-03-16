import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.BrowserHelper
import pages.RegisterPage

def data = findTestData('RegisterData')

// Get first row data
String fullName = data.getValue('fullName', 1)
String email = data.getValue('email', 1)
String phone = data.getValue('phone', 1)
String password = data.getValue('password', 1)
String confirmPassword = data.getValue('confirmPassword', 1)

// Step 1: Open Sign Up page
BrowserHelper.openPage('/sign-up')

WebUI.waitForPageLoad(10)

// Step 2: Fill register form
RegisterPage.fillRegisterForm(fullName, email, phone, password, confirmPassword)

// Step 3: Verify success message
WebUI.verifyElementText(
	findTestObject('Page_Register/toast_SuccessfullMessage'),
	'Đăng ký thành công!'
)

// Step 4: Verify navigate to Login page
WebUI.verifyElementPresent(
	findTestObject('Page_Login/btn_SignIn'),
	10
)

BrowserHelper.closeBrowser()