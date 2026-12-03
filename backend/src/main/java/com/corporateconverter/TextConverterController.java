package com.corporateconverter;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class TextConverterController {

    private final TextConverterService textConverterService;

    public TextConverterController(TextConverterService textConverterService) {
        this.textConverterService = textConverterService;
    }

    @PostMapping("/convert")
    public String convert(@RequestBody TextRequest request) {
        return textConverterService.convertText(
                request.getText(),
                request.getLevel());
    }
}