package com.pdfparser.functions;

import com.microsoft.azure.functions.annotation.*;
import com.microsoft.azure.functions.*;
import net.sourceforge.tess4j.Tesseract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

@Component
public class OCRParserFn {

    @Autowired
    private Tesseract ocrTesseract;

    @FunctionName("OCRParserFn")
    @StorageAccount("AzureWebJobsStorage")
    public void run(
        @BlobTrigger(name = "content", path = "ocrcontainer/{name}", dataType = "binary") byte[] content,
        @BindingName("name") String name,
        final ExecutionContext context
    )  {
        try {
            ByteArrayInputStream bis = new ByteArrayInputStream(content);
            BufferedImage bufferedImage = ImageIO.read(bis);
            String textContent = ocrTesseract.doOCR(bufferedImage);
            context.getLogger().info("OCR text: " + textContent);
        } catch (Exception ex) {
            context.getLogger().info("Error while parsing OCR image: " + ex.getMessage());
        }
    }
}
