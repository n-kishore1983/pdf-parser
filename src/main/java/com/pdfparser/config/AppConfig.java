package com.pdfparser.config;

import net.sourceforge.tess4j.Tesseract;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${ocr.tesseract.datapath}")
    private String ocrDataPath;

    @Bean
    public PDFTextStripper pdfTextStripper() {
        return new PDFTextStripper();
    }

    @Bean
    public Tesseract ocrTesseract() {
        System.setProperty("jna.library.path", "/opt/homebrew/lib");
        Tesseract tesseract = new Tesseract();
        tesseract.setDatapath(ocrDataPath);
        tesseract.setLanguage("English");
        return tesseract;
    }

}
