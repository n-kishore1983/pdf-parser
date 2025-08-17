package com.pdfparser.functions;

import com.microsoft.azure.functions.annotation.*;
import com.microsoft.azure.functions.*;
import com.pdfparser.domain.PolicyDetails;
import com.pdfparser.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class PdfParserFn {


    @Autowired
    private PdfService pdfService;

    @FunctionName("PdfParserFn")
    @StorageAccount("AzureWebJobsStorage")
    public void run(
        @BlobTrigger(name = "content", path = "pdfcontainer/{name}", dataType = "binary") byte[] content,
        @BindingName("name") String name,
        final ExecutionContext context
    ) {
        context.getLogger().info("Java Blob trigger function processed a blob. Name: " + name + "\n  Size: " + content.length + " Bytes");
        try {
            PolicyDetails policyDetails = pdfService.parsePdf(content);
            context.getLogger().info("Policy details: " + policyDetails);
        } catch (Exception e) {
            context.getLogger().info("Error while processing PDF document: " + e.getMessage());
        }
    }
}
