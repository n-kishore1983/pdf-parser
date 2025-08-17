package com.pdfparser.functions;

import com.microsoft.azure.functions.annotation.*;
import com.microsoft.azure.functions.*;
import org.springframework.stereotype.Component;

@Component
public class PdfQueueFn {

    @FunctionName("PdfQueueFn")
    public void run(
        @QueueTrigger(name = "message", queueName = "pdf-queue", connection = "AzureWebJobsStorage") String message,
        final ExecutionContext context
    ) {
        context.getLogger().info("Java Queue trigger function processed a message: " + message);
    }
}
