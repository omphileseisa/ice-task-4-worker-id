/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.workeridgenerator;

/**
 *
 * @author lab_services_student
 */
public class Utility {
    public static boolean validatefullName(String fullName){
        if(fullName.contains(" ") && fullName.length() > 3 ){
            return true;
            
        }else{
            return false;
        }
       
    }
   public static boolean validatefarmSection(String sectionName){
       if(sectionName.length()>=3){
           return true;
       } else{
           return false;
       }     
        }
   
   public static boolean validateEmployeeNumber(String employeeNumber){
       for(int i = 0; i < employeeNumber.length();i++){
           if(!Character. isDigit(employeeNumber.charAt(i))){
               return false;
           }
              
            }
       return true;
       }
          
     public static String generateAccessCode(String employeeNumber, String sectionName){
        return employeeNumber +"-"+ sectionName.toUpperCase();
   }
   
}
