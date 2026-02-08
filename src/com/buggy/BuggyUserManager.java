package com.buggy;

import java.util.*;
import java.sql.*;

public class BuggyUserManager {
    
    private List users = new ArrayList();  // Raw type - code smell
    
    // Security Issue: SQL Injection vulnerability
    public void loginUser(String username, String password) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/db", "root", "password");
            Statement stmt = conn.createStatement();
            
            // SQL Injection vulnerability
            String query = "SELECT * FROM users WHERE username='" + username + 
                          "' AND password='" + password + "'";
            ResultSet rs = stmt.executeQuery(query);
            
            // Bug: Resource leak - connection not closed
            
        } catch (Exception e) {
            e.printStackTrace();  // Code smell: printing stack trace
        }
    }
    
    // Security Issue: Hard-coded credentials
    public void connectToDatabase() {
        String password = "admin123";  // Hard-coded password
        String apiKey = "sk_live_12345678";  // Hard-coded API key
    }
    
    // Bug: Null pointer potential
    public void processUsers() {
        List<String> userList = getUserList();
        for (String user : userList) {  // userList might be null
            System.out.println(user.toUpperCase());
        }
    }
    
    private List<String> getUserList() {
        return null;  // Returns null
    }
    
    // Code Smell: Dead code
    private void unusedMethod() {
        int x = 10;
        int y = 20;
        // This method is never called
    }
    
    // Bug: Infinite loop potential
    public void processData() {
        int counter = 0;
        while (counter < 10) {
            System.out.println("Processing...");
            // Bug: counter never incremented - infinite loop
        }
    }
    
    // Code Smell: Magic numbers
    public int calculateDiscount(int price) {
        if (price > 1000) {
            return price - 150;
        } else if (price > 500) {
            return price - 75;
        } else if (price > 100) {
            return price - 25;
        }
        return price;
    }
}
