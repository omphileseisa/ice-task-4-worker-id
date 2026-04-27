/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.workeridgenerator;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class WorkerIDGenerator {

    public static void main(String[] args) {
        String fullName;
        String sectionName;
        String employeeNumber;
        String accessCode;
        
     Scanner input = new Scanner(System.in);
        System.out.println("Enter fullName: ");
        fullName = input.nextLine();
        System.out.println("Enter sectionName: ");
        sectionName = input.nextLine();
        System.out.println("Enter employeeNumber");
        employeeNumber = input.nextLine();
      
       while(!Utility.validatefullName(fullName)){
           System.out.println("Invalid name.Must contain a space and be longer then 3 characters.");
           fullName = input.nextLine();
       } 
        
        while(!Utility.validatefarmSection(sectionName)){
           System.out.println("Invalid section.Must be at least 3 characters.");
           sectionName = input.nextLine();
           
       } 
        while(!Utility.validateEmployeeNumber(employeeNumber)){
           System.out.println("Invalid employee number.Must contain digitals only.");
           employeeNumber = input.nextLine();
       }
        
       accessCode = Utility.generateAccessCode(employeeNumber, sectionName);
        System.out.println("please re-enter your access code to confirm:");
        accessCode = input.nextLine();
        System.out.println("Access code confirmed!");
    }
       
}
