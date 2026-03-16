import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import common.BrowserHelper
import pages.LoginPage

// Get data from Data File
def email = findTestData('LoginData').getValue('email', 1)
def password = findTestData('LoginData').getValue('password', 1)

// Step 1: Open Login Page
BrowserHelper.openPage('/sign-in')

// Step 2: Fill login form
LoginPage.fillLoginForm(email, password)

// Step 3: Verify login success message
WebUI.verifyElementText(
	findTestObject('Object Repository/Page_HomePage/toast_SuccessfullMessage'),
	'Đăng nhập thành công!'
)

// Step 4: Verify redirect to Home page
WebUI.verifyElementPresent(
findTestObject('Object Repository/Page_HomePage/lbl_Welcome'),
	10
)



// Step 5: Close browser
BrowserHelper.closeBrowser()