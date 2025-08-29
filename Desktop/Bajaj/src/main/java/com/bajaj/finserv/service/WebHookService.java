package com.bajaj.finserv.service;

import com.bajaj.finserv.model.WebhookRequest;
import com.bajaj.finserv.model.WebhookResponse;
import com.bajaj.finserv.model.SolutionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {
    
    private static final String GENERATE_WEBHOOK_URL = 
        "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    
    private static final String SUBMIT_SOLUTION_URL = 
        "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
    
    @Autowired
    private SqlSolverService sqlSolverService;
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    /**
     * Generate webhook and get access token
     */
    public WebhookResponse generateWebhook() {
        try {
            // TODO: REPLACE WITH YOUR ACTUAL DETAILS
            WebhookRequest request = new WebhookRequest(
                "Tanishk Agarwal",              // ← REPLACE WITH YOUR ACTUAL NAME
                "22BCE10199",                  // ✅ Your registration number
                "tanishkagarwal652@gmail.com"       // ← REPLACE WITH YOUR ACTUAL EMAIL
            );
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<WebhookRequest> httpEntity = new HttpEntity<>(request, headers);
            
            // Make POST request
            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                GENERATE_WEBHOOK_URL,
                HttpMethod.POST,
                httpEntity,
                WebhookResponse.class
            );
            
            WebhookResponse webhookResponse = response.getBody();
            System.out.println("✅ Webhook generated successfully!");
            System.out.println("📍 Webhook URL: " + webhookResponse.getWebhook());
            System.out.println("🔑 Access Token: " + webhookResponse.getAccessToken());
            
            return webhookResponse;
            
        } catch (Exception e) {
            System.err.println("❌ Error generating webhook: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to generate webhook", e);
        }
    }
    
    /**
     * Submit SQL solution to webhook
     */
    public void submitSolution(String accessToken, String regNo) {
        try {
            // Solve SQL problem based on regNo (22BCE10199 = ODD -> Question 1)
            String sqlSolution = sqlSolverService.solveSqlProblem(regNo);
            
            System.out.println("🔍 RegNo Analysis: " + regNo + " (Last 2 digits: 99 - ODD -> Question 1)");
            System.out.println("📝 SQL Solution to submit:");
            System.out.println(sqlSolution);
            
            // Prepare solution request
            SolutionRequest solutionRequest = new SolutionRequest(sqlSolution);
            
            // Prepare headers with JWT token
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);  // JWT token
            
            HttpEntity<SolutionRequest> httpEntity = new HttpEntity<>(solutionRequest, headers);
            
            // Submit solution
            ResponseEntity<String> response = restTemplate.exchange(
                SUBMIT_SOLUTION_URL,
                HttpMethod.POST,
                httpEntity,
                String.class
            );
            
            System.out.println("✅ Solution submitted successfully!");
            System.out.println("📊 Response Status: " + response.getStatusCode());
            System.out.println("📋 Response Body: " + response.getBody());
            
        } catch (Exception e) {
            System.err.println("❌ Error submitting solution: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to submit solution", e);
        }
    }
}