package com.quickchat;

import java.util.Scanner;

public class Login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;

    public Login() {
        // default
    }

    // basic registration helper (not used in automated tests)
    public String registerUser(String username, String password, String cellNumber, String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }
        this.username = username;
        this.password = password;
        return "User has been registered successfully.";
    }

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\\\\\":{}|<>].*");
        boolean longEnough = password.length() >= 8;
        return hasUpper && hasNumber && hasSpecial && longEnough;
    }

    public boolean checkCellPhoneNumber(String number) {
        return number.matches("\\+27[0-9]{9}");
    }

    // Interactive login used by Main
    public boolean loginUser() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username to login: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();

        boolean ok = (this.username != null && this.username.equals(u) && this.password.equals(p));
        if (ok) {
            System.out.println("Welcome " + (firstName==null?"":firstName) + " " + (lastName==null?"":lastName) + ", it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
        return ok;
    }

    // For tests we might set credentials directly
    public void setCredentials(String username, String password, String fn, String ln) {
        this.username = username; this.password = password; this.firstName=fn; this.lastName=ln;
    }
}
