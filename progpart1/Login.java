/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progpart1;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class Login {
  
    // ── Fields ──────────────────────────────────────────────
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    // ── Constructor ─────────────────────────────────────────
    public Login(String firstName, String lastName,
                 String username, String password,
                 String cellPhoneNumber) {
        this.firstName       = firstName;
        this.lastName        = lastName;
        this.username        = username;
        this.password        = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // ── Method 1 ────────────────────────────────────────────
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // ── Method 2 ────────────────────────────────────────────
    public boolean checkPasswordComplexity() {
        if (password.length() < 8) return false;
        boolean hasUpper   = password.chars().anyMatch(Character::isUpperCase);
        boolean hasDigit   = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecial = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
        return hasUpper && hasDigit && hasSpecial;
    }

    // ── Method 3 ────────────────────────────────────────────
    public boolean checkCellPhoneNumber() {
        // Regex source: https://stackoverflow.com/a/23299989 (adapted for SA +27)
        String regex = "^\\+27[0-9]{9}$";
        return cellPhoneNumber.matches(regex);
    }

    // ── Method 4 ────────────────────────────────────────────
    public String registerUser() {
        if (!checkUserName())
            return "Username is not correctly formatted; please ensure that your " +
                   "username contains an underscore and is no more than five characters in length.";
        if (!checkPasswordComplexity())
            return "Password is not correctly formatted; please ensure that the password contains " +
                   "at least eight characters, a capital letter, a number, and a special character.";
        if (!checkCellPhoneNumber())
            return "Cell phone number incorrectly formatted or does not contain international code.";
        return "Registration successful.";
    }

    // ── Method 5 ────────────────────────────────────────────
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername)
            && this.password.equals(enteredPassword);
    }

    // ── Method 6 ────────────────────────────────────────────
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword))
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        return "Username or password incorrect, please try again.";
    }

    // ── main() ──────────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Banner
        System.out.println("#===========================================#");
        System.out.println("#           QUICKCHAT — REGISTER MENU         #");
        System.out.println("#===========================================#");
        System.out.println("");

        // Menu
        System.out.println("Please select an option:");
        System.out.println("  1) Register");
        System.out.println("  2) Login");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.println("\n-- Registration --");
                System.out.print("First name: ");   String first = scanner.nextLine();
                System.out.print("Last name: ");    String last  = scanner.nextLine();
                System.out.print("Username: ");     String uname = scanner.nextLine();
                System.out.print("Password: ");     String pass  = scanner.nextLine();
                System.out.print("Cell (+27...): "); String cell  = scanner.nextLine();
                Login user = new Login(first, last, uname, pass, cell);
                System.out.println(user.registerUser());
                break;
            case 2:
                System.out.println("Login coming soon. Please register first!");
                break;
            default:
                System.out.println("Invalid option. Please enter 1 or 2.");
                break;
        }

        scanner.close();
    }

}
    

