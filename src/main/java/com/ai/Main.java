package com.ai;

public class Main {

    public static void main(String[] args) {

        String prompt = "Generate test cases for login functionality.";

        String response = OpenAIClient.generateResponse(prompt);

        System.out.println("==========================================");
        System.out.println("      AI-BASED TEST CASE GENERATOR        ");
        System.out.println("==========================================\n");

        System.out.println("User Story:");
        System.out.println(prompt);
        System.out.println("\n------------------------------------------\n");

        System.out.println("Generated Test Cases:\n");
        System.out.println(response);

        System.out.println("\n==========================================");
        System.out.println("      Execution Completed Successfully     ");
        System.out.println("==========================================");
    }
}