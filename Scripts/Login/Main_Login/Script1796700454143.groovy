import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil

// 1. Membuka browser
WebUI.openBrowser('')

def LinkData = findTestData('Link')

String LinkLogin = LinkData.getValue('Link_Login', 1)

// 2. Membuka website Telkomsel
WebUI.navigateToUrl(LinkLogin)

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/span_Download MyTelkomsel'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/p_Eksplor produk Telkomsel sesuai kebutuhan'),
	'Eksplor produk Telkomsel sesuai kebutuhan!')

WebUI.verifyElementClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/a_Login'))

WebUI.verifyElementClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/a_Login'))

CustomKeywords.'screenshot.ScreenshotHelper.startFolder'('Login')

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Dashboard')

// 3. Menjalankan Test Case Login SIMPATI
WebUI.callTestCase(
	findTestCase('Login/Login_SIMPATI'),
	[:],
	FailureHandling.STOP_ON_FAILURE
)

// 6. Menutup browser
WebUI.closeBrowser()

