//package AppendSession;
//
//import Base.BaseTest;
//import org.json.JSONException;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//import pages.AppendSessionPage;
//import utils.PropertyUtils;
//
//import static driver.DriverManager.getDriver;
//
//public class AppendSessionTests extends BaseTest {
//
//    String inputURL;
//    String expectedOutputURL;
//    String sessionID;
//
//    @BeforeMethod
//    public void navigateToAppendSessionScreen() throws JSONException {
//        appendSessionPage = new AppendSessionPage(getDriver());
//        mainPage.clickOnAppendSessionBtn();
//
//        capturedLogs = captureEvents.captureEvents(instanceValue);
//        event = captureEvents.findJsonEvent(capturedLogs, "event-element", "event-description");
//        sessionID = captureEvents.getTheValueOf(event, "x-vf-trace-session-id");
////        System.out.println("Session id = "+ sessionID);
//
////        header = captureEvents.getJsonEvent(capturedLogs, "x-vf-trace-subject-id", "install-id");
////        subjectID = captureEvents.getValueFromJsonObject(header, "x-vf-trace-subject-id");
////        installID = captureEvents.getValueFromJsonObject(header, "install-id");
//
//
//    }
//
//    @Test(priority = 1)
//    public void CheckAppendSessionFunctionalityWhenTheURLContainsFragmentIdentifier(){
//        inputURL = PropertyUtils.getValue("fragmentURLInput");
//        expectedOutputURL = PropertyUtils.getValue("fragmentURLOutput") + "?smapi_session_id=" + sessionID ;
//
////        expectedOutputURL= "NA";
//
//        appendSessionPage.enterWebURL(inputURL);
//        appendSessionPage.clickAppendSessionButton();
//        appendSessionPage.assertTheOutputURL(inputURL);
//    }
//
//    @Test(priority = 2)
//    public void CheckAppendSessionFunctionalityWhenTheURLContainsMultipleQueryParameters(){
//        inputURL = PropertyUtils.getValue("multipleQueryParametersURLInput");
////        expectedOutputURL = inputURL + "&smapi_session_id=" + sessionID ;
//        appendSessionPage.enterWebURL(inputURL);
//        appendSessionPage.clickAppendSessionButton();
//        appendSessionPage.assertTheOutputURL(inputURL);
//    }
//
////    @Test(priority = 3)
////    public void CheckAppendSessionFunctionalityWhenTheURLContainsSlashAtTheEndpoint(){
////        inputURL = PropertyUtils.getValue("slashEndpointURLInput");
////        expectedOutputURL = inputURL + "?smapi_session_id=" + sessionID +
////                "&smapi_install_id=" + installID +
////                "&smapi_subject_id=" + subjectID;
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
////
////    @Test(priority = 4)
////    public void CheckAppendSessionFunctionalityWhenTheURLContainsSpaces(){
////        inputURL = PropertyUtils.getValue("spaceURLInput");
////        expectedOutputURL = inputURL + "&smapi_session_id=" + sessionID +
////                "&smapi_install_id=" + installID +
////                "&smapi_subject_id=" + subjectID;
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
////
////    @Test(priority = 5)
////    public void CheckAppendSessionFunctionalityWhenTheURLContainsSpecialCharacters(){
////        inputURL = PropertyUtils.getValue("specialCharURLInput");
////        expectedOutputURL = inputURL + "&smapi_session_id=" + sessionID +
////                "&smapi_install_id=" + installID +
////                "&smapi_subject_id=" + subjectID;
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
////
////    @Test(priority = 6)
////    public void CheckAppendSessionFunctionalityWhenTheURLContainsUmlautsCharacters(){
////        inputURL = PropertyUtils.getValue("umlautsCharURLInput");
////        expectedOutputURL = inputURL + "&smapi_session_id=" + sessionID +
////                "&smapi_install_id=" + installID +
////                "&smapi_subject_id=" + subjectID;
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
////
////    @Test(priority = 7)
////    public void CheckAppendSessionFunctionalityWhenTheURLWithoutAnySpecialCase(){
////        inputURL = PropertyUtils.getValue("normalURLInput");
////        expectedOutputURL = inputURL + "?smapi_session_id=" + sessionID +
////                "&smapi_install_id=" + installID +
////                "&smapi_subject_id=" + subjectID;
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
////
////    @Test(priority = 8)
////    public void CheckAppendSessionFunctionalityWithInvalidURL(){
////        inputURL = PropertyUtils.getValue("invalidURLInput");
////        expectedOutputURL = PropertyUtils.getValue("noProtocolURLOutput");
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
////
////    @Test(priority = 9)
////    public void CheckAppendSessionFunctionalityWithEmptyURL(){
////        inputURL = "";
////        expectedOutputURL = PropertyUtils.getValue("noProtocolOutput");
////        appendSessionPage.enterWebURL(inputURL);
////        appendSessionPage.clickAppendSessionButton();
////        appendSessionPage.assertTheOutputURL(expectedOutputURL);
////    }
//
//}
