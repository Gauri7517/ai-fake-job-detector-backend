package com.gauri.fakejobdetector.service;

import com.gauri.fakejobdetector.detector.JobInfoExtractor;
import com.gauri.fakejobdetector.detector.RegexDetector;
import com.gauri.fakejobdetector.model.JobAnalysis;
import com.gauri.fakejobdetector.model.JobResponse;
import com.gauri.fakejobdetector.repository.JobAnalysisRepository;
import com.gauri.fakejobdetector.validator.JobValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DetectionService {

    @Autowired
    private JobAnalysisRepository repository;

    public JobResponse analyze(String text) {

        JobResponse response = new JobResponse();

        List<String> reasons = new ArrayList<>();
        List<String> recommendations = new ArrayList<>();

        int score = 0;

        // ==========================
        // Empty Validation
        // ==========================
        if (text == null || text.trim().isEmpty()) {

            response.setResult("Invalid Job Description ❌");
            response.setScore(0);

            reasons.add("Job description cannot be empty.");

            response.setReasons(reasons);

            return response;
        }

        text = text.toLowerCase();

        // ==========================
        // Basic Validation
        // ==========================
        if (!JobValidator.isValidJobDescription(text)) {

            response.setResult("Invalid Job Description ❌");
            response.setScore(0);

            reasons.add("Please paste a complete job description.");

            response.setReasons(reasons);

            return response;
        }

        // ==========================
        // Scam Indicators
        // ==========================

        if (RegexDetector.hasPhoneNumber(text)) {
            score += 10;
            reasons.add("Phone number found");
        }

        if (RegexDetector.hasPersonalEmail(text)) {
            score += 25;
            reasons.add("Personal email detected");
        }

        if (text.contains("registration fee")
                || text.contains("processing fee")
                || text.contains("security deposit")
                || text.contains("pay fee")
                || text.contains("fee")) {

            score += 40;
            reasons.add("Registration fee requested");
        }

        if (text.contains("whatsapp")
                || text.contains("telegram")) {

            score += 20;
            reasons.add("Communication via WhatsApp/Telegram");
        }

        if (text.contains("urgent")
                || text.contains("urgent hiring")
                || text.contains("apply immediately")
                || text.contains("limited offer")) {

            score += 10;
            reasons.add("Urgency pressure detected");
        }

        if (text.contains("no experience")
                && (text.contains("salary")
                || text.contains("₹")
                || text.contains("lpa")
                || text.contains("ctc"))) {

            score += 20;
            reasons.add("High salary with no experience");
        }

        if (!text.contains("company")
                && !text.contains("website")) {

            score += 10;
            reasons.add("Company details missing");
        }

        // ==========================
        // Positive Indicators
        // ==========================

        if (text.contains("https://")
                || text.contains("http://")
                || text.contains("www.")) {

            score -= 10;
            reasons.add("Official website found");
        }

        if (text.contains("responsibilities")) {
            score -= 5;
            reasons.add("Responsibilities section found");
        }

        if (text.contains("skills")) {
            score -= 5;
            reasons.add("Skills section found");
        }

        if (text.contains("qualification")) {
            score -= 5;
            reasons.add("Qualification section found");
        }
        if (score < 0)
            score = 0;

        if (score > 100)
            score = 100;

        // ==========================
        // Final Result
        // ==========================

        String result;
        String riskLevel;

        if (score >= 70) {

            result = "Fake Job 🚨";
            riskLevel = "High";

            recommendations.add("Do not pay any registration fee.");
            recommendations.add("Verify the company on LinkedIn.");
            recommendations.add("Apply only through the official website.");
            recommendations.add("Avoid contacting only via WhatsApp.");

        }
        else if (score >= 35) {

            result = "Suspicious Job ⚠️";
            riskLevel = "Medium";

            recommendations.add("Verify recruiter details.");
            recommendations.add("Check company reviews online.");
            recommendations.add("Confirm the official company website.");

        }
        else {

            result = "Real Job ✅";
            riskLevel = "Low";

            recommendations.add("Job appears genuine.");
            recommendations.add("Still verify company details before applying.");

        }
        // ==========================
        // Response
        // ==========================

        response.setResult(result);
        response.setScore(score);
        response.setRiskLevel(riskLevel);
        response.setConfidence(Math.min(98, score + 20));
        response.setReasons(reasons);
        response.setRecommendations(recommendations);

        // Uncomment if JobResponse contains recommendations
        // response.setRecommendations(recommendations);

        // Uncomment if JobResponse contains confidence
        // response.setConfidence(Math.min(98, score + 20));

        // ==========================
        // Save History
        // ==========================

        JobAnalysis job = new JobAnalysis();

        job.setCompanyName(JobInfoExtractor.extractCompany(text));
        job.setJobTitle(JobInfoExtractor.extractJobTitle(text));
        job.setLocation(JobInfoExtractor.extractLocation(text));
        job.setExperience(JobInfoExtractor.extractExperience(text));
        job.setSalary(JobInfoExtractor.extractSalary(text));

        job.setJobDescription(text);
        job.setRiskScore(score);
        job.setResult(result);
        job.setReasons(String.join(", ", reasons));

        repository.save(job);

        return response;
    }
}