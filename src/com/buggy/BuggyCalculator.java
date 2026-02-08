package com.buggy;

public class BuggyCalculator {
    
    // Code Smell: متغيرات عامة بدون تغليف
    public int result;
    public static int counter = 0;
    
    // Bug: Division by zero potential
    public int divide(int a, int b) {
        return a / b;  // لا يوجد فحص للقسمة على صفر
    }
    
    // High Complexity: تعقيد دوري عالي جداً
    public void performOperations() {
        int x = 0;
        int y = 0;
        int z = 0;
        
        // Nested loops - high cyclomatic complexity
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 10; k++) {
                    if (i > 5) {
                        if (j > 5) {
                            if (k > 5) {
                                x++;
                            } else if (k > 3) {
                                y++;
                            } else if (k > 1) {
                                z++;
                            } else {
                                x--;
                            }
                        } else if (j > 3) {
                            y--;
                        } else {
                            z--;
                        }
                    } else if (i > 3) {
                        x += 2;
                    } else {
                        y += 2;
                    }
                }
            }
        }
        
        result = x + y + z;
    }
    
    // Code Duplication: نفس الكود مكرر
    public int calculateSum1(int a, int b, int c) {
        int sum = 0;
        sum = a + b + c;
        if (sum > 100) {
            sum = sum * 2;
        }
        return sum;
    }
    
    // Code Duplication: نفس الكود مكرر
    public int calculateSum2(int x, int y, int z) {
        int sum = 0;
        sum = x + y + z;
        if (sum > 100) {
            sum = sum * 2;
        }
        return sum;
    }
    
    // Code Duplication: نفس الكود مكرر
    public int calculateSum3(int p, int q, int r) {
        int sum = 0;
        sum = p + q + r;
        if (sum > 100) {
            sum = sum * 2;
        }
        return sum;
    }
}
