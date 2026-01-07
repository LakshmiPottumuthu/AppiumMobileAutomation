package com.rl.testData;


public class LoginPageData {
    public static final String FORGOTTEN_YOUR_PASSWORD_LNK = "Forgotten your password?";
    public static final String CHANGE_YOUR_MIND_LNK = "Changed your mind? Back to login";
    public static final String CONFIRM_YOUR_EMAIL = "Confirm your email";
    public static final String RESET_YOUR_PASSWORD_PAGE_TXT = "Enter your email address and we will send you an email to reset your password.";
    public static final String RESET_YOUR_PASSWORD_TXT = "Reset your password";
    public static final String CHECK_YOUR_EMAIL_TXT = "Check your email";
    public static final String PASSWORD_RESET_LNK_TXT = "Check your email for a password reset link.";
    public static final String ENTER_VALID_EMAIL_ADDRESS_TXT = "Please enter a valid email address";
    public static final String CANDIDATE_LOGIN_TEXT = "Candidate Login";
    public static final String ENTER_AN_EMAIL_OR_PHONE_NUMBER = "Enter an email or phone number";
    public static final String CREATE_ACCOUNT = "Create account";
    public static final String FORGOT_EMAIL = "Forgot email?";
    public static final String FIND_YOUR_EMAIL = "Find your email";
    public static final String ENTER_RECOVERY_EMAIL_PHONE_NUMBER = "Enter your phone number or recovery email";
    public static final String CONTINUE_WITH_GOOGLE = "Continue with Google";
    public static final String VERIFY_ITS_YOU = "Verify it's you";
    public static final String SIGN_IN = "Sign in";

    public static final String[][] loginData =
            {
                    // Invalid email  and password cases
                    {"candidate", "", "Please enter a valid email address", "Please enter your password"},
                    {"admin' OR '1'='1", "", "Please enter a valid email address", "Please enter your password"},
                    {"123456", "", "Please enter a valid email address", "Please enter your password"},
                    {"bob@gmail.com", "123456", "Incorrect email or password. Please try again.", ""},
                    {"test01@resume-lib!-rary.com", "", "Please enter a valid email address", "Please enter your password"},
                    {"", "123456", "Please enter a valid email address", ""},
                    {"testers+candidate@resume-library.com", "123", "", "Your password is too short (min six characters)"},
                    {"testers+candidate@resume-library.com", "123456", "Incorrect email or password. Please try again.", ""},
            };
}
