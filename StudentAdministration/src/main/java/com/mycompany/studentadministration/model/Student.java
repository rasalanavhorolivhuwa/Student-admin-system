/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentadministration.model;

/**
 *
 * @author User
 */

public class Student {
    private String studentNumber;
    private String surname;
    private String name;
    private String gender;
    private String  course;
    private String email;
    private String contact;

    
    
     public Student(String studentNumber,
                           String surname,
                           String name,
                           String gender,
                           String  course,
                           String email,
                           String contact) {
       
                                  this.studentNumber = studentNumber;
                                  this.surname = surname;
                                  this.name = name;
                                  this.gender = gender;
                                  this.course = course;
                                  this.email = email;
                                  this.contact = contact;
                                }
     
     
     
    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
    
    
    
   
    
}
