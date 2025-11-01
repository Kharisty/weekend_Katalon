import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a_CURA Healthcare_menu-toggle'))

//Klik menu "Login"
WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a'))

//Isi username
WebUI.setText(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Username_txt-username'), 'John')

//Isi password
WebUI.setText(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Password_txt-password'), '112233')

//Klik tombol Login
WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/button_Password_btn-login'))

//Verifikasi halaman setelah login
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_CURA Healthcare Service/warning_message'), 20)

WebUI.closeBrowser()
