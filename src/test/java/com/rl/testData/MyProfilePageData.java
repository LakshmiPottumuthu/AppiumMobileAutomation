package com.rl.testData;

import org.testng.annotations.DataProvider;

public class MyProfilePageData {
    public static final String MY_PROFILE_TXT = "My Profile";
    public static final String REPLACE_RESUME_TXT = "Replace resume";
    public static final String PERSONAL_DETAILS_TXT = "Personal Details";
    public static final String EMPLOYEMENT_DETAILS_TXT = "Employment Details";
    public static final String CITY_VALUE = "New York City, NY";
    public static final String EDUCATIONLEVEL_VALUE = "College Coursework Completed";
    public static final String YEARS_OF_EXPERIENCE_VALUE = "1-2 years";
    public static final String AUTHORIZATION_TO_WORK_IN_THE_US = "I am authorized to work in this country for any employer";
    public static final String DESIRED_JOB_TITLE = "Test Manager";
    public static final String FIRSTNAME = "app";
    public static final String LASTNAME = "test";
    public static final String  ZIPCODE= "10001";
    public static final String CONTACT_NUMBER = "+12345678901";
    public static final int  FIRSTNAME_MAX_LENGTH= 20;
    public static final int  LASTNAME_MAX_LENGTH= 25;
    public static final int  CONTACT_NUMBER_MAX_LENGTH= 15;
    public static final int  CITY_STATE_MAX_LENGTH= 50;
    public static final String CURRENT_JOB_TITLE = "test engineer";
    public static final String SALARY = "$50,001 - $60,000";
    public static final String WILLING_TO_RELOCATE_DD_TEXT = "Willing to relocate";
    public static final String WILLING_TO_TRAVEL_DD_TEXT = "Willing to travel";
    public static final String EXPECTED_SALARY_TEXT = "Expected salary";
    public static final String NOT_WILLING_TO_RELOCATE_TEXT = "Not willing to relocate";
    public static final String DRIVING_LICENSE_TEXT = "Has driver's license";
    public static final String NO_DRIVING_LICENSE_TEXT = "No driver's license";
    public static final String PERMANANT_JOB = "Permanent";
    public static final String TEMPORARY_JOB = "Temporary";
    public static final String CONTRACT_JOB = "Contract";
    public static final String PART_TIME_JOB = "Part Time";
    public static final String APPRENTICESHIP_JOB = "Apprenticeship";


    @DataProvider(name = "personalDetailsData")
    public Object[][] page3RegistrationData() {
        return new Object[][] {
                { "Mobile","Automation","10010","+12053274506","Test Analyst","$20,001 - $30,000",2}
        };
    }
    @DataProvider(name = "EmploymentDetailsData")
    public Object[][] registrationData() {
        return new Object[][]{
                {"Mobile", "Automation", "10010", "+12053274506", "Test Analyst", "$20,001 - $30,000", "Test Manager", 2, "Up to 2 miles", "Yes", "No", "I am authorized to work in this country for any employer"},
                {"Mobile", "Automation", "10010", "+12053274506", "Test Analyst", "$20,001 - $30,000", "Test Manager", 4, "Up to 3 miles", "No", "Yes", "I am authorized to work in this country for my present employer only"},
                {"Mobile", "Automation", "10010", "+12053274506", "Test Analyst", "$20,001 - $30,000", "Test Manager", 1, "Up to 5 miles", "Yes", "No", "I require sponsorship to work in this country"},
                {"Mobile", "Automation", "10010", "+12053274506", "Test Analyst", "$20,001 - $30,000", "Test Manager", 3, "Up to 10 miles", "No", "Yes", "I am authorized to work in this country for my present employer only"},
        };
    }
    public static final String[] willingToTravelDropDownValues =
            {"Up to 2 miles", "Up to 3 miles", "Up to 5 miles", "Up to 10 miles", "Up to 15 miles", "Up to 20 miles",
                    "Up to 25 miles", "Up to 30 miles", "Up to 35 miles", "Up to 40 miles", "Up to 50 miles", "Up to 60 miles", "Up to 100 miles", "Up to 150 miles", "Up to 200 miles", "Up to 250 miles"
            };
    public static final String[] relocateOrDriversLicenseDropDownValues =

            {"Yes", "No"};

    public static final String[] employmentDetailsErrorMessages =

            {"Please enter your current/previous job title", "Please select your work authorization status","Please select at least one job type"};

    public static final String[] authorizationToWorkInUS =
            {"Less than 1 year","1-2 years","3-5 years","6-10 years","More than 10 years"};
    public static final String[] educationLevelDropDownValues =

                    {"High School Coursework Completed","College Coursework Completed","Vacational","Certification","Bachelor's Degree","Professional","Master's Degree","Doctorate"};

    public static final String[] yearsOfExperienceDropDownValues =

                    {"Less than 1 year","1-2 years","3-5 years","6-10 years","More than 10 years"};
    public static final String[] invalidPersonalDetails =
            {"jdkhfajgfdhfvsgvfgsdvgdfgshjhs","jhashdgfgsfgsggggggh","jdshjgjahhfdgfgsfsgsh", "kjshdjhsdhghafdhg"};

    public static final String[] personalDetailsErrorMessages =
            {"Please enter your first name","Please enter your last name","Please enter your Zip code","Please enter your contact number"};
}
