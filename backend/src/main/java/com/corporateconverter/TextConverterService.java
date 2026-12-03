package com.corporateconverter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class TextConverterService {

    private final TextAnalyzer textAnalyzer;

    public TextConverterService(TextAnalyzer textAnalyzer) {
        this.textAnalyzer = textAnalyzer;
    }

    public String convertText(String text, String level) {

        if (text == null || text.trim().isEmpty()) {
            return "Please enter some text.";
        }

        String result = text.trim();

        // NLP tokenization step
        String[] tokens = textAnalyzer.tokenize(result);

        if (tokens.length == 0) {
            return "Please enter some text.";
        }

        // Apply rules according to selected level
        if ("Mild".equalsIgnoreCase(level)) {
            result = replaceIgnoreCase(result, "\\b(hey|hi)\\b", "Hello");
            result = replaceIgnoreCase(result, "\\bthanks\\b", "Thank you");
        }

        else if ("Standard".equalsIgnoreCase(level)) {
            result = applyBasicRules(result);
            result = applyStandardRules(result);
        }

        else if ("Extreme".equalsIgnoreCase(level)) {
            result = applyBasicRules(result);
            result = applyExtremeRules(result);
        }

        return result;
    }

    private String applyBasicRules(String text) {
        String result = text;

        result = replaceIgnoreCase(result, "\\b(hey|hi)\\b", "Hello");
        result = replaceIgnoreCase(result, "\\bthanks\\b", "Thank you");

        return result;
    }

    private String applyStandardRules(String text) {
        String result = text;

        result = replaceIgnoreCase(result, "\\bI want\\b", "I would like");
        result = replaceIgnoreCase(result, "\\bI need\\b", "I would appreciate");
        result = replaceIgnoreCase(result, "\\bcan't\\b", "cannot");
        result = replaceIgnoreCase(result, "\\basap\\b", "at your earliest convenience");

        result = replaceIgnoreCase(result, "\\bsend me\\b", "please send me");
        result = replaceIgnoreCase(result, "\\bgive me\\b", "please provide me with");
        result = replaceIgnoreCase(result, "\\btell me\\b", "please let me know");
        result = replaceIgnoreCase(result, "\\bdo this\\b", "please take care of this");

        result = replaceIgnoreCase(result, "\\bI don't know\\b", "I am not certain");
        result = replaceIgnoreCase(result, "\\bI don't understand\\b", "Could you please clarify");

        return result;
    }

    private String applyExtremeRules(String text) {
        String result = text;

        result = replaceIgnoreCase(result, "\\bI want\\b", "I would be grateful if you could provide");
        result = replaceIgnoreCase(result, "\\bI need\\b", "I would appreciate it if you could provide");
        result = replaceIgnoreCase(result, "\\bcan't\\b", "cannot");
        result = replaceIgnoreCase(result, "\\basap\\b", "at your earliest convenience");

        result = replaceIgnoreCase(result, "\\bsend me\\b", "Could you please provide me with");
        result = replaceIgnoreCase(result, "\\bgive me\\b", "Could you please provide me with");
        result = replaceIgnoreCase(result, "\\btell me\\b", "Could you please let me know");
        result = replaceIgnoreCase(result, "\\bdo this\\b", "Could you please take care of this");

        result = replaceIgnoreCase(result, "\\bI don't know\\b", "I am not certain");
        result = replaceIgnoreCase(result, "\\bI don't understand\\b", "Could you please clarify");
        result = replaceIgnoreCase(result, "\\bthanks\\b", "Thank you for your assistance");

        return result;
    }

    private String replaceIgnoreCase(String text, String pattern, String replacement) {
        return Pattern.compile(pattern, Pattern.CASE_INSENSITIVE)
                .matcher(text)
                .replaceAll(Matcher.quoteReplacement(replacement));
    }
}