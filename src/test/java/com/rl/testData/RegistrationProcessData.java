package com.rl.testData;

import org.testng.annotations.DataProvider;

public class RegistrationProcessData {

    public static final String REGISTER_PAGE_TITLE = "Register as a Candidate";
    public static final String TERMS_CONDITIONS_PAGE_TITLE = "Resume-Library Terms & Conditions";
    public static final String PRIVACY_POLICY_PAGE_TITLE = "Resume-Library Privacy Policy";
    public static final String TERMS_CONDITIONS_SUB_TEXT = "1. General Terms";
    public static final String REGISTER_HERE_LNK = "Register here";
    public static final String LOGIN_HERE_LNK = "Login here";
    public static final String ALREADY_HAVE_AN_ACCOUNT_TEXT = "Already have an account? ";
    public static final String MINIMUM_6_CHARACTERS_TEXT = "Minimum 6 characters";
    public static final String TERMS_CONDITION_TEXT = "By registering with Resume-Library you agree to our ";
    public static final String REPLACE = "Replace";
    public static final String RESUME_UPLOADED = "Resume uploaded";
    public static final String RESUME_IS_REQUIRED = "Resume is required";
    public static final String FILE_LARGE_ERROR_MESSAGE = "The file is too large. 10MB maximum";
    public static final String AVAILABILITY_DD_TEXT = "Availability/Notice period";
    public static final String THIS_EMAIL_ALREADY_EXISTS = "This email already exists. Please login";
    public static final String WILLING_TO_TRAVEL_DD_TEXT = "Willing to travel…";
    public static final String WILLING_TO_RELOCATE_DD_TEXT = "Willing to relocate";
    public static final String EXPECTED_SALARY_DD_TEXT = "Expected salary";
    public static final String RL_TEXT_TXT = "rl_text.txt";
    public static final String RESUME_OVERSIZED_DOCX = "resume-oversized.docx";
    public static final String CV2_PDF = "cv2.pdf";
    public static final String RL_EMPTY_DATA_TXT = "rl_EmptyData.txt";
    public static final String BACK_TO_SEARCH_RESULTS = "Back to search results";
    public static final String COMPLETE_PROFILE = "Complete Profile";
    public static final String YOUR_APPLICATION_HAS_BEEN_SENT = "Your application has been sent";
    public static final String YOUR_APPLIED_FOR_TEXT = "your applied for:";


    public static final String[][] emailPasswordData =
            {
                // Invalid email cases
                {"candidate", "", "Please enter a valid email address", "Please enter a password (min six characters)"},
                {"test01resume-library.com", "", "Please enter a valid email address", "Please enter a password (min six characters)"},
                {"test01@.com", "", "Please enter a valid email address", "Please enter a password (min six characters)"},
                {"test01@resume-library.c", "", "Please enter a valid email address", "Please enter a password (min six characters)"},
                {"test01@resume-lib!-rary.com", "", "Please enter a valid email address", "Please enter a password (min six characters)"},
                {"test01..@resume-lib!-rary.com", "", "Please enter a valid email address", "Please enter a password (min six characters)"},
                {"test01resume-library..com", "pass123", "Please enter a valid email address", ""},
                {"@resume-library.com", "Pass word1!", "Please enter a valid email address", ""},
                {"test01  resume-library.com", "Password1", "Please enter a valid email address", ""},
                {".test@resume-library.com", "Password!", "Please enter a valid email address", ""},
                {"t!est@resume-library.com", "", "Please enter a password (min six characters)", ""},
                {"Test@resume-library.com", "", "Please enter a password (min six characters)", ""},
                {"test1234567890@averylongdomainname.com", "", "Please enter a password (min six characters)", ""},

                // SQL Injection attempt
                {"admin' OR '1'='1", "", "Please enter a valid email address", ""},

                // Numeric email
                {"123456", "", "Please enter a valid email address", ""},

                // Empty email
                {"", "123456", "Please enter a valid email address", ""},

                // Valid email and short password
                {"testers+candidate@resume-library.com", "12", "Password is too short (min six characters)", ""}
            };

    public static final String[][] uploadResumeData =
            {
                    {"test-cv.docx"},
                    {"rl_text.txt"},
                    {"rl.rtf"},
                    {"cv-library-doc.doc"},
                    {"rl.odt"}
                  //  {"rl.wps"}
            };

    @DataProvider(name = "successfullRegistrationData")
    public Object[][] registrationData() {
        return new Object[][] {
                { "Mobile","Automation","10010","+12053274506","Test Analyst","$20,001 - $30,000",2 ,"2 Weeks","Up to 3 miles","Yes","No" }
        };
    }
    @DataProvider(name = "page3RegistrationData")
    public Object[][] page3RegistrationData() {
        return new Object[][] {
                { "Mobile","Automation","10010","+12053274506","Test Analyst","$20,001 - $30,000",2}
        };
    }
    public static final String[][] availabilityDropDownValues =
            {
                    {"1 Week","2 Weeks","3 Weeks","1 Month","2 Months","3 Months+"}
            };
    public static final String[][] willingToTravelDropDownValues =
            {
                    {"Up to 2 miles","Up to 3 miles","Up to 5 miles","Up to 10 miles","Up to 15 miles","Up to 20 miles",
                            "Up to 25 miles","Up to 30 miles","Up to 35 miles","Up to 40 miles","Up to 50 miles","Up to 60 miles",
                            "Up to 100 miles","Up to 150 miles","Up to 200 miles","Up to 250 miles"
                    }
            };
    public static final String[][] relocateOrDriversLicenseDropDownValues =
            {
                    {"Yes","No"}
            };

}
