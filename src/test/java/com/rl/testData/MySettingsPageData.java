package com.rl.testData;

public class MySettingsPageData {
    public static final String MY_SETTINGS_TXT = "My Settings";
    public static final String YOUR_PROFILE_VISIBILITY_TXT = "Your profile visibility";
    public static final String YOUR_PROFILE_VISIBILITY_DESCRIPTION = "Your profile is visible, increasing\n" + "your chances of being found by\n" + "employers.";
    public static final String YOUR_PROFILE_VISIBILITY_HIDDEN_DESCRIPTION = "Your profile is currently hidden\n" +
            "from employers. Switch to visible\n" +
            "to let employers find you.";
    public static final String CHANGE_YOUR_PASSWORD_TXT = "Change your password";
    public static final String MANAGE_EMAIL_PREFERENCES_TXT = "Manage email preferences";
    public static final String DOWNLOAD_MY_INFORMATION_TXT = "Download my information";
    public static final String DELETE_MY_ACCOUNT_TXT = "Delete my account";
    public static final String CHANGE_YOUR_PASSWORD_DESCRIPTION = "Note: A strong password helps prevent unauthorised access to your account.";
    public static final String MINIMUM_6_CHARACTERS_TXT = "Minimum 6 characters";
    public static final String PLEASE_ENTER_A_PASSWORD = "Please enter a password (min six characters)";
    public static final String DOWNLOAD_MY_INFORMATION_DESCRIPTION = "You can request to download your data, and we will email you a secure link as soon as it is ready.";
    public static final String DOWNLOAD_REQUEST_IN_PROGRESS= "Download Request in Progress";
    public static final String DOWNLOAD_REQUEST_IN_PROGRESS_DESCRIPTION= "You currently have a pending request to download your data. Please check your email or spam folder for the download link.";

    public static final String[][] changeYourPasswordData =
            {
                    {"", "", "","Please enter a password (min six characters)"},
                    {"admin' OR '1'='1", "", "","Please enter a password (min six characters)"},
                    {"123456", "123", "123","Your password is too short (min six characters)"},
                    {"123456", "123456", "123456123","Your passwords do not match"},
                    {"mobiletesting123", "mobileTesting", "mobileTesting","Your old password is incorrect. Please try again"},
            };
}
