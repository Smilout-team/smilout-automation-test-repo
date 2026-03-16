package common

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

public class BrowserHelper {

	static void openPage(String path) {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(GlobalVariable.BASE_URL + path)
	}

	static void closeBrowser() {
		WebUI.closeBrowser()
	}
}