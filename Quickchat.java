/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Quickchat {
 
     // Variables to store user info
    String username;
    String password;
    String cellPhone;
    String firstName;
    String lastName;

    // Check username - no parameter, uses class variable
    boolean checkUserName() {
        if (username.contains("_") && username.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

   boolean checkPasswordComplexity() {
        if (password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            
            if (c >= 'A' && c <= 'Z') {
                hasCapital = true;
            }
            else if (c >= '0' && c <= '9') {
                hasNumber = true;
            }
            else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        if (hasCapital && hasNumber && hasSpecial) {
            return true;
        } else {
            return false;
        }
    }

    // Check cell phone - no parameter, uses class variable
     boolean checkCellPhoneNumber() {
        if (!cellPhone.startsWith("+27")) {
            return false;
        }
        
        int digitCount = 0;
        for (int i = 3; i < cellPhone.length(); i++) {
            char c = cellPhone.charAt(i);
            if (c >= '0' && c <= '9') {
                digitCount++;
            }
        }
        
        if (digitCount >= 1 && digitCount <= 10) {
            return true;
        } else {
            return false;
        }
    }

    // Register user - returns message about what went wrong or success
    public String registerUser(String user, String pass, String phone) {
        // Store values first
        username = user;
        password = pass;
        cellPhone = phone;
        
        // Check each one and return specific message
        if (checkUserName() == false) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (checkPasswordComplexity() == false) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (checkCellPhoneNumber() == false) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        return "Username successfully captured.";
    }

    // Check login - no parameters, uses class variables and entered values
   boolean loginUser(String enteredUser, String enteredPass) {
        if (username.equals(enteredUser) && password.equals(enteredPass)) {
            return true;
        } else {
            return false;
        }
    }

    // Return login message
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess == true) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

     // Main method to test everything
    public static void main(String[] args) {
     
     Scanner scanner = new Scanner(System.in);
        Quickchat login = new Quickchat();
        
        System.out.println("=== REGISTRATION ===");
        System.out.print("First name: ");
        login.firstName = scanner.nextLine();
        System.out.print("Last name: ");
        login.lastName = scanner.nextLine();
        
        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();
        System.out.print("Cell phone: ");
        String phone = scanner.nextLine();
        
        String result = login.registerUser(user, pass, phone);
        System.out.println(result);
        
        // Only login if all checks passed
        if (result.equals("Username successfully captured.")) {
            System.out.println("Password successfully captured.");
            System.out.println("Cell phone number successfully added.");
            
            System.out.println("\n=== LOGIN ===");
            System.out.print("Username: ");
            String loginUser = scanner.nextLine();
            System.out.print("Password: ");
            String loginPass = scanner.nextLine();
            
            boolean success = login.loginUser(loginUser, loginPass);
            System.out.println(login.returnLoginStatus(success));
        }
        
        scanner.close();
    }
}   
    

