package com.pdfparser.controller;

import com.pdfparser.domain.PolicyDetails;
import com.pdfparser.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadPdf(@RequestParam("file") MultipartFile file) {
        if(file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }
        try {
            String fileName = file.getOriginalFilename();
            PolicyDetails policyDetails = pdfService.parsePdf(file);
            return ResponseEntity.ok().body(policyDetails);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to upload file: "+e.getMessage());
        }
    }

}
