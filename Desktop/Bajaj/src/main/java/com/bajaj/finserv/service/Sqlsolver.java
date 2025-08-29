package com.bajaj.finserv.service;

import org.springframework.stereotype.Service;

@Service
public class SqlSolverService {
    
    /**
     * Determines which SQL question to solve based on regNo
     * Odd last two digits -> Question 1
     * Even last two digits -> Question 2
     */
    public String solveSqlProblem(String regNo) {
        int lastTwoDigits = extractLastTwoDigits(regNo);
        
        if (lastTwoDigits % 2 == 1) {
            // Odd - Question 1
            return solveQuestion1();
        } else {
            // Even - Question 2
            return solveQuestion2();
        }
    }
    
    private int extractLastTwoDigits(String 22BCE10199) {
        // Extract last two digits from registration number
        if (regNo == null || regNo.length() < 2) {
            return 0;
        }
        
        String lastTwo = regNo.substring(Math.max(0, regNo.length() - 2));
        try {
            return Integer.parseInt(lastTwo);
        } catch (NumberFormatException e) {
            // If last two characters are not digits, extract digits from the string
            String digits = regNo.replaceAll("[^0-9]", "");
            if (digits.length() >= 2) {
                String lastTwoDigitsStr = digits.substring(digits.length() - 2);
                return Integer.parseInt(lastTwoDigitsStr);
            }
            return 0;
        }
    }
    
    private String solveQuestion1() {
        // Question 1 Solution (Odd regNo) - Find highest salary not paid on 1st day of month
        // For RegNo: 22BCE10199 (Last two digits: 99 - ODD)
        return """
            SELECT 
                p.AMOUNT as SALARY,
                CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) as NAME,
                FLOOR(DATEDIFF(CURDATE(), e.DOB) / 365.25) as AGE,
                d.DEPARTMENT_NAME
            FROM PAYMENTS p
            INNER JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID
            INNER JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID
            WHERE DAY(p.PAYMENT_TIME) != 1
            ORDER BY p.AMOUNT DESC
            LIMIT 1;
            """;
    }
    
    
}