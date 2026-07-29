package com.gauri.fakejobdetector.detector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class RegexDetector {

	public static boolean hasPhoneNumber(String text) {

	    Pattern pattern = Pattern.compile("(\\+91[- ]?)?[6-9]\\d{9}");
	    Matcher matcher = pattern.matcher(text);

	    return matcher.find();
	}

	public static boolean hasPersonalEmail(String text) {

	    Pattern pattern = Pattern.compile(
	        "[a-zA-Z0-9._%+-]+@(gmail|yahoo|hotmail|outlook)\\.com"
	    );

	    Matcher matcher = pattern.matcher(text);

	    return matcher.find();
	}

    public static boolean hasOfficialWebsite(String text) {
        return false;
    }

    public static boolean hasWhatsAppLink(String text) {
        return false;
    }

    public static boolean hasTelegramLink(String text) {
        return false;
    }
}