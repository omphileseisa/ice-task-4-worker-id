/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.workeridgenerator;

/**
 *
 * @author lab_services_student
 */
public class Worker {
    private String fullName;
    private String sectionName;
    private String employeeNumber;
    private String accessCode;

    public Worker() {
    }

    public Worker(String fullName, String sectionName, String employeeNumber, String accessCode) {
        this.fullName = fullName;
        this.sectionName = sectionName;
        this.employeeNumber = employeeNumber;
        this.accessCode = accessCode;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public void setAccessCode(String accessCode) {
        this.accessCode = accessCode;
    }

    public String getFullName() {
        return fullName;
    }

    public String getSectionName() {
        return sectionName;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public String getAccessCode() {
        return accessCode;
    }
    
    
    
    
    
    
}
