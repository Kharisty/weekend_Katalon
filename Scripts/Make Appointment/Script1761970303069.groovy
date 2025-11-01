import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling

WebUI.callTestCase(findTestCase('Test Cases/Login Success'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.waitForPageLoad(15)
WebUI.waitForElementVisible(findTestObject('Object Repository/Page_CURA Healthcare Service/select_Facility_combo_facility'), 20)
WebUI.waitForElementClickable(findTestObject('Object Repository/Page_CURA Healthcare Service/select_Facility_combo_facility'), 20)

String facilityLabel = 'Hongkong CURA Healthcare Center'
WebUI.selectOptionByLabel(findTestObject('Object Repository/Page_CURA Healthcare Service/select_Facility_combo_facility'),
    facilityLabel, false)

WebUI.waitForElementVisible(findTestObject('Page_CURA Healthcare Service/input_Visit Date (Required)_txt_visit_date'), 20)
String script = "document.getElementById('txt_visit_date').value = '02/11/2025';"
WebUI.executeJavaScript(script, null)

String script2 = "document.getElementById('txt_comment').value = 'TEST TEST TESTT';"
WebUI.executeJavaScript(script2, null)

WebUI.click(findTestObject('Object Repository/Page_CURA Healthcare Service/button_Comment_btn-book-appointment'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_CURA Healthcare Service/h2'), 20)

