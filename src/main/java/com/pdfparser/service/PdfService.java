package com.pdfparser.service;

import com.pdfparser.domain.PolicyDetails;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
public class PdfService {

    @Autowired
    private PDFTextStripper pdfTextStripper;

    public PolicyDetails parsePdf(MultipartFile file) throws Exception {
        PolicyDetails policyDetails = null;
        try {
            PDDocument pdDocument = Loader.loadPDF(file.getBytes());
            if(pdDocument != null && pdDocument.isEncrypted()) {
                throw new Exception("PDF document is encrypted");
            }
            String pdfText = pdfTextStripper.getText(pdDocument);
//            log.info(pdfText);
            String referenceNumberText = matchPattern("Reference # [A-Z0-9]*", pdfText);
            String referenceNumber = extractByDelimeter(referenceNumberText, "#");
            String policyNumberText = matchPattern("Policy # [A-Z0-9]*", pdfText);
            String policyNumber = extractByDelimeter(policyNumberText, "#");
            String loanNumberText = matchPattern("Loan # [A-Z0-9]*", pdfText);
            String loanNumber = extractByDelimeter(loanNumberText, "#");
            policyDetails = new PolicyDetails(referenceNumber, policyNumber, loanNumber);
        } catch (Exception e) {
            log.error("Error while parsing pdf due to {}", e.getMessage());
            throw e;
        }
        return policyDetails;
    }

    private String matchPattern(String regEx, String text) {
        Pattern pattern = Pattern.compile(regEx);
        Matcher matcher = pattern.matcher(text);
        return matcher.find() ? matcher.group() : null;
    }

    private String extractByDelimeter(String text, String delimeter) {
        if(text != null && text.split(delimeter).length > 1) {
            return text.split(delimeter)[1].trim();
        }
        return text;
    }
}
