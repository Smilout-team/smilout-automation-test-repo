import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.BrowserHelper
import pages.RegisterPage

def data = findTestData('RegisterExistingPhone')

// Get first row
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

// Step 3: Verify error message
WebUI.verifyElementText(
	findTestObject('Page_Register/toast_PhoneNumExists'),
	'Số điện thoại đã tồn tại'
)

BrowserHelper.closeBrowser()