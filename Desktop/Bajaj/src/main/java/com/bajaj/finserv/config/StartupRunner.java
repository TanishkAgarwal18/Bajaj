package com.bajaj.finserv.config;

import com.bajaj.finserv.model.WebhookResponse;
import com.bajaj.finserv.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    
    @Autowired
    private WebhookService webhookService;
    
    // Your actual registration number
    private static final String REG_NO = "22BCE10199";
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 === Bajaj Finserv Health Java Qualifier Started ===");
        System.out.println("📋 Registration Number: " + REG_NO);
        System.out.println("🔢 Last two digits: 99 (ODD) -> Will solve Question 1");
        
        try {
            // Step 1: Generate webhook and get access token
            System.out.println("\n🔄 Step 1: Generating webhook...");
            WebhookResponse webhookResponse = webhookService.generateWebhook();
            
            if (webhookResponse == null) {
                throw new RuntimeException("Failed to get webhook response");
            }
            
            // Step 2: Solve SQL problem and submit solution
            System.out.println("\n🔄 Step 2: Solving SQL problem and submitting solution...");
            webhookService.submitSolution(webhookResponse.getAccessToken(), REG_NO);
            
            System.out.println("\n🎉 === Process completed successfully! ===");
            System.out.println("✅ Your SQL solution has been submitted to Bajaj Finserv Health");
            
        } catch (Exception e) {
            System.err.println("💥 Error during startup process: " + e.getMessage());
            e.printStackTrace();
            System.err.println("\n❌ === Process failed! Check the error above ===");
        }
    }
}