package com.corporateconverter;

import org.springframework.stereotype.Service;

import opennlp.tools.tokenize.SimpleTokenizer;

@Service
public class TextAnalyzer {

    public String[] tokenize(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        SimpleTokenizer tokenizer = SimpleTokenizer.INSTANCE;
        return tokenizer.tokenize(text);
    }
}