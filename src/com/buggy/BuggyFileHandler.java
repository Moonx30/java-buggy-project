package com.buggy;

import java.io.*;
import java.util.*;

public class BuggyFileHandler {
    
    // Bug: Resource leak - file not closed
    public void readFile(String filename) {
        try {
            FileInputStream fis = new FileInputStream(filename);
            BufferedReader br = new BufferedReader(new InputStreamReader(fis));
            String line = br.readLine();
            System.out.println(line);
            // Bug: Resources not closed
        } catch (Exception e) {
            // Code Smell: Empty catch block
        }
    }
    
    // Bug: Array index out of bounds potential
    public void processArray() {
        int[] numbers = new int[5];
        for (int i = 0; i <= 10; i++) {  // Bug: i goes beyond array length
            numbers[i] = i * 2;
        }
    }
    
    // Code Smell: Too many parameters
    public void createUser(String name, String email, String phone, String address, 
                          String city, String country, String zipCode, int age, 
                          String gender, String occupation) {
        // Method with too many parameters
    }
    
    // Code Smell: Long method
    public void longMethod() {
        System.out.println("Line 1");
        System.out.println("Line 2");
        System.out.println("Line 3");
        System.out.println("Line 4");
        System.out.println("Line 5");
        System.out.println("Line 6");
        System.out.println("Line 7");
        System.out.println("Line 8");
        System.out.println("Line 9");
        System.out.println("Line 10");
        System.out.println("Line 11");
        System.out.println("Line 12");
        System.out.println("Line 13");
        System.out.println("Line 14");
        System.out.println("Line 15");
        System.out.println("Line 16");
        System.out.println("Line 17");
        System.out.println("Line 18");
        System.out.println("Line 19");
        System.out.println("Line 20");
        System.out.println("Line 21");
        System.out.println("Line 22");
        System.out.println("Line 23");
        System.out.println("Line 24");
        System.out.println("Line 25");
        System.out.println("Line 26");
        System.out.println("Line 27");
        System.out.println("Line 28");
        System.out.println("Line 29");
        System.out.println("Line 30");
    }
    
    // Bug: Comparison with == instead of .equals()
    public boolean compareStrings(String str1, String str2) {
        return str1 == str2;  // Bug: should use .equals()
    }
}
