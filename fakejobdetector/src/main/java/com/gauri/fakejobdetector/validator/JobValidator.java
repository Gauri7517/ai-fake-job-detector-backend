package com.gauri.fakejobdetector.validator;

public class JobValidator {

    public static boolean isValidJobDescription(String text) {

        if (text == null || text.trim().isEmpty()) {
            return false;
        }

        text = text.toLowerCase().trim();

        // Minimum 10 words
        int wordCount = text.split("\\s+").length;
        if (wordCount < 10) {
            return false;
        }

        // Job related OR scam related keywords
        String[] keywords = {
                "job",
                "company",
                "salary",
                "experience",
                "skills",
                "qualification",
                "responsibilities",
                "requirements",
                "location",
                "apply",
                "hiring",
                "work from home",
                "urgent",
                "registration fee",
                "fee",
                "whatsapp",
                "telegram",
                "interview",
                "vacancy"
        };

        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }

        return false;
    }
}