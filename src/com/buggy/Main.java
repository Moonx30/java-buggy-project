package com.buggy;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        BuggyCalculator calc = new BuggyCalculator();
        calc.performOperations();
        
        BuggyUserManager manager = new BuggyUserManager();
        manager.processUsers();
        
        BuggyFileHandler fileHandler = new BuggyFileHandler();
        fileHandler.readFile("test.txt");
    }
}
