 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progpart1;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class ProgPart1 {

    public static void main(String[] args) {
        
         Scanner scanner = new Scanner(System.in);  
         
    //Variables go here
    
    String firstName;
    String lastName;
    String username;
    String password;
    String cellPhoneNumber;
    

  
        System.out.print("Enter first name: ");
        firstName = scanner.nextLine();
        
        System.out.print("Enter last name: ");
        lastName = scanner.nextLine();
        
        System.out.print("Enter username: ");
        username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        password = scanner.nextLine();
        
        System.out.print("Enter cell number: ");
        cellPhoneNumber = scanner.nextLine();
        
        // Check username rule: contains _ and <= 5 chars
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured");
        } else {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.");
        }
        
        scanner.close();
    }
}
   
    
            


