package com.ai;

public class OpenAIClient {

    public static String generateResponse(String prompt) {

        return """
        Test Case 1: Verify login with valid email and password.
        Test Case 2: Verify login with invalid password.
        Test Case 3: Verify login with invalid email format.
        Test Case 4: Verify login with empty fields.
        Test Case 5: Verify account lock after 3 failed attempts.
        """;
    }
}