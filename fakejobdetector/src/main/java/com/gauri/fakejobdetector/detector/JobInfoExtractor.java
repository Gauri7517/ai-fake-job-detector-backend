package com.gauri.fakejobdetector.detector;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JobInfoExtractor {

    // Extract Company
    public static String extractCompany(String text) {

        Pattern pattern = Pattern.compile(
                "company\\s*:?\\s*(.+)",
                Pattern.CASE_INSENSITIVE);

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Unknown";
    }

    // Extract Job Title
    public static String extractJobTitle(String text) {

        Pattern pattern = Pattern.compile(
                "^(.*?)\\n",
                Pattern.MULTILINE);

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Analyzed Job";
    }

    // Extract Location
    public static String extractLocation(String text) {

        Pattern pattern = Pattern.compile(
                "location\\s*:?\\s*(.+)",
                Pattern.CASE_INSENSITIVE);

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Not Available";
    }

    // Extract Experience
    public static String extractExperience(String text) {

        Pattern pattern = Pattern.compile(
                "experience\\s*:?\\s*(.+)",
                Pattern.CASE_INSENSITIVE);

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Not Available";
    }
 // Extract Salary
    public static String extractSalary(String text) {

        Pattern pattern = Pattern.compile(
                "(?i)(salary|ctc|compensation|package)\\s*:?\\s*(₹\\s?[\\d,.]+\\s*(-|to)\\s*₹?\\s?[\\d,.]+\\s*(lpa|lac|lakhs|per annum)?)"
                + "|"
                + "(₹\\s?[\\d,.]+\\s*(-|to)\\s*₹?\\s?[\\d,.]+\\s*(lpa|lac|lakhs|per annum))"
                + "|"
                + "(₹\\s?[\\d,.]+\\s*(lpa|lac|lakhs|per annum))"
        );

        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return matcher.group().trim();
        }

        return "Not Available";
    }

}