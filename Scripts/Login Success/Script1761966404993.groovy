import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.awt.Robot
import java.awt.event.KeyEvent

WebUI.openBrowser('')
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

//Klik menu sidebar (☰)
WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a_CURA Healthcare_menu-toggle'))

//Klik menu Login
WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/a'))

//Ambil value demo username dan password di halaman
String demoUsername = WebUI.getAttribute(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Demo account_form-control'), 'value')
String demoPassword = WebUI.getAttribute(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Demo account_form-control_1'), 'value')

//Isi username dan password
WebUI.setText(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Username_txt-username'), demoUsername)
WebUI.setText(findTestObject('Object Repository/Page_CURA Healthcare Service/input_Password_txt-password'), demoPassword)

//Klik tombol Login
WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/button_Password_btn-login'))

//Verifikasi halaman setelah login berhasil
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_CURA Healthcare Service/h2'), 20)
